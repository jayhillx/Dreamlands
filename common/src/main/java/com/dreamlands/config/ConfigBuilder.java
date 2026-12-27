package com.dreamlands.config;

import com.dreamlands.Dreamlands;
import com.electronwill.nightconfig.core.CommentedConfig;
import com.electronwill.nightconfig.core.ConfigFormat;
import com.electronwill.nightconfig.core.UnmodifiableConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import com.electronwill.nightconfig.toml.TomlFormat;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public abstract class ConfigBuilder implements CommentedConfig, UnmodifiableConfig {
    protected CommentedConfig config;
    protected final Path path;

    protected ConfigBuilder(Path path) {
        this.parse(readToml(path));
        this.path = path;
        this.load();
        this.write();
    }

    public void parse(String toml) {
        this.config = TomlFormat.instance().createParser().parse(toml);
    }

    public void read() {
        this.parse(readToml(this.path));
    }

    public static String readToml(Path path) {
        path.getParent().toFile().mkdirs();

        try {
            return Files.readString(path);
        } catch (Exception e) {
            throw new RuntimeException("Failed to read config file: " + path, e);
        }
    }

    public abstract void load();

    public void write() {
        TomlFormat.instance().createWriter().write(this.config, this.path, WritingMode.REPLACE);
    }

    public <T> T define(String name, T defaultValue) {
        return this.define(name, defaultValue, "", Predicates.alwaysTrue());
    }

    public <T> T define(String name, T defaultValue, String comment) {
        return this.define(name, defaultValue, comment, Predicates.alwaysTrue());
    }

    public <T> T define(String path, T defaultValue, String comment, Predicate<T> validator) {
        T value = this.config.getOrElse(path, defaultValue);

        if (!validator.test(value)) {
            Dreamlands.logger.warn("Invalid config value [{}] for entry [{}]. Default value was restored.", value, path);
            value = defaultValue;
        }

        this.config.set(path, value);
        if (!comment.isBlank()) {
            this.config.setComment(path, comment);
        }

        return value;
    }

    /**
     * @param name Define a new parent section that has values under it.
     */
    protected void section(String name) {
        if (!this.config.contains(name)) {
            this.config.add(name, TomlFormat.instance().createConfig());
        }
    }

    protected static List<String> values(String... values) {
        return new ArrayList<>(Arrays.asList(values));
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    @Override
    public <T> T getRaw(List<String> path) {
        return this.config.getRaw(path);
    }

    @Override
    public int size() {
        return this.config.size();
    }

    @Override
    public <T> T set(List<String> path, Object value) {
        return this.config.set(path, value);
    }

    @Override
    public boolean add(List<String> path, Object value) {
        return this.config.add(path, value);
    }

    @Override
    public <T> T remove(List<String> path) {
        return this.config.remove(path);
    }

    @Override
    public void clear() {
        this.config.clear();
    }

    @Override
    public boolean contains(List<String> path) {
        return this.config.contains(path);
    }

    @Override
    public Map<String, Object> valueMap() {
        return this.config.valueMap();
    }

    @Override
    public ConfigFormat<?> configFormat() {
        return this.config.configFormat();
    }

    @Override
    public String getComment(List<String> path) {
        return this.config.getComment(path);
    }

    @Override
    public String setComment(List<String> path, String comment) {
        return this.config.setComment(path, comment);
    }

    @Override
    public String removeComment(List<String> path) {
        return this.config.removeComment(path);
    }

    @Override
    public void clearComments() {
        this.config.clearComments();
    }

    @Override
    public boolean containsComment(List<String> path) {
        return this.config.containsComment(path);
    }

    @Override
    public Map<String, String> commentMap() {
        return this.config.commentMap();
    }

    @Override
    public Set<? extends CommentedConfig.Entry> entrySet() {
        return this.config.entrySet();
    }

    @Override
    public CommentedConfig createSubConfig() {
        return this.config.createSubConfig();
    }

}
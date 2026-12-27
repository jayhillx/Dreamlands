package com.dreamlands.core.other.tag;

import com.dreamlands.Dreamlands;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class DreamBlockTags {

    public static final TagKey<Block> DREAMY_LOGS = create("dreamy_logs");
    public static final TagKey<Block> ASPEN_LOGS = create("aspen_logs");
    public static final TagKey<Block> EVERGREEN_LOGS = create("evergreen_logs");
    public static final TagKey<Block> ETHEREAL_LOGS = create("ethereal_logs");
    public static final TagKey<Block> CANDY_LOGS = create("candy_logs");
    public static final TagKey<Block> WISTERIA_LOGS = create("wisteria_logs");
    public static final TagKey<Block> MYSTICAL_LOGS = create("mystical_logs");
    public static final TagKey<Block> MUSHROOM_STEMS = create("mushroom_stems");

    private static TagKey<Block> create(String name) {
        return TagKey.create(Registries.BLOCK, Dreamlands.modLoc(name));
    }

}
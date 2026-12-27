package com.dreamlands.core.other.tag;

import com.dreamlands.Dreamlands;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class DreamItemTags {

    public static final TagKey<Item> DREAMY_LOGS = create("dreamy_logs");
    public static final TagKey<Item> ASPEN_LOGS = create("aspen_logs");
    public static final TagKey<Item> EVERGREEN_LOGS = create("evergreen_logs");
    public static final TagKey<Item> ETHEREAL_LOGS = create("ethereal_logs");
    public static final TagKey<Item> CANDY_LOGS = create("candy_logs");
    public static final TagKey<Item> WISTERIA_LOGS = create("wisteria_logs");
    public static final TagKey<Item> MYSTICAL_LOGS = create("mystical_logs");
    public static final TagKey<Item> MUSHROOM_STEMS = create("mushroom_stems");

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, Dreamlands.modLoc(name));
    }

}
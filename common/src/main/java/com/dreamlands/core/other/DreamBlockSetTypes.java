package com.dreamlands.core.other;

import com.dreamlands.Dreamlands;
import com.dreamlands.util.BlockSetTypeHelper;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class DreamBlockSetTypes {

    public static final BlockSetType DREAMSTONE = register("dreamstone");

    public static final BlockSetType DREAMY = register("dreamy");
    public static final BlockSetType ASPEN = register("aspen");
    public static final BlockSetType EVERGREEN = register("evergreen");
    public static final BlockSetType ETHEREAL = register("ethereal");
    public static final BlockSetType CANDY = register("candy");
    public static final BlockSetType WISTERIA = register("wisteria");
    public static final BlockSetType MYSTICAL = register("mystical");
    public static final BlockSetType MUSHROOM = register("mushroom");

    private static BlockSetType register(String name) {
        return BlockSetTypeHelper.register(Dreamlands.modLoc(name));
    }

}
package com.dreamlands.core.other;

import com.dreamlands.Dreamlands;
import com.dreamlands.util.MaterialHelper;
import com.dreamlands.util.WoodTypeHelper;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;

public class DreamWoodTypes {

    public static final WoodType DREAMY = register("dreamy", DreamBlockSetTypes.DREAMY);
    public static final WoodType ASPEN = register("aspen", DreamBlockSetTypes.ASPEN);
    public static final WoodType EVERGREEN = register("evergreen", DreamBlockSetTypes.EVERGREEN);
    public static final WoodType ETHEREAL = register("ethereal", DreamBlockSetTypes.ETHEREAL);
    public static final WoodType CANDY = register("candy", DreamBlockSetTypes.CANDY);
    public static final WoodType WISTERIA = register("wisteria", DreamBlockSetTypes.WISTERIA);
    public static final WoodType MYSTICAL = register("mystical", DreamBlockSetTypes.MYSTICAL);
    public static final WoodType MUSHROOM = register("mushroom", DreamBlockSetTypes.MUSHROOM);

    private static WoodType register(String name, BlockSetType type) {
        return WoodTypeHelper.register(Dreamlands.modLoc(name), type);
    }

    public static void registerWoodTypes() {
        MaterialHelper.addWoodType(DreamWoodTypes.DREAMY);
        MaterialHelper.addWoodType(DreamWoodTypes.ASPEN);
        MaterialHelper.addWoodType(DreamWoodTypes.EVERGREEN);
        MaterialHelper.addWoodType(DreamWoodTypes.ETHEREAL);
        MaterialHelper.addWoodType(DreamWoodTypes.CANDY);
        MaterialHelper.addWoodType(DreamWoodTypes.WISTERIA);
        MaterialHelper.addWoodType(DreamWoodTypes.MYSTICAL);
        MaterialHelper.addWoodType(DreamWoodTypes.MUSHROOM);
    }

}
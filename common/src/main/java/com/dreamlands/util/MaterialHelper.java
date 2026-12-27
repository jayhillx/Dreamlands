/*
 * Copyright (c) 2026, Mystanica
 *
 * All rights reserved.
 */
package com.dreamlands.util;

import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.block.state.properties.WoodType;
import org.jetbrains.annotations.Nullable;

import java.util.LinkedHashMap;
import java.util.Map;

public class MaterialHelper {
    private static final Map<ResourceLocation, ChestMaterials> CHEST_MATERIALS = new LinkedHashMap<>();

    public static void addWoodType(WoodType woodType) {
        ResourceLocation location = new ResourceLocation(woodType.name());
        Sheets.SIGN_MATERIALS.put(woodType, createSignMaterial(location));
        Sheets.HANGING_SIGN_MATERIALS.put(woodType, createHangingSignMaterial(location));
    }

    public static Material getChestMaterial(ResourceLocation location, ChestType chestType, boolean trapped, boolean hasHolidayVariant, boolean isHoliday) {
        String type = trapped ? "_trapped" : "_normal";
        ResourceLocation key = location.withPath(path -> path + type);

        ChestMaterials materials = CHEST_MATERIALS.computeIfAbsent(key, id -> {
            return new ChestMaterials(
                    createChestMaterial(id),
                    createChestMaterial(id.withPath(id.getPath() + "_left")),
                    createChestMaterial(id.withPath(id.getPath() + "_right")),
                    hasHolidayVariant ? createChestMaterial(location.withPath(path -> path + "_holiday")) : null,
                    hasHolidayVariant ? createChestMaterial(location.withPath(path -> path + "_holiday_left")) : null,
                    hasHolidayVariant ? createChestMaterial(location.withPath(path -> path + "_holiday_right")) : null
            );
        });

        return materials.get(chestType, isHoliday);
    }

    private static Material createSignMaterial(ResourceLocation location) {
        return new Material(Sheets.SIGN_SHEET, location.withPath("entity/signs/" + location.getPath()));
    }

    private static Material createHangingSignMaterial(ResourceLocation location) {
        return new Material(Sheets.SIGN_SHEET, location.withPath("entity/signs/hanging/" + location.getPath()));
    }

    private static Material createChestMaterial(ResourceLocation location) {
        return new Material(Sheets.CHEST_SHEET, location.withPath("entity/chest/" + location.getPath()));
    }

    public record ChestMaterials(Material single, Material left, Material right, @Nullable Material holidaySingle, @Nullable Material holidayLeft, @Nullable Material holidayRight) {

        /**
         * Gets the material based on the given shape, and the holiday texture if this chest type has one.
         *
         * @param type The chest type. (i.e. single, left, or right)
         * @param isHoliday Check for if the current date should make the chest render with the holiday textures.
         * @return The specific chest material.
         */
        public Material get(ChestType chestType, boolean isHoliday) {
            if (isHoliday) {
                return switch (chestType) {
                    case SINGLE -> this.holidaySingle != null ? this.holidaySingle : Sheets.CHEST_XMAS_LOCATION;
                    case LEFT -> this.holidayLeft != null ? this.holidayLeft : Sheets.CHEST_XMAS_LOCATION_LEFT;
                    case RIGHT -> this.holidayRight != null ? this.holidayRight : Sheets.CHEST_XMAS_LOCATION_RIGHT;
                };
            }

            return switch (chestType) {
                case SINGLE -> this.single;
                case LEFT -> this.left;
                case RIGHT -> this.right;
            };
        }
    }

}
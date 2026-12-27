package com.dreamlands.client.entity.renderer;

import com.dreamlands.client.entity.model.CatVillagerModel;
import com.dreamlands.client.entity.model.layer.DreamModelLayers;
import com.dreamlands.common.entity.animal.CatType;
import com.dreamlands.common.entity.animal.CatVillager;
import net.minecraft.Util;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class CatVillagerRenderer extends MobRenderer<CatVillager, CatVillagerModel<CatVillager>> {
    private static final Map<CatType, ResourceLocation> TEXTURE_BY_TYPE = Util.make(new HashMap<>(), textures -> {
        for (CatType type : CatType.values()) {
            textures.put(type, com.dreamlands.Dreamlands.modLoc("textures/entity/cat/type/" + type.getSerializedName() + ".png"));
        }
    });

    public CatVillagerRenderer(EntityRendererProvider.Context context) {
        super(context, new CatVillagerModel<>(context.bakeLayer(DreamModelLayers.CAT_VILLAGER)), 0.4F);
        ///this.addLayer(new CatProfessionLayer<>(this));
    }

    @Override
    public ResourceLocation getTextureLocation(CatVillager entity) {
        return TEXTURE_BY_TYPE.get(entity.getVariant());
    }

}
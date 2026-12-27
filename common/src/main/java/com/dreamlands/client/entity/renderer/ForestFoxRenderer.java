package com.dreamlands.client.entity.renderer;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.entity.model.ForestFoxModel;
import com.dreamlands.client.entity.model.layer.DreamModelLayers;
import com.dreamlands.common.entity.animal.ForestFox;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class ForestFoxRenderer extends MobRenderer<ForestFox, ForestFoxModel<ForestFox>> {
    private static final ResourceLocation TEXTURE = Dreamlands.modLoc("textures/entity/forest_fox/forest_fox.png");

    public ForestFoxRenderer(EntityRendererProvider.Context context) {
        super(context, new ForestFoxModel<>(context.bakeLayer(DreamModelLayers.FOREST_FOX)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(ForestFox fox) {
        return TEXTURE;
    }

}
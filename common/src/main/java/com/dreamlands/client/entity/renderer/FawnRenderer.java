package com.dreamlands.client.entity.renderer;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.entity.model.FawnModel;
import com.dreamlands.client.entity.model.layer.DreamModelLayers;
import com.dreamlands.common.entity.animal.Fawn;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class FawnRenderer extends MobRenderer<Fawn, FawnModel<Fawn>> {
    private static final ResourceLocation TEXTURE = Dreamlands.modLoc("textures/entity/fawn/fawn.png");

    public FawnRenderer(EntityRendererProvider.Context context) {
        super(context, new FawnModel<>(context.bakeLayer(DreamModelLayers.FAWN)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(Fawn fawn) {
        return TEXTURE;
    }

}
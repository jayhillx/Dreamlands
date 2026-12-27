package com.dreamlands.client.entity.renderer;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.entity.model.GnomeModel;
import com.dreamlands.client.entity.model.layer.DreamModelLayers;
import com.dreamlands.common.entity.animal.Gnome;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public class GnomeRenderer extends MobRenderer<Gnome, GnomeModel<Gnome>> {
    private static final ResourceLocation TEXTURE = Dreamlands.modLoc("textures/entity/gnome/gnome.png");

    public GnomeRenderer(EntityRendererProvider.Context context) {
        super(context, new GnomeModel<>(context.bakeLayer(DreamModelLayers.GNOME)), 0.4F);
    }

    @Override
    public ResourceLocation getTextureLocation(Gnome gnome) {
        return TEXTURE;
    }

}
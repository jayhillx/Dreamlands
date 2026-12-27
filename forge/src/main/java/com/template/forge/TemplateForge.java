package com.template.forge;

import com.template.Template;
import com.template.init.Template;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Template.modId)
public class TemplateForge {

    public TemplateForge(FMLJavaModLoadingContext context) {
        Template.init();

        IEventBus bus = context.getModEventBus();
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        Template.setupCommon();
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        Template.setupClient();
    }

}
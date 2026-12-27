package com.dreamlands.forge;

import com.dreamlands.Dreamlands;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Dreamlands.modId)
public class DreamlandsForge {

    public DreamlandsForge(FMLJavaModLoadingContext context) {
        Dreamlands.init();

        IEventBus bus = context.getModEventBus();
        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(Dreamlands::setupCommon);
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        Dreamlands.setupClient();
    }

}
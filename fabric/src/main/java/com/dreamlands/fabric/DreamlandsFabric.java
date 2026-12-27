package com.dreamlands.fabric;

import com.dreamlands.Dreamlands;
import com.dreamlands.fabric.registry.ClientRegistriesFabric;
import com.dreamlands.fabric.registry.CommonRegistriesFabric;
import com.dreamlands.fabric.registry.EventRegistriesFabric;
import com.dreamlands.fabric.registry.RegistrationFabric;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

public class DreamlandsFabric implements ModInitializer, ClientModInitializer {

    @Override
    public void onInitialize() {
        Dreamlands.init();
        RegistrationFabric.registerAll();

        this.onInitializeCommon();
    }

    public void onInitializeCommon() {
        Dreamlands.setupCommon();
        CommonRegistriesFabric.registerEntityAttributes();
        CommonRegistriesFabric.registerEntitySpawnPlacements();
        EventRegistriesFabric.onLevelTick();
        EventRegistriesFabric.onServerTick();
        EventRegistriesFabric.onPlayerChangedDimension();
        EventRegistriesFabric.onPlayerLoggedIn();
        EventRegistriesFabric.onPlayerLoggedOut();
        EventRegistriesFabric.onPlayerRespawn();
        EventRegistriesFabric.onPlayerClone();
        EventRegistriesFabric.onPlayerSleepInBed();
        EventRegistriesFabric.onPlayerWakeUp();
    }

    @Override
    public void onInitializeClient() {
        Dreamlands.setupClient();
        ClientRegistriesFabric.registerEntityModels();
        ClientRegistriesFabric.registerEntityRenderers();
        ClientRegistriesFabric.registerBlockRenderLayers();
        ClientRegistriesFabric.registerBlockColors();
        ClientRegistriesFabric.registerItemColors();
        ClientRegistriesFabric.registerParticleTypes();
        EventRegistriesFabric.Client.onClientTick();
    }

}
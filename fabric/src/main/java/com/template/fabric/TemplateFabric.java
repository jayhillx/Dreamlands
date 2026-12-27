package com.template.fabric;

import com.template.Template;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;

public class TemplateFabric implements ModInitializer, ClientModInitializer {

    @Override
    public void onInitialize() {
        Template.init();
        RegistrarFabric.registerAll();

        this.onInitializeCommon();
    }

    public void onInitializeCommon() {

    }

    @Override
    public void onInitializeClient() {

    }

}
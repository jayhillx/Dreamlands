package com.template;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class Template {
    public static final String modId = "template";
    public static final Logger logger = LogManager.getLogger(modId);

    public static ResourceLocation modLoc(String path) {
        return ResourceLocation.tryBuild(modId, path);
    }

    public static void init() {

    }

    public static void setupCommon() {

    }

    public static void setupClient() {

    }
    
}
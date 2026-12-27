package com.dreamlands.common.entity;

import net.minecraft.client.model.geom.PartPose;

import java.util.HashMap;
import java.util.Map;

public class EntityPoseManager {
    private final Map<String, PartPose> previousPose = new HashMap<>();
    private final Map<String, PartPose> targetPose = new HashMap<>();
    private boolean posesInitialized = false;

    public Map<String, PartPose> getPreviousPose() {
        return this.previousPose;
    }

    public Map<String, PartPose> getTargetPose() {
        return this.targetPose;
    }

    public boolean arePosesInitialized() {
        return this.posesInitialized;
    }

    public void setPosesInitialized(boolean initialized) {
        this.posesInitialized = initialized;
    }

}
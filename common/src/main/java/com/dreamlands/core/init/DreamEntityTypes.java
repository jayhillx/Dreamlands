package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.entity.model.*;
import com.dreamlands.client.entity.model.layer.DreamModelLayers;
import com.dreamlands.client.entity.renderer.*;
import com.dreamlands.common.entity.animal.*;
import com.dreamlands.common.entity.misc.*;
import com.dreamlands.common.entity.vehicle.*;
import com.dreamlands.util.BoatTypeHelper;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import com.dreamlands.platform.event.client.EntityModelRegistryEvent;
import com.dreamlands.platform.event.client.EntityRendererRegistryEvent;
import com.dreamlands.platform.event.entity.EntityAttributeRegistryEvent;
import com.dreamlands.platform.event.entity.EntitySpawnPlacementRegistryEvent;
import net.minecraft.client.model.*;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.level.levelgen.Heightmap;

public class DreamEntityTypes {
    public static final Registration.EntityTypes ENTITIES = new Registration.EntityTypes(Dreamlands.modId);

    public static final RegistryEntry<EntityType<Fawn>> FAWN = ENTITIES.register("fawn", () -> EntityType.Builder.of(Fawn::new, MobCategory.CREATURE).sized(0.7F, 2.0F).clientTrackingRange(10).build(Dreamlands.modId + ":fawn"));
    public static final RegistryEntry<EntityType<ForestFox>> FOREST_FOX = ENTITIES.register("forest_fox", () -> EntityType.Builder.of(ForestFox::new, MobCategory.CREATURE).sized(0.6F, 0.7F).clientTrackingRange(8).build(Dreamlands.modId + ":forest_fox"));
    public static final RegistryEntry<EntityType<Gnome>> GNOME = ENTITIES.register("gnome", () -> EntityType.Builder.of(Gnome::new, MobCategory.CREATURE).sized(0.5F, 0.8F).clientTrackingRange(8).build(Dreamlands.modId + ":forest_fox"));
    public static final RegistryEntry<EntityType<CottonCandySheep>> COTTON_CANDY_SHEEP = ENTITIES.register("cotton_candy_sheep", () -> EntityType.Builder.of(CottonCandySheep::new, MobCategory.CREATURE).sized(0.6F, 1.5F).clientTrackingRange(10).build(Dreamlands.modId + ":cotton_candy_sheep"));
    public static final RegistryEntry<EntityType<CatVillager>> CAT_VILLAGER = ENTITIES.register("cat_villager", () -> EntityType.Builder.of(CatVillager::new, MobCategory.CREATURE).sized(0.4F, 1.0F).clientTrackingRange(10).build(Dreamlands.modId + ":cat_villager"));

    public static final RegistryEntry<EntityType<SleepingPlayer>> SLEEPING_PLAYER = ENTITIES.register("sleeping_player", () -> EntityType.Builder.of(SleepingPlayer::new, MobCategory.MISC).noSummon().sized(0.6F, 1.8F).clientTrackingRange(32).updateInterval(2).build(Dreamlands.modId + ":sleeping_player"));

    public static final RegistryEntry<EntityType<DreamBoat>> BOAT = ENTITIES.registerBoat("boat", DreamBoat::new);
    public static final RegistryEntry<EntityType<DreamChestBoat>> CHEST_BOAT = ENTITIES.registerBoat("chest_boat", DreamChestBoat::new);

    public static void registerEntityAttributes(EntityAttributeRegistryEvent event) {
        event.accept(FAWN.get(), Fawn::createAttributes);
        event.accept(FOREST_FOX.get(), ForestFox::createAttributes);
        event.accept(GNOME.get(), Gnome::createAttributes);
        event.accept(COTTON_CANDY_SHEEP.get(), CottonCandySheep::createAttributes);
        event.accept(CAT_VILLAGER.get(), CatVillager::createAttributes);
        event.accept(SLEEPING_PLAYER.get(), SleepingPlayer::createAttributes);
    }

    public static void registerEntitySpawnPlacements(EntitySpawnPlacementRegistryEvent event) {
        event.accept(FAWN.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        event.accept(FOREST_FOX.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        event.accept(GNOME.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        event.accept(COTTON_CANDY_SHEEP.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
        event.accept(CAT_VILLAGER.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, Animal::checkAnimalSpawnRules);
    }

    public static void registerEntityModels(EntityModelRegistryEvent event) {
        event.accept(DreamModelLayers.FAWN, FawnModel::createBodyLayer);
        event.accept(DreamModelLayers.FOREST_FOX, ForestFoxModel::createBodyLayer);
        event.accept(DreamModelLayers.GNOME, GnomeModel::createBodyLayer);
        event.accept(DreamModelLayers.COTTON_CANDY_SHEEP, CottonCandySheepModel::createBodyLayer);
        event.accept(DreamModelLayers.CAT_VILLAGER, CatVillagerModel::createBodyLayer);
        event.accept(DreamModelLayers.SLEEPING_PLAYER, () -> LayerDefinition.create(PlayerModel.createMesh(CubeDeformation.NONE, true), 64, 64));

        for (var type : BoatTypeHelper.getBoats().values()) {
            event.accept(type.getModelLayer(false), type.raft() ? RaftModel::createBodyModel : BoatModel::createBodyModel);
            event.accept(type.getModelLayer(true), type.raft() ? ChestRaftModel::createBodyModel : ChestBoatModel::createBodyModel);
        }
    }

    public static void registerEntityRenderers(EntityRendererRegistryEvent event) {
        event.accept(FAWN.get(), FawnRenderer::new);
        event.accept(FOREST_FOX.get(), ForestFoxRenderer::new);
        event.accept(GNOME.get(), GnomeRenderer::new);
        event.accept(COTTON_CANDY_SHEEP.get(), CottonCandySheepRenderer::new);
        event.accept(CAT_VILLAGER.get(), CatVillagerRenderer::new);
        event.accept(SLEEPING_PLAYER.get(), context -> new SleepingPlayerRenderer(context, true));

        event.accept(BOAT.get(), context -> new DreamBoatRenderer(context, false));
        event.accept(CHEST_BOAT.get(), context -> new DreamBoatRenderer(context, true));
    }

}
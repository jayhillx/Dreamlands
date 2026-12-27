package com.dreamlands.common.entity.animal;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.dreamlands.core.init.DreamEntitySerializers;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.LookControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

/**
 * (last updated january 17th 2025)
 *
 * Cat villagers who live in towns of homes and colorful cat trees. They buy & trade, give quests, and work at their jobs.
 * They drive the player to move between dreams & nightmares.
 *
 * SYSTEMS
 *  personalities
 *  reputation & gossip
 *  needs
 *  professions
 *  buying & selling
 *  quests
 *  town atmosphere
 *
 * todo: PERSONALITIES
 * personalities that effect their daily routine, and how they interact with the player, each other, the town atmosphere, and gossip.
 *      - friendly:
 *          -
 *      - silly:
 *          - they like to spook up on players and other cats, and pulling silly pranks.
 *      - social butterfly:
 *          - they have many friends. hurting them will cause the player to lose MEGA reputation.
 *          - they love chatting with other cats, and will do so more than others.
 *      - spooked:
 *          - these cats always feel on edge, they find it hard to gain trust from new players.
 *      - cautious:
 *          - they find it harder to trust a player again after losing it.
 *          - they are more safe when it comes to being around other animals, and strangers.
 *      - lazy:
 *          - they sleep in longer than others.
 *          - they typically do not have a job.
 *      - loner:
 *          - they don't have many friends, they like to stay to themselves, and will not spread gossip.
 *
 * todo: REPUTATION & GOSSIP
 * players reputation is based off their actions.
 * high reputation will lead to cheaper prices and free items.
 * low reputation will lead to higher prices to not even being able to buy/sell/get quests.
 *      - hurting a cat in front of other cats will cause them all to run from you, show their disgust, and damage your reputation.
 *      - they will gossip about the things you've been doing to their other friends, spreading your reputation further.
 *      - a cat who was hurt by a player will go to their closest friends to talk about you, those friends will then have a bad view on you.
 *      - cats can learn to not trust a player through gossip.
 *          - i.e. regaining trust could be retrieving something in a nightmare, getting the cats' favorite flowers, or giving a gift.
 *      - trading, buying goods, talking to cats, and becoming a good scout leader will lead to a higher reputation.
 *      - hurting/killing a cat, committing arson/burning down the village, and killing the mayor will lead to a lower reputation. (needs more things to lower rep)
 *      - if gossip is spread far enough, it can lead to the towns' mayor banning you from the town.
 *
 * bringing a nightmare entity into the dreamland (on purpose or accident) will cause damage to your reputation.
 * it can cause damage from general chaos, to riots, to the entire town burning down.
 * any of these instances will trigger the dream turning into a nightmare.
 *
 * todo: PROFESSIONS
 * cats have jobs.
 * they can have sick time if they're sick, they have days off, they can be off the clock, and more.
 *       - mayor:
 *           - runs the town. (needs more detail)
 *       - herbalist:
 *           - plants herbs used for their foods.
 *       - adventurer:
 *           - brings back goods & resources for the town.
 *       - alchemist:
 *           - acts as a doctor? (needs more detail)
 *       - milkfolk:
 *           - brings/sells milk to the townsfolk.
 *       - fisherfolk:
 *           - gets fish for the villagers to buy for food.
 *       - farmer:
 *           - farms crops. (needs replaced with a more suitable job)
 *       - tailor:
 *           - creates sweaters.
 *       - scout leader:
 *           - 2 leaders who are in charge of the catscouts.
 *       - scout:
 *           - small kittens who are a part of the catscouts (cubscouts), who go on missions, and who set up campsites in the wilderness.
 *           - they sell cookies to the player (showing up like the wandering traders)
 *
 * todo: QUESTS
 * quests are given by a towns bulletin board, or by villagers themselves.
 * quests are cross dreaming, meaning you may need an item from a nightmare to complete it.
 * quests have three tiers and difficulties.
 * needs ideas for rewards/purpose for completing the quests.
 *
 * todo: TOWN ATMOSPHERE
 * town atmosphere is influenced by disappearing villagers, deaths, often gossip, and the general dreams atmosphere.
 * atmosphere will influence the way villagers gossip and more.
 * the atmosphere is stored in the mayors data, as if they are killed then the village will burn regardless.
 * the villagers have their mayors uuid saved in their data.
 *
 * todo: TOWN ENDINGS
 * towns can end by several factors, from a burned down village, to a plague.
 * riots will result in things burning down, and lots of pitchforks.
 * plagues are spread from the sicknesses that would be brought from nightmares.
 *
 * todo: SANITY
 * higher sanity is the default, but the lower the town atmosphere is the more chaotic they will become.
 *
 * todo: CATSCOUTS
 *
 *
 * Core
 *  Variant
 *  Personality
 *  Profession
 *
 * Personality System
 *  Interactions
 *  Behavior
 *
 * Interaction Systems
 *  Socializing
 *  Gossip
 *
 * Reputation System
 *  Gossip
 *
 * Town Systems
 *  Atmosphere
 *  Endings
 *
 * Friendship
 * Trust
 *
 * Buy
 * Sell
 * Quests
 *
 * Sanity
 *
 * items to buy: 3 daily - 2 constant (per level 1-3 levels)
 * special offers
 * friend discounts
 * quest discounts
 */
public class CatVillager extends Animal implements CatDataHolder {
    ///private static final EntityDataAccessor<CatData> DATA_CAT_DATA = SynchedEntityData.defineId(CatVillager.class, DreamEntitySerializers.CAT_DATA.get());
    public final AnimationState idleAnimationState = new AnimationState();

    public CatVillager(EntityType<? extends Animal> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new MoveControl(this);
        this.lookControl = new LookControl(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 12.0D).add(Attributes.MOVEMENT_SPEED, 0.15D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(0, new PanicGoal(this, 1.25D));
        this.goalSelector.addGoal(1, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0D));
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        ///this.entityData.define(DATA_CAT_DATA, new CatData(CatType.ORANGE));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        CatData.CODEC.encodeStart(NbtOps.INSTANCE, this.getCatData()).resultOrPartial(LogUtils.getLogger()::error).ifPresent((dataTag) -> {
            tag.put("CatData", dataTag);
        });
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("CatData", 10)) {
            CatData.CODEC.parse(new Dynamic<>(NbtOps.INSTANCE, tag.get("CatData"))).resultOrPartial(LogUtils.getLogger()::error).ifPresent(this::setCatData);
        }
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance instance, MobSpawnType type, SpawnGroupData data, CompoundTag tag) {
        if (type != MobSpawnType.BREEDING) {
            this.setVariant(CatType.getRandomVariant(this.random));
        }

        return super.finalizeSpawn(level, instance, type, data, tag);
    }

    @Override
    public AgeableMob getBreedOffspring(ServerLevel level, AgeableMob mob) {
        return null;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide()) {
            this.idleAnimationState.animateWhen(!this.walkAnimation.isMoving(), this.tickCount);
        }
    }

    public CatData getCatData() {
        return this.entityData.get(null);
    }

    public void setCatData(CatData data) {
        this.entityData.set(null, data);
    }

    @Override
    public boolean isFood(ItemStack stack) {
        return false;
    }

}
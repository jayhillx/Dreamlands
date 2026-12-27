package com.dreamlands.core.init;

import com.dreamlands.Dreamlands;
import com.dreamlands.client.entity.renderer.DreamChestRenderer;
import com.dreamlands.common.block.DreamChestBlock;
import com.dreamlands.common.block.DreamTrappedChestBlock;
import com.dreamlands.common.block.entity.DreamChestBlockEntity;
import com.dreamlands.common.block.entity.DreamHangingSignBlockEntity;
import com.dreamlands.common.block.entity.DreamSignBlockEntity;
import com.dreamlands.common.block.entity.DreamTrappedChestBlockEntity;
import com.dreamlands.core.registry.Registration;
import com.dreamlands.core.registry.RegistryEntry;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.HangingSignRenderer;
import net.minecraft.client.renderer.blockentity.SignRenderer;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class DreamBlockEntityTypes {
    public static final Registration.BlockEntityTypes BLOCK_ENTITIES = new Registration.BlockEntityTypes(Dreamlands.modId);

    public static final RegistryEntry<BlockEntityType<DreamSignBlockEntity>> SIGN = BLOCK_ENTITIES.register("sign", DreamSignBlockEntity::new, () -> DreamSignBlockEntity.SIGNS);
    public static final RegistryEntry<BlockEntityType<DreamHangingSignBlockEntity>> HANGING_SIGN = BLOCK_ENTITIES.register("hanging_sign", DreamHangingSignBlockEntity::new, () -> DreamHangingSignBlockEntity.HANGING_SIGNS);
    public static final RegistryEntry<BlockEntityType<DreamChestBlockEntity>> CHEST = BLOCK_ENTITIES.register("chest", DreamChestBlockEntity::new, DreamChestBlock.class);
    public static final RegistryEntry<BlockEntityType<DreamTrappedChestBlockEntity>> TRAPPED_CHEST = BLOCK_ENTITIES.register("trapped_chest", DreamTrappedChestBlockEntity::new, DreamTrappedChestBlock.class);

    public static void registerBlockEntityRenderLayers() {
        BlockEntityRenderers.register(SIGN.get(), SignRenderer::new);
        BlockEntityRenderers.register(HANGING_SIGN.get(), HangingSignRenderer::new);
        BlockEntityRenderers.register(CHEST.get(), DreamChestRenderer::new);
        BlockEntityRenderers.register(TRAPPED_CHEST.get(), DreamChestRenderer::new);
    }

}
package net.kasara.tokorotenslime.fabric;

import net.fabricmc.api.ClientModInitializer;
import net.kasara.tokorotenslime.block.entity.PedestalBlockEntity;
import net.kasara.tokorotenslime.client.render.block.entity.PedestalBlockEntityRenderer;
import net.kasara.tokorotenslime.client.render.block.entity.state.PedestalRenderState;
import net.kasara.tokorotenslime.fabric.block.entity.ModBlockEntities;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class TokorotenSlimeClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // レンダリング登録
        registerRenderers();
    }

    private void registerRenderers() {
        // 台座の描画
        BlockEntityRendererProvider<PedestalBlockEntity, PedestalRenderState> pedestal = PedestalBlockEntityRenderer::new;
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.PEDESTAL_BE), pedestal);

        // 登録完了ログを出力
        TokorotenSlime.LOGGER.info("Registering Mod Renderers for "+ TokorotenSlime.MOD_ID);
    }
}

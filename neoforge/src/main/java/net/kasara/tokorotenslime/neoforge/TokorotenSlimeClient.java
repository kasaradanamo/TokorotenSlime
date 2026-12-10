package net.kasara.tokorotenslime.neoforge;

import net.kasara.tokorotenslime.block.entity.PedestalBlockEntity;
import net.kasara.tokorotenslime.client.render.block.entity.PedestalBlockEntityRenderer;
import net.kasara.tokorotenslime.client.render.block.entity.state.PedestalRenderState;
import net.kasara.tokorotenslime.neoforge.block.entity.ModBlockEntities;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(value = TokorotenSlime.MOD_ID, dist = Dist.CLIENT)
public class TokorotenSlimeClient {

    public TokorotenSlimeClient(IEventBus modEventBus) {
        // レンダリング登録
        modEventBus.addListener(this::registerRenderers);
    }

    private void registerRenderers(RegisterEvent event) {
        // 台座の描画
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper -> {
            BlockEntityRendererProvider<PedestalBlockEntity, PedestalRenderState> pedestal = PedestalBlockEntityRenderer::new;
            helper.register(ModBlockEntities.PEDESTAL_BE.getId(), pedestal);

            // 登録完了ログを出力
            TokorotenSlime.LOGGER.info("Registering Mod Renderers for "+ TokorotenSlime.MOD_ID);
        });
    }
}

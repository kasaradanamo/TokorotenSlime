package net.kasara.tokorotenslime.fabric.block;

import net.kasara.tokorotenslime.block.PedestalBlock;
import net.kasara.tokorotenslime.fabric.TokorotenSlime;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.material.MapColor;

import java.util.function.Function;

public class ModBlocks {

    // PedestalBlockのインスタンス。設置アイテム用の台座ブロック
    public static final Block PEDESTAL =
            registerBlock("pedestal", props -> new PedestalBlock(props
                    .mapColor(MapColor.STONE)                       // 地図に表示される色
                    .strength(2f, 6.0f)    // ブロック耐久力・爆発耐性
                    .sound(BlockSoundSets.POLISHED_DEEPSLATE)       // サウンドグループ
                    .noOcclusion()                                  // 光を透過する
                    .requiresCorrectToolForDrops()                  // 適切なツールでないと破壊できない
    ));

    private static Block registerBlock(String name, Function<Block.Properties, Block> factory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(TokorotenSlime.MOD_ID, name));
        Block block = factory.apply(Block.Properties.of().setId(key));
        // BlockItemを登録
        registerBlockItem(key, block);
        // ブロック本体をレジストリに登録
        return Registry.register(BuiltInRegistries.BLOCK, key, block);
    }

    private static void registerBlockItem(ResourceKey<Block> blockKey, Block block) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, blockKey.identifier());
        Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new BlockItem(block, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix())
        );
    }

    /**
     * ModBlocksの登録処理を呼び出す
     */
    public static void register() {
        TokorotenSlime.LOGGER.info("Registering Mod Blocks for " + TokorotenSlime.MOD_ID);
    }
}

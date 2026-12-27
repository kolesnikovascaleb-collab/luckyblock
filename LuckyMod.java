package com.lucky;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class LuckyMod implements ModInitializer {
    public static Block BLOCK;
    public static BlockEntityType<LuckyBlockEntity> BLOCK_ENTITY;
    public static MenuType<ChestMenu> MENU;

    @Override
    public void onInitialize() {
        Identifier id = Identifier.fromNamespaceAndPath("luckyblock", "lucky_block");

        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, id);
        BLOCK = Registry.register(BuiltInRegistries.BLOCK, blockKey,
                new LuckyBlock(BlockBehaviour.Properties.of().setId(blockKey)
                        .strength(1.5f).sound(SoundType.METAL)));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, id);
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(BLOCK, new Item.Properties().setId(itemKey).useBlockDescriptionPrefix()));

        BLOCK_ENTITY = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id,
                FabricBlockEntityTypeBuilder.create(LuckyBlockEntity::new, BLOCK).build());

        MENU = Registry.register(BuiltInRegistries.MENU, id,
                new MenuType<>((syncId, inventory) ->
                        new ChestMenu(MENU, syncId, inventory, new SimpleContainer(27), 3),
                        FeatureFlagSet.of()));
    }
}

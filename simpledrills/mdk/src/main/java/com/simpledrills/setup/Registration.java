/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.core.Registry
 *  net.minecraft.core.registries.BuiltInRegistries
 *  net.minecraft.core.registries.Registries
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.inventory.MenuType
 *  net.minecraft.world.item.BlockItem
 *  net.minecraft.world.item.CreativeModeTab
 *  net.minecraft.world.item.Item
 *  net.minecraft.world.item.Item$Properties
 *  net.minecraft.world.item.ItemStack
 *  net.minecraft.world.level.ItemLike
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.entity.BlockEntityType
 *  net.minecraft.world.level.block.entity.BlockEntityType$Builder
 *  net.minecraft.world.level.block.state.BlockBehaviour$Properties
 *  net.neoforged.bus.api.IEventBus
 *  net.neoforged.neoforge.common.extensions.IMenuTypeExtension
 *  net.neoforged.neoforge.registries.DeferredHolder
 *  net.neoforged.neoforge.registries.DeferredRegister
 */
package com.simpledrills.setup;

import com.simpledrills.block.DrillBlock;
import com.simpledrills.block.entity.DrillBlockEntity;
import com.simpledrills.container.DrillMenu;
import com.simpledrills.item.UpgradeItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.extensions.IMenuTypeExtension;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class Registration {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create((Registry)BuiltInRegistries.BLOCK, (String)"simpledrills");
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create((Registry)BuiltInRegistries.ITEM, (String)"simpledrills");
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create((Registry)BuiltInRegistries.BLOCK_ENTITY_TYPE, (String)"simpledrills");
    public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create((ResourceKey)Registries.MENU, (String)"simpledrills");
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create((ResourceKey)Registries.CREATIVE_MODE_TAB, (String)"simpledrills");
    public static final DeferredHolder<Block, DrillBlock> DRILL_T1 = BLOCKS.register("drill_t1", () -> new DrillBlock(BlockBehaviour.Properties.of().strength(3.5f), 1));
    public static final DeferredHolder<Block, DrillBlock> DRILL_T2 = BLOCKS.register("drill_t2", () -> new DrillBlock(BlockBehaviour.Properties.of().strength(4.0f), 2));
    public static final DeferredHolder<Block, DrillBlock> DRILL_T3 = BLOCKS.register("drill_t3", () -> new DrillBlock(BlockBehaviour.Properties.of().strength(5.0f), 3));
    public static final DeferredHolder<Item, BlockItem> DRILL_T1_ITEM = ITEMS.register("drill_t1", () -> new BlockItem((Block)DRILL_T1.get(), new Item.Properties()));
    public static final DeferredHolder<Item, BlockItem> DRILL_T2_ITEM = ITEMS.register("drill_t2", () -> new BlockItem((Block)DRILL_T2.get(), new Item.Properties()));
    public static final DeferredHolder<Item, BlockItem> DRILL_T3_ITEM = ITEMS.register("drill_t3", () -> new BlockItem((Block)DRILL_T3.get(), new Item.Properties()));
    public static final DeferredHolder<Item, UpgradeItem> SPEED_UPGRADE = ITEMS.register("speed_upgrade", () -> new UpgradeItem(new Item.Properties().stacksTo(4), UpgradeItem.Type.SPEED));
    public static final DeferredHolder<Item, UpgradeItem> LUCK_UPGRADE = ITEMS.register("luck_upgrade", () -> new UpgradeItem(new Item.Properties().stacksTo(3), UpgradeItem.Type.LUCK));
    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<DrillBlockEntity>> DRILL_BE = BLOCK_ENTITIES.register("drill_be", () -> BlockEntityType.Builder.of(DrillBlockEntity::new, (Block[])new Block[]{(Block)DRILL_T1.get(), (Block)DRILL_T2.get(), (Block)DRILL_T3.get()}).build(null));
    public static final DeferredHolder<MenuType<?>, MenuType<DrillMenu>> DRILL_MENU = MENU_TYPES.register("drill_menu", () -> IMenuTypeExtension.create(DrillMenu::new));
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> DRILL_TAB = CREATIVE_TABS.register("drill_tab", () -> CreativeModeTab.builder().title((Component)Component.translatable((String)"itemGroup.simpledrills")).icon(() -> new ItemStack((ItemLike)DRILL_T1_ITEM.get())).displayItems((parameters, output) -> {
        output.accept((ItemLike)DRILL_T1_ITEM.get());
        output.accept((ItemLike)DRILL_T2_ITEM.get());
        output.accept((ItemLike)DRILL_T3_ITEM.get());
        output.accept((ItemLike)SPEED_UPGRADE.get());
        output.accept((ItemLike)LUCK_UPGRADE.get());
    }).build());

    public static void init(IEventBus modEventBus) {
        BLOCKS.register(modEventBus);
        ITEMS.register(modEventBus);
        BLOCK_ENTITIES.register(modEventBus);
        MENU_TYPES.register(modEventBus);
        CREATIVE_TABS.register(modEventBus);
    }
}

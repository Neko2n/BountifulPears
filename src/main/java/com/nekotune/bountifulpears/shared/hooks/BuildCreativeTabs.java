package com.nekotune.bountifulpears.shared.hooks;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;

import com.farcr.nomansland.common.registry.items.NMLItems;
import com.nekotune.bountifulpears.shared.registries.content.BPBlocks;

import net.hecco.bountifulfares.definition.platform.Services;
import net.hecco.bountifulfares.registry.content.BFBlocks;
import net.hecco.bountifulfares.registry.integration.NoMansLandIntegration;
import net.hecco.bountifulfares.registry.misc.BFItemGroups;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber
public class BuildCreativeTabs {

    @SubscribeEvent
    public static void onBuildCreativeTabs(BuildCreativeModeTabContentsEvent event) {
        final CreativeModeTab tab = event.getTab();
        final var tabKey = event.getTabKey();
        if (tab == BFItemGroups.COMPATIBILITY.get()) {
            queue(BPBlocks.PEAR_LOG);
            queue(BPBlocks.PEAR_WOOD);
            queue(BPBlocks.STRIPPED_PEAR_LOG);
            queue(BPBlocks.STRIPPED_PEAR_WOOD);
            queue(BPBlocks.PEAR_SAPLING);
            queue(BPBlocks.PEAR_LEAVES);
            // addOrdered(BPBlocks.FLOWERING_PEAR_LEAVES);
            queue(BPBlocks.PEAR_BLOCK);
            flushQueueBefore(event, NoMansLandIntegration.CANDIED_PEAR);
            return;
        }
        if (Services.PLATFORM.get().getBoolConfigValue("addItemsToVanillaTabs")) {
            if (tabKey == CreativeModeTabs.BUILDING_BLOCKS) {
                queue(BPBlocks.PEAR_LOG);
                queue(BPBlocks.PEAR_WOOD);
                queue(BPBlocks.STRIPPED_PEAR_LOG);
                queue(BPBlocks.STRIPPED_PEAR_WOOD);
                flushQueueAfter(event, BFBlocks.STRIPPED_APPLE_WOOD);
                return;
            }
            if (tabKey == CreativeModeTabs.NATURAL_BLOCKS) {
                insertAfter(event, BPBlocks.PEAR_LOG, BFBlocks.APPLE_LOG);
                insertAfter(event, BPBlocks.PEAR_LEAVES, BFBlocks.FLOWERING_APPLE_LEAVES);
                insertAfter(event, BPBlocks.PEAR_SAPLING, BFBlocks.APPLE_SAPLING);
                return;
            }
            if (tabKey == CreativeModeTabs.FOOD_AND_DRINKS) {
                insertAfter(event, BPBlocks.PEAR_BLOCK, NMLItems.SYRUPED_PEAR);
                return;
            }
        }
    }

    private static void insertAfter(final BuildCreativeModeTabContentsEvent event,
            final Supplier<? extends ItemLike> item, final Supplier<? extends ItemLike> existing) {
        event.insertAfter(existing.get().asItem().getDefaultInstance(), item.get().asItem().getDefaultInstance(),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
    }

    private static List<ItemStack> queue = new LinkedList<>();

    private static void queue(final Supplier<? extends ItemLike> item) {
        queue.add(item.get().asItem().getDefaultInstance());
    }

    private static void flushQueueAfter(final BuildCreativeModeTabContentsEvent event,
            final Supplier<? extends ItemLike> insertAfterExisting) {
        ItemStack previous = insertAfterExisting.get().asItem().getDefaultInstance();
        for (final ItemStack toInsert : queue) {
            event.insertAfter(previous, toInsert, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            previous = toInsert;
        }
        queue.clear();
    }

    private static void flushQueueBefore(final BuildCreativeModeTabContentsEvent event,
            final Supplier<? extends ItemLike> insertBeforeExisting) {
        ItemStack previous = insertBeforeExisting.get().asItem().getDefaultInstance();
        for (final ItemStack toInsert : queue.reversed()) {
            event.insertBefore(previous, toInsert, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            previous = toInsert;
        }
        queue.clear();
    }
}

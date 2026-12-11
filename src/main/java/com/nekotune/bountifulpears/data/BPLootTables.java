package com.nekotune.bountifulpears.data;

import com.nekotune.bountifulpears.BountifulPears;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.storage.loot.LootTable;

public final class BPLootTables {

    public static final ResourceKey<LootTable> HANGING_PEAR = create("gameplay/hanging_pear");

    private static ResourceKey<LootTable> create(final String id) {
        return ResourceKey.create(Registries.LOOT_TABLE,
                ResourceLocation.fromNamespaceAndPath(BountifulPears.MOD_ID, id));
    }

    private BPLootTables() {
    }
}

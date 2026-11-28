package com.thaistoanf.expandedstorage.datagen;

import com.thaistoanf.expandedstorage.compat.IdCompat;
import com.thaistoanf.expandedstorage.core.ChestTier;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

/**
 * Generates pickaxe mining tags, tool-tier tags, and piglin-guarded block tags.
 */
public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(
            FabricPackOutput output,
            CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider arg) {
        var pickaxe = builder(BlockTags.MINEABLE_WITH_PICKAXE);
        var stone = builder(BlockTags.NEEDS_STONE_TOOL);
        var iron = builder(BlockTags.NEEDS_IRON_TOOL);
        var diamond = builder(BlockTags.NEEDS_DIAMOND_TOOL);
        var piglins = builder(BlockTags.GUARDED_BY_PIGLINS);

        for (ChestTier tier : ChestTier.values()) {
            var key = ResourceKey.create(Registries.BLOCK, IdCompat.id(tier.blockId()));
            pickaxe.add(key);
            piglins.add(key);
            switch (tier.miningLevel()) {
                case ChestTier.MINING_STONE -> stone.add(key);
                case ChestTier.MINING_IRON -> iron.add(key);
                case ChestTier.MINING_DIAMOND -> diamond.add(key);
                default -> {
                }
            }
        }
    }
}

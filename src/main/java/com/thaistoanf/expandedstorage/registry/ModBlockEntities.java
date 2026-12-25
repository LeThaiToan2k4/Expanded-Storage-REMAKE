package com.thaistoanf.expandedstorage.registry;

import com.thaistoanf.expandedstorage.block.entity.ExpandedChestBlockEntity;
import com.thaistoanf.expandedstorage.compat.IdCompat;
import com.thaistoanf.expandedstorage.core.ChestTier;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.jspecify.annotations.NonNull;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

/** Registers a dedicated {@link BlockEntityType} per chest tier for strict double-chest pairing. */
public final class ModBlockEntities {
    private static final Map<@NonNull ChestTier, @NonNull BlockEntityType<@NonNull ExpandedChestBlockEntity>> TYPES = new EnumMap<>(ChestTier.class);

    static {
        for (ChestTier tier : ChestTier.values()) {
            BlockEntityType<@NonNull ExpandedChestBlockEntity> built = FabricBlockEntityTypeBuilder.create(
                    (pos, state) -> new ExpandedChestBlockEntity(tier, pos, state),
                    ModBlocks.get(tier)
            ).build();
            BlockEntityType<@NonNull ExpandedChestBlockEntity> type = Objects.requireNonNull(
                    Registry.<BlockEntityType<?>, BlockEntityType<@NonNull ExpandedChestBlockEntity>>register(
                            BuiltInRegistries.BLOCK_ENTITY_TYPE,
                            IdCompat.id(tier.blockId()),
                            built
                    )
            );
            TYPES.put(tier, type);
        }
    }

    private ModBlockEntities() {
    }

    public static BlockEntityType<@NonNull ExpandedChestBlockEntity> get(ChestTier tier) {
        return Objects.requireNonNull(TYPES.get(tier));
    }

    public static void register() {
        // Static initializer registers all block entity types after ModBlocks.
    }
}

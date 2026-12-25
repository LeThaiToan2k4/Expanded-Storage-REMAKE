package com.thaistoanf.expandedstorage.registry;

import com.thaistoanf.expandedstorage.compat.IdCompat;
import com.thaistoanf.expandedstorage.compat.NetworkCompat;
import com.thaistoanf.expandedstorage.screen.ExpandedChestScreenHandler;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.inventory.MenuType;
import org.jspecify.annotations.NonNull;

import java.util.Objects;

/** Registers the shared {@link ExpandedChestScreenHandler} screen handler type. */
public final class ModScreenHandlers {
    public static final MenuType<@NonNull ExpandedChestScreenHandler> EXPANDED_CHEST = Objects.requireNonNull(
            Registry.<MenuType<?>, MenuType<@NonNull ExpandedChestScreenHandler>>register(
                    BuiltInRegistries.MENU,
                    IdCompat.id("expanded_chest"),
                    NetworkCompat.createScreenHandlerType(ExpandedChestScreenHandler::new)
            )
    );

    private ModScreenHandlers() {
    }

    public static void register() {
        // Static initializer registers the screen handler type.
    }
}

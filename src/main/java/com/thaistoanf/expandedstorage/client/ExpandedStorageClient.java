package com.thaistoanf.expandedstorage.client;

import com.thaistoanf.expandedstorage.block.entity.ExpandedChestBlockEntity;
import com.thaistoanf.expandedstorage.core.ChestTier;
import com.thaistoanf.expandedstorage.core.ClientConfig;
import com.thaistoanf.expandedstorage.registry.ModBlockEntities;
import com.thaistoanf.expandedstorage.registry.ModScreenHandlers;
import com.thaistoanf.expandedstorage.screen.ExpandedChestScreen;
import com.thaistoanf.expandedstorage.screen.ExpandedChestScreenHandler;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

import java.util.Objects;

/** Client entrypoint registering the container screen and block entity renderers (3D item rendering uses 1.21.4+ special item models). */
@Environment(EnvType.CLIENT)
public class ExpandedStorageClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientConfig.get();
        Registry.register(
                BuiltInClientRegistries.MENU_SCREEN,
                Objects.requireNonNull(BuiltInRegistries.MENU.getKey(ModScreenHandlers.EXPANDED_CHEST)),
                (MenuScreens.ScreenConstructor<ExpandedChestScreenHandler, ExpandedChestScreen>) ExpandedChestScreen::new
        );

        for (ChestTier tier : ChestTier.values()) {
            BlockEntityRendererProvider<ExpandedChestBlockEntity, ExpandedChestBlockEntityRenderer.RenderState> provider =
                    new BlockEntityRendererProvider<>() {
                        @Override
                        public ExpandedChestBlockEntityRenderer create(Context ctx) {
                            return new ExpandedChestBlockEntityRenderer(ctx);
                        }
                    };
            Registry.register(
                    BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
                    Objects.requireNonNull(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.get(tier))),
                    provider
            );
        }
    }
}

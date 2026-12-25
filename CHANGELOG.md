# Changelog

All notable changes for the **Expanded Storage** Minecraft `26.4` Fabric port are documented in this file.
The format is based on Keep a Changelog.

## [1.0.1+26.4] - 2026-12-25

### Fixed
- Fixed a GUI mouse input regression in `ExpandedChestScreen` on Minecraft `26.3+` where left-clicking the UI Mode toggle button (`Adaptive Grid`, `Split-Wing`, `Smart Tabbed`), Light/Dark theme toggle button, and `Smart Tabbed` page tabs did not respond due to a legacy `click.button() == 0` check instead of `InputConstants.MOUSE_BUTTON_LEFT` (`1`). Restored button/tab click handling, UI click sound feedback, `updateSlotWidgets()` slot synchronization, and `ClientConfig` persistence.

## [1.0.0+26.4] - 2026-12-24

### Added
- Added official support for **Minecraft `26.4`** (Unobfuscated Official Mojang Mappings) on **Java `25`**, **Fabric Loader `0.20.1`**, and **Fabric API `0.169.4+26.4`**.
- Added `Slot.Section` categorization (`CONTAINER`, `INVENTORY`, `HOTBAR`) across all dynamic chest, player inventory, and hotbar slots in `ExpandedChestScreenHandler` for Minecraft `26.4`'s `SlotGroup` widget and keyboard navigation system.
- Verified both client (`runClient`) and dedicated server (`runServer`) startup compatibility on Minecraft `26.4` with standardized output artifact `build/libs/expandedstorage-rk-fabric-26.4-1.0.0.jar`.

### Changed
- Upgraded build toolchain to **Gradle `9.9.4`** and **Fabric Loom `1.20.2`** (`net.fabricmc.fabric-loom`).
- Migrated block sound registration in `ModBlocks` from removed `SoundType` to `ResourceKey<BlockSoundSet>` constants in `BlockSoundSets` (`COPPER`, `METAL`, `STONE`, `NETHERITE_BLOCK`).
- Migrated client menu screen and block entity renderer registration in `ExpandedStorageClient` to `BuiltInClientRegistries.MENU_SCREEN` and `BuiltInClientRegistries.BLOCK_ENTITY_RENDERER`.
- Migrated `RenderCompat#drawRegion` from `RenderPipelines.GUI_TEXTURED` to `GuiPipeline.TEXTURED`.
- Migrated `ExpandedChestScreen` to Minecraft `26.4`'s `AbstractContainerScreen` API (`extractRenderState(GuiGraphicsExtractor)`, `extractBackground(GuiGraphicsExtractor)`, `extractLabels(GuiGraphicsExtractor)`, `hasClickedOutside(double, double)`, `GuiGraphicsExtractor#mouseX`/`mouseY`, `SimpleSoundInstance.forUI(Holder<SoundEvent>)`, and `updateSlotWidgets()` synchronization on dynamic layout/tab changes).
- Hoisted `base.archivesName.get()` outside the `jar.from("LICENSE")` rename closure in `build.gradle` for clean Gradle 9 `--warning-mode=all` execution.
- Updated `gradle.properties`, `fabric.mod.json` (`"minecraft": "~26.4"`, `"fabricloader": ">=0.20.1"`, `"java": ">=25"`, `"fabric-api": ">=0.169.4+26.4"`), `README.md`, `docs/DOCUMENTATION_EN.md`, and `docs/DOCUMENTATION_VN.md`.
- Preserved the conflict-free `1.21.9+` / `26.1+` Expanded Copper Chest progression (`expandedstorage:copper_chest` registry ID, `Expanded Copper Chest` / `Ruong Dong Mo Rong` localization, and `"III"`, `"ICI"`, `"IBI"` shaped recipe with `minecraft:copper_block` at slot 8) and re-executed Fabric DataGen (`runDatagen`) across all 25 generated data pack JSON files.

### Fixed
- Allocated a distinct `BlockEntityRendererProvider` instance per chest tier when registering into `BuiltInClientRegistries.BLOCK_ENTITY_RENDERER` (`MappedRegistry` rejects shared stateless method-reference singletons across multiple keys).
- Ensured `ExpandedChestScreen#recomputeLayout` invokes `AbstractContainerScreen#updateSlotWidgets` so `SlotWidget` bounds and active states refresh immediately when opening chests, resizing windows, toggling layout modes (`Adaptive Grid`, `Split-Wing`, `Smart Tabbed`), or switching tabs.
- Verified zero client-side class imports in common/server packages to prevent `ClassNotFoundException` on Dedicated Servers.

### Removed
- Removed hardcoded machine-local `org.gradle.java.home` path from tracked `gradle.properties` so builds remain portable across environments.

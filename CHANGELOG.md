# Changelog

All notable changes for the **Expanded Storage** Minecraft `26.4.1` Fabric port are documented in this file.
The format is based on Keep a Changelog.

## [1.0.1+26.4.1] - 2026-12-25

### Fixed
- Fixed a GUI mouse input regression in `ExpandedChestScreen` on Minecraft `26.3+` where left-clicking the UI Mode toggle button (`Adaptive Grid`, `Split-Wing`, `Smart Tabbed`), Light/Dark theme toggle button, and `Smart Tabbed` page tabs did not respond due to a legacy `click.button() == 0` check instead of `InputConstants.MOUSE_BUTTON_LEFT` (`1`). Restored button/tab click handling, UI click sound feedback, `updateSlotWidgets()` slot synchronization, and `ClientConfig` persistence.

## [1.0.0+26.4.1] - 2026-12-25

### Added
- Added official support for **Minecraft `26.4.1`** (Unobfuscated Official Mojang Mappings) on **Java `25`**, **Fabric Loader `0.20.1`**, and **Fabric API `0.170.1+26.4.1`**.
- Verified both client (`runClient` with `-Dmixin.debug.verify=true`) and dedicated server (`runServer`) startup compatibility on Minecraft `26.4.1` with standardized output artifact `build/libs/expandedstorage-rk-fabric-26.4.1-1.0.0.jar`.

### Changed
- Updated target versions in `gradle.properties` and `fabric.mod.json` (`"minecraft": "~26.4.1"`, `"fabricloader": ">=0.20.1"`, `"java": ">=25"`, `"fabric-api": ">=0.170.1+26.4.1"`) on **Gradle `9.9.4`** and **Fabric Loom `1.20.2`**.
- Re-validated Fabric DataGen (`runDatagen`) across all 25 generated recipes, recipe advancements, block loot tables, and block tags against Minecraft `26.4.1`, preserving the conflict-free Expanded Copper Chest (`expandedstorage:copper_chest`) recipe progression.
- Updated `README.md`, `docs/DOCUMENTATION_EN.md`, and `docs/DOCUMENTATION_VN.md` to match the Minecraft `26.4.1` release and `0.170.1+26.4.1` Fabric API baseline.

### Fixed
- Added JSpecify `@NullMarked` `package-info.java` descriptors across all mod packages and explicit `@Nullable` / `@NonNull` type-use annotations and local null-narrowing checks across block, block entity, client renderer, screen, registry, data generation, and core layers, eliminating all 173 IDE JSpecify null-analysis and unused-lambda-parameter warnings (`0 errors, 0 warnings`).
- Verified `expandedstorage.accesswidener` (`validateAccessWidener`) and `Slot.Section` (`CONTAINER`, `INVENTORY`, `HOTBAR`) / `AbstractContainerScreen#updateSlotWidgets` integration against Minecraft `26.4.1` with zero compiler or Gradle warnings under `--warning-mode=all`.
- Verified zero client-side class imports in common/server packages and 100% localization key parity (`33/33` keys) across `en_us.json` and `vi_vn.json`.

### Removed
- Confirmed zero hardcoded local JDK paths, bloated documentation banners, or unused legacy mapping configurations in tracked build files and packaged artifacts.

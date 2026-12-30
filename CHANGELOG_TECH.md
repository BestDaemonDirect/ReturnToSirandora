# CHANGELOG_TECH

## RTS-A30-12-26

### Added
- Added a character-selection sound effect to `MenuScreen`.

### Changed
- Updated character and ability icon assets.
- Updated the `Castle` map.
- Reworked effect descriptions.
- Changed Lou's ability to grant two effects when used.

### Fixed
- Fixed the transition between `chaseTrack` and `worldTrack` in the `DEFAULT` state of `MatchAudioController`.
- Improved smooth music fading based on the distance between the player and the killer.
- Prevented excessive overlap between chase and world music.

## RTS-PRE-A27-12-26

### Added
- Added `PlayerNameRenderer` for rendering player names above characters.
- Added `ScreenFade` for fade-in and fade-out screen transitions.
- Introduced `character/combat/CombatSystem` and its supporting classes:
    - `Shapes` for hitbox outlines and shape definitions.
    - `CombatAttack` as a base class for custom attack implementations.
    - `CombatSystem` for managing attacks and related gameplay interactions.

### Changed
- Completely redesigned `GameAssets` as a centralized static asset manager.
- Added asset registration methods: `registerTexture`, `registerMusic`, `registerSound`, and `registerAtlas`.
- Added asset retrieval methods: `getTexture`, `getAtlas`, `getSound`, and `getMusic`.
- Added asset disposal methods: `destroyTexture`, `destroyMusic`, `destroySound`, and `destroyAtlas`.
- Reorganized the UI package: moved UI components from `game/ui/` to the root-level `ui/` package and separated reusable utilities and styles into `utils/` and `styles/`.
- Improved and automated `MatchSession` lifecycle management.
- Extended `MatchReloadable` with `detach()` as a safer way to detach components from the active match session.
- Established an extensible foundation for registering custom combat classes through character metadata.

## RTS-PRE-A16-12-26

### Added
- Added `Character.wantsMoving(boolean)` and `Character.getHealthSystem().kill()` as public methods.
- Added `MatchPlayer` listeners:
    - `onPlayerDead`
    - `onSurvivalDead`
    - `onProtectorDead`
    - `onBecomeGhost`
    - `onAllSurvivorsDead`
- Added `GameModeListener.onSetTime`.
- Added dynamic timer methods to `GameMode`: `addTime()`, `subTime()`, and `setTime()`.
- Added match result sound effects through `GameModeListener.onEnded(gm, winner)`:
    - `Winner.SURVIVORS` plays `survivals-wins`.
    - `Winner.KILLERS` plays `killers-wins`.
- Added the `survival-killed` sound effect for player deaths.
- Added `content/Usernames` for predefined NPC usernames.

### Changed
- Changed `Character.stop()`, `move()`, and `sprint(boolean)` from `public` to `protected`.
- Converted `Listenable` listeners into interfaces and introduced corresponding `Adapter` classes with empty callback implementations.
- Redesigned `MatchPlayers` player lifecycle and death handling, including replacement of dead characters with ghosts.
- Redesigned match callbacks around the static `MatchPlayer` class.
- Updated `MatchAudioController` world theme selection to prioritize the world's `musicId`, falling back to the world ID when it is null.
- Refactored most match-dependent classes to be initialized once and reused across match sessions.
- Improved null and missing-data messages in `content/Characters` and `content/Worlds`.
- Improved external system integration through match listeners, allowing audio, graphics, camera, and other systems to react to match events with less coupling.
- Updated `Track` audio state and transition handling.

## RTS-PRE-A07-12-26

### Added
- Added the `game/config` package for centralized game configuration and player data.
- Added `Options` for graphics, audio, and input settings.
- Added `Savable` as a reusable JSON-based loading and saving base class.
- Added `PlayerProfile` for account-related data, currency, selected characters, and character progression.
- Added `CharacterOptions` for character configuration and gameplay constants.
- Added automatic creation of the local `ReturnToSirandora/` data directory.

### Changed
- Replaced `CharacterSettings` with `CharacterOptions`.
- Prepared the configuration and profile infrastructure for future integration with gameplay systems.

## RTS-PRE-A04-12-26

### Added
- Added `AbilityManager`, replacing the previous approach of managing two separate `Ability` objects. It supports initializing between zero and four abilities per character.
- Added `CharacterSettings` for centralized character constants and configuration, including stamina, health, and multipliers.
- Added methods to `CharacterContract`: `world()`, `view()`, `stop()`, `move()`, `sprint(boolean)`, and `getVelocity()`.

### Changed
- Updated ghost mode and collision handling in `CollisionCategory`.
- Refactored stamina handling and removed unnecessary methods.
- Updated stamina behavior so regeneration is significantly slower after the character becomes exhausted.
- Updated `CharacterDescription` and `AbilityCharacterDescription` by removing unnecessary properties.
- Refactored `EntityContract`.
- Updated `game/ui/Abilities` and `game/input/MatchInput` to use the `AbilityManager` architecture.
- Updated `MatchAudioController` so each world description can define its own music ID.
- Updated `meta/characters` for the revised character descriptions.
- Added automatic discovery and registration of JSON files in `content/Characters` and `content/Worlds`.

# RTS-A30-12-26

### Added
- Added a new sound effect when selecting a character in `MenuScreen`.

### Changed
- Updated character icons.
- Updated ability icons.
- Updated the `Castle` map.
- Reworked the effects description.
- Reworked Lou's ability: using it now grants two effects.

### Fixed
- Fixed the transition between `chaseTrack` and `worldTrack` in the `DEFAULT` state of `MatchAudioController`.
- Improved smooth music fading based on the distance between the player and the killer.
- Prevented chase and world music from overlapping excessively.

<h1>RTS-PRE-A27-12-26</h1> 

- **Completely redesigned `GameAssets`** — transformed it into a centralized static asset manager, eliminating the need for instance creation and providing a unified interface for resource management.

- **Added new asset registration methods:**
  - `registerTexture(String, String)` — registers textures.
  - `registerMusic(String, String)` — registers music tracks.
  - `registerSound(String, String)` — registers sound effects.
  - `registerAtlas(String, String)` — registers texture atlases.

- **Added new asset retrieval methods:**
  - `getTexture(String)` — retrieves registered textures.
  - `getAtlas(String)` — retrieves registered texture atlases.
  - `getSound(String)` — retrieves registered sound effects.
  - `getMusic(String)` — retrieves registered music tracks.

- **Added new asset destruction methods:**
  - `destroyTexture(String)` — disposes of registered textures.
  - `destroyMusic(String)` — disposes of registered music tracks.
  - `destroySound(String)` — disposes of registered sound effects.
  - `destroyAtlas(String)` — disposes of registered texture atlases.
- **Completely reorganized the UI package** — moved all UI-related components from `game/ui/` to the new root-level `ui/` package. 
Introduced a clearer package structure, separating reusable utilities into `utils/`, UI styles into `styles/`, and keeping HUD components and future menu tabs in the root package. This reorganization also includes numerous improvements and refinements across the UI system that are too extensive to detail individually.

- **Improved and automated `MatchSession`** — fixed session lifecycle management and automated several session-related processes, making match transitions and session handling more reliable.

- **Added new graphics classes:**
  - `PlayerNameRenderer` — handles rendering player names above characters.
  - `ScreenFade` — provides a simple screen transition effect with fade-in and fade-out support.

- **Extended `MatchReloadable`** — introduced `detach()` as a safer alternative to hide-like methods, allowing components to properly detach themselves from the active match session without unnecessary lifecycle complications.

- **Introduced `character/combat/CombatSystem`** — added a new combat architecture consisting of several classes:
  - `Shapes` — provides hitbox outlines and shape definitions.
  - `CombatAttack` — serves as a parent class for custom attack implementations, allowing different attack types and behaviors to be created through inheritance.
  - `CombatSystem` — manages combat attacks and related gameplay interactions.

- **Improved combat extensibility** — although the current `CombatSystem` is still relatively lightweight and lacks advanced attack descriptions and complex mechanics, it already provides sufficient functionality to create custom combat classes and register them through character metadata. This establishes a foundation for expanding character-specific combat abilities and mechanics in the future.
- **Preparing for the first Alpha release** — the game is undergoing final development and refinement ahead of its first public Alpha release. Current efforts are focused on improving stability, polishing the UI, refining gameplay systems, and preparing the initial playable build.

<h1>RTS-PRE-A16-12-26</h1>

- **Added new methods to `Character`** — introduced `wantsMoving(boolean)` and `getHealthSystem().kill()` as new public methods.

- **Refactored `Character` methods** — changed `stop()`, `move()`, and `sprint(boolean)` from public to protected, restricting direct access and allowing subclasses to manage these operations internally.

- **Refactored listener architecture** — converted all `Listenable` listeners into interfaces and introduced corresponding `Adapter` classes with empty method implementations, allowing developers to override only the callbacks they need.

- **Completely redesigned `MatchPlayers`** — significantly reworked player lifecycle and death handling. When a player dies, their character disappears and is replaced by a ghost with its own spawn point and associated state. This provides a cleaner separation between living players and their ghost representations.

- **Introduced static `MatchPlayer` listener architecture** — redesigned match-related callbacks around the static `MatchPlayer` class, making player events easier to access and handle from external systems.

- **Added new `MatchPlayer` listeners:**
    - `onPlayerDead` — called when a player dies.
    - `onSurvivalDead` — called when a survivor dies.
    - `onProtectorDead` — called when a protector dies.
    - `onBecomeGhost` — called when a player transitions into ghost mode.
    - `onAllSurvivorsDead` — called when all survivors have been eliminated.

- **Extended `GameModeListener`** — introduced `onSetTime` to notify external systems about timer changes.

- **Added dynamic timer manipulation to `GameMode`** — introduced `addTime()`, `subTime()`, and `setTime()`. Timer changes now transition smoothly according to the configured change speed instead of being applied instantly.

- **Added match result sound effects** — `GameModeListener.onEnded(gm, winner)` now drives result-related audio:
    - `Winner.SURVIVORS` → plays `survivals-wins`.
    - `Winner.KILLERS` → plays `killers-wins`.

- **Added player death sound effects** — plays `survival-killed` when a player dies.

- **Improved external system integration** — the redesigned listeners provide a much cleaner and more convenient way for external systems such as audio, graphics, camera controllers, and other gameplay components to react to match events without tightly coupling themselves to match logic.

- **Improved content directory handling** — updated `content/Characters` and `content/Worlds` to provide more informative output when encountering null or missing data.

- **Added content/Usernames** — introduced a new class that maintains a collection of predefined usernames used to generate names for NPCs.

- **Updated `MatchAudioController` world theme selection** — `WORLD_THEME` now prioritizes the `musicId` defined in the world description. If `musicId` is null, it falls back to using the world's ID.

- **Fixed audio track switching** — resolved several bugs in `audio/staff/Track` related to music transitions and track state management.

- **Refactored match-related classes** — changed most match-dependent classes to be initialized only once and reused across different match sessions. Their internal state is now updated when the active session changes, reducing unnecessary object creation and improving lifecycle management.

<h1>RTS-PRE-A07-12-26</h1>  

- **Added `game/config` package** — introduced a centralized package for game configuration and player-related data management.

- **Added `Options`** — introduced a class for storing and managing game settings, including graphics, audio, and input configurations.

- **Added `Savable`** — introduced a base class for configuration and data persistence, providing reusable JSON-based loading and saving functionality.

- **Added `PlayerProfile`** — introduced a player profile responsible for storing account-related data, including currency, selected characters, and character progression data.

- **Added `CharacterOptions`** — introduced a class for managing character-related configuration and gameplay constants.

- **Removed `CharacterSettings`** — replaced it with CharacterOptions, which is now used to manage character-related settings.

- **Implemented local data directory creation** — configuration and profile classes automatically create the `ReturnToSirandora/` directory for storing local game data.

- **Prepared configuration infrastructure** — although these classes are not yet integrated into all gameplay systems, they are fully functional and ready for future integration.

<h1>RTS-PRE-A04-12-26</h1> 

- **Added `AbilityManager`** — replaced the previous approach of managing two separate `Ability` objects with a centralized manager. Characters can now dynamically initialize anywhere from 0 to 4 abilities, allowing more flexible ability configurations.

- **Improved ghost mode and collision handling** — fixed issues in `CollisionCategory`, allowing players to properly use ghost mode. Ghost players can no longer enter restricted special zones.

- **Refactored stamina handling** — removed unnecessary methods and simplified stamina management. Fixed several stamina-related issues. One known issue remains: stamina can still be consumed when standing directly against a wall. However, stamina is now usable more freely during normal movement. Once the player exhausts their stamina and reaches the `isExhausted` state, stamina regeneration becomes significantly slower.

- **Added `CharacterSettings`** — introduced a centralized class for character-related constants and configuration, including stamina, health, multipliers, and other gameplay parameters. Further expansion of this class is planned.

- **Updated character descriptions** — removed unnecessary properties from `CharacterDescription` and `AbilityCharacterDescription`.

- **Expanded `CharacterContract`** — added several new methods, including `.world()`, `.view()`, `.stop()`, `.move()`, `.sprint(boolean)`, and `.getVelocity()`. Also refactored `EntityContract`.

- **Refactored ability-related systems** — updated `game/ui/Abilities` and `game/input/MatchInput` to work with the new `AbilityManager` architecture.

- **Updated `MatchAudioController`** — introduced a small change allowing each world description to define its own music ID.

- **Updated character metadata** — made changes to `meta/characters` to accommodate the updated character descriptions.

- **Implemented automatic content directory loading** — `content/Characters` and `content/Worlds` can now automatically discover and register JSON files from their respective directories, eliminating the need for manual registration.
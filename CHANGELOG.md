# RTS-P07-12-26

- **Added `game/config` package** — introduced a centralized package for game configuration and player-related data management.

- **Added `Options`** — introduced a class for storing and managing game settings, including graphics, audio, and input configurations.

- **Added `Savable`** — introduced a base class for configuration and data persistence, providing reusable JSON-based loading and saving functionality.

- **Added `PlayerProfile`** — introduced a player profile responsible for storing account-related data, including currency, selected characters, and character progression data.

- **Added `CharacterOptions`** — introduced a class for managing character-related configuration and gameplay constants.

- **Removed CharacterSettings** — replaced it with CharacterOptions, which is now used to manage character-related settings.

- **Implemented local data directory creation** — configuration and profile classes automatically create the `ReturnToSirandora` directory for storing local game data.

- **Prepared configuration infrastructure** — although these classes are not yet integrated into all gameplay systems, they are fully functional and ready for future integration.
<br>
# RTS-P04-12-26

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
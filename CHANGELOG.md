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
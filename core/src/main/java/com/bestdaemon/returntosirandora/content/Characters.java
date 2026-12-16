package com.bestdaemon.returntosirandora.content;

import java.util.HashMap;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class Characters {

        public static final CharacterDescription NULL_CHARACTER = new CharacterDescription();

        private static final HashMap<String, CharacterDescription> CHARACTERS = new HashMap<>();

        public static void init() {
                FileHandle directory = Path.meta("characters");

                if (!directory.exists() || !directory.isDirectory()) {
                        Logs.warning("Characters", "Characters directory not found: " + directory.path());
                        return;
                }

                for (FileHandle file : directory.list()) {
                        if (file.isDirectory() || !file.extension().equalsIgnoreCase("json")) {
                                continue;
                        }

                        register(file);
                }


                Logs.info("Characters", "Loaded " + CHARACTERS.size() + " characters.");

        }

        private static void register(FileHandle file) {
                CharacterDescription character = new CharacterDescription(file);

                if (character.isNull()) {
                        Logs.warning("Characters", "Id is Null: " + file.path());
                        return;
                }

                if (CHARACTERS.containsKey(character.getId())) {
                        Logs.warning("Characters", character.getId() + " already exists");
                        return;
                }

                CHARACTERS.put(character.getId(), character);
        }


        // Get by id
        public static CharacterDescription get(String id) {
                return CHARACTERS.getOrDefault(id, NULL_CHARACTER);
        }

        // Get all
        public static Array<CharacterDescription> all(){
                return new Array<>(CHARACTERS.values().toArray(new CharacterDescription[0]));
        }

        // Get by role
        public static Array<CharacterDescription> byRole(CharacterDescription.CharacterRole chrRole) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getRole() == chrRole) {
                                filtered.add(chr);
                        }
                }

                return filtered;
        }

        public static Array<CharacterDescription> byClass(CharacterDescription.CharacterClass chrClass) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getCharacterClass() == chrClass) {
                        filtered.add(chr);
                        }
                }

                return filtered;
        }

        public static Array<CharacterDescription> byRarity(CharacterDescription.CharacterRarity chrRarity) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getRarity() == chrRarity) {
                        filtered.add(chr);
                        }
                }

                return filtered;
        }

      
}

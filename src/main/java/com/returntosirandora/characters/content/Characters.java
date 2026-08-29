package com.returntosirandora.characters.content;

import java.util.HashMap;
import java.util.List;

import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.utils.ULogs;
import com.returntosirandora.utils.UPath;

public class Characters {
        // Killers
        public static CharacterDescription FRED;
        public static CharacterDescription XOR;
        public static CharacterDescription TREVOR;
        public static CharacterDescription NULLEAN;
        public static CharacterDescription PROJECTILE;
        public static CharacterDescription GILBERT;
        public static CharacterDescription RAYAN;
        public static CharacterDescription PERLIN;
        public static CharacterDescription ULTH;
        public static CharacterDescription REDIS;
        public static CharacterDescription ALGOL;
        public static CharacterDescription DREADMATRIX;

        // Survivals
        public static CharacterDescription WILL;
        public static CharacterDescription REMI;
        public static CharacterDescription LUMI;
        public static CharacterDescription MAVEN;
        public static CharacterDescription GRADLE;
        public static CharacterDescription GROK;
        public static CharacterDescription SUMMON;
        public static CharacterDescription JULIAN;
        public static CharacterDescription DJIKSTRA;
        public static CharacterDescription OMNIREST;

        // Defenders
        public static CharacterDescription HANK;
        public static CharacterDescription DEIMOS;
        public static CharacterDescription ROSEMARY;
        public static CharacterDescription SYLVESTR;
        public static CharacterDescription GOCHAWADEN;

        // Main
        private static final CharacterDescription NULL_CHARACTER = new CharacterDescription();
        private static final HashMap<String, CharacterDescription> CHARACTERS = new HashMap<>();

        public static void init() {

                FRED = register(new CharacterDescription(UPath.meta("characters/fred.json")));
                DREADMATRIX = register(new CharacterDescription(UPath.meta("characters/dreadmatrix.json")));

                XOR = register(new CharacterDescription("xor"));
                TREVOR = register(new CharacterDescription("trevor"));
                NULLEAN = register(new CharacterDescription("nullean"));
                PROJECTILE = register(new CharacterDescription("projectile"));
                GILBERT = register(new CharacterDescription("gilbert"));
                RAYAN = register(new CharacterDescription("rayan"));
                PERLIN = register(new CharacterDescription("perlin"));
                ULTH = register(new CharacterDescription("ulth"));
                REDIS = register(new CharacterDescription("redis"));
                ALGOL = register(new CharacterDescription("algol"));

                WILL = register(new CharacterDescription(UPath.meta("characters/will.json")));
                REMI = register(new CharacterDescription("remi"));
                LUMI = register(new CharacterDescription("lumi"));
                MAVEN = register(new CharacterDescription("maven"));
                GRADLE = register(new CharacterDescription("gradle"));
                GROK = register(new CharacterDescription("grok"));
                SUMMON = register(new CharacterDescription("summon"));
                JULIAN = register(new CharacterDescription("julian"));
                DJIKSTRA = register(new CharacterDescription("djikstra"));
                OMNIREST = register(new CharacterDescription("omnirest"));

                HANK = register(new CharacterDescription("hank"));
                DEIMOS = register(new CharacterDescription("deimos"));
                ROSEMARY = register(new CharacterDescription("rosemary"));
                SYLVESTR = register(new CharacterDescription("sylvestr"));
                GOCHAWADEN = register(new CharacterDescription("gochawaden"));

        }

        private static CharacterDescription register(CharacterDescription character) {
                if (character.isNull()) {
                        ULogs.warning(character.getId() + " is NULL, check metadata.");
                        return character;
                }

                if (CHARACTERS.containsKey(character.getId())) {
                        ULogs.warning(character.getId() + " already exists");
                        return character;
                }

                CHARACTERS.put(character.getId(), character);
                return character;
        }

        public static CharacterDescription get(String id) {
                return CHARACTERS.getOrDefault(id, NULL_CHARACTER);
        }

        public static List<CharacterDescription> getAll() {
                return List.copyOf(CHARACTERS.values()).reversed();
        }

        public static CharacterDescription getNull() {
                return NULL_CHARACTER;
        }

}

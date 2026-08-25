package com.returntosirandora.characters.content;

import java.util.HashMap;

import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.utils.UPath;
import com.returntosirandora.utils.ULogs;

/*
Return to Sirandora characters

**JSON attributes**

name - String 
desc - String 

type - ChrType
class - ChrClass
rarity - ChrRarity

attribute.health - int
attribute.damage - int
attribute.speed - int
attribute.speedUp - int
attribute.stamina - int

path.atlas - String
path.portrait - String


*/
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

                WILL = register(new CharacterDescription(UPath.meta("characters/will.json")));

        }

        private static CharacterDescription register(CharacterDescription character) {
                if (!character.getId().equals("null")) {
                        CHARACTERS.put(character.getId(), character);
                        ULogs.info("char", character.getId() + " done");
                } else {
                        ULogs.warning("Character is null, continue");
                }
                return character;
        }

        public static CharacterDescription get(String id) {
                return CHARACTERS.getOrDefault(id, NULL_CHARACTER);
        }

}

package com.bestdaemon.returntosirandora.characters.content;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.characters.enums.CharacterType;
import com.bestdaemon.returntosirandora.characters.enums.CharacterClass;
import com.bestdaemon.returntosirandora.characters.enums.CharacterRarity;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;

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
        public static CharacterDescription LEXUTLTRAMAN;
        public static CharacterDescription VERILOG;

        // Survivals
        public static CharacterDescription LOU;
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
        public static CharacterDescription AMPLIY;
        public static CharacterDescription BESTSHOT;
      

        // Protectos
        public static CharacterDescription HANK;
        public static CharacterDescription DEIMOS;
        public static CharacterDescription ROSEMARY;
        public static CharacterDescription SYLVESTR;
        public static CharacterDescription GOCHAWADEN;
        public static CharacterDescription RICOH;
        public static CharacterDescription GOODWIN;
        public static CharacterDescription DESERTER;
        public static CharacterDescription MAGICMAG;
        public static CharacterDescription FLEXMONTALO;
        public static CharacterDescription MRTEA;
        public static CharacterDescription BOB;
        public static CharacterDescription DARRYL;

        // Main
        public static final CharacterDescription NULL_CHARACTER = new CharacterDescription();
        private static final HashMap<String, CharacterDescription> CHARACTERS = new HashMap<>();

        public static void init() {

                FRED = register(new CharacterDescription(UPath.meta("characters/fred.json")));
                DREADMATRIX = register(new CharacterDescription(UPath.meta("characters/dreadmatrix.json")));

                LOU = register(new CharacterDescription(UPath.meta("characters/lou.json")));
                WILL = register(new CharacterDescription(UPath.meta("characters/will.json")));
                REMI = register(new CharacterDescription(UPath.meta("characters/remi.json")));
                SUMMON = register(new CharacterDescription(UPath.meta("characters/summon.json")));

                HANK = register(new CharacterDescription(UPath.meta("characters/hank.json")));
                

        }

        private static CharacterDescription register(CharacterDescription character) {
                if (character.isNull()) {
                        ULogs.warning(character.getName() + " is NULL, check metadata.");
                        return character;
                }

                if (CHARACTERS.containsKey(character.getId())) {
                        ULogs.warning(character.getId() + " already exists");
                        return character;
                }

                CHARACTERS.put(character.getId(), character);
                return character;
        }


        // Get by id
        public static CharacterDescription get(String id) {
                return CHARACTERS.getOrDefault(id, NULL_CHARACTER);
        }

        // Get all
        public static Array<CharacterDescription> all(){
                return new Array<>(CHARACTERS.values().toArray(new CharacterDescription[0]));
        }

        // Get by type
        public static Array<CharacterDescription> byType(CharacterType chrType) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getTypeCharacter() == chrType) {
                        filtered.add(chr);
                        }
                }

                return filtered;
        }

        public static Array<CharacterDescription> byClass(CharacterClass chrClass) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getClassCharacter() == chrClass) {
                        filtered.add(chr);
                        }
                }

                return filtered;
        }

        public static Array<CharacterDescription> byRarity(CharacterRarity chrRarity) {
                Array<CharacterDescription> filtered = new Array<>();

                for (CharacterDescription chr : CHARACTERS.values()) {
                        if (chr.getRarity() == chrRarity) {
                        filtered.add(chr);
                        }
                }

                return filtered;
        }

      
}

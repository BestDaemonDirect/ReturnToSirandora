package com.bestdaemon.returntosirandora.content;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class Characters {
        // Proto
        public static CharacterDescription A_PROTO;

        // Killers
        public static CharacterDescription FRED;
        public static CharacterDescription DREADMATRIX;
        public static CharacterDescription DOLL;
        public static CharacterDescription PERLIN;
        public static CharacterDescription XOR;
        public static CharacterDescription TREVOR;
        public static CharacterDescription PROJECTILE;
        public static CharacterDescription GILBERT;
        public static CharacterDescription MASKY;
        public static CharacterDescription LORD_GEOMETRICAL;
        public static CharacterDescription LORD_FRAG;
        public static CharacterDescription LORD_ALGOL;
        public static CharacterDescription FRAUGSTER;
        public static CharacterDescription NULLEAN;
        public static CharacterDescription ULT_H;
        public static CharacterDescription REDIS;
        public static CharacterDescription LEX_ULTRA_MAN;
        public static CharacterDescription MARTHA;


        // Survivals
        public static CharacterDescription LOU;
        public static CharacterDescription WILL;
        public static CharacterDescription REMI;
        public static CharacterDescription SUMMON;
        public static CharacterDescription LUMI;
        public static CharacterDescription MAVEN;
        public static CharacterDescription GRADLE;
        public static CharacterDescription GROK;
        public static CharacterDescription JULIAN;
        public static CharacterDescription DJIKSTRA;
        public static CharacterDescription OMNIREST;
        public static CharacterDescription AMPLIY;
        public static CharacterDescription BESTSHOT;
        public static CharacterDescription ALLY;
        public static CharacterDescription STEVE;
      

        // Protectors
        public static CharacterDescription HANK;
        public static CharacterDescription DEIMOS;
        public static CharacterDescription ROSEMARY;
        public static CharacterDescription SYLVESTR;
        public static CharacterDescription GOCHAWADEN;
        public static CharacterDescription RICOH;
        public static CharacterDescription GOODWIN;
        public static CharacterDescription DESERTER;
        public static CharacterDescription MAGICMAG;

        // Main
        public static final CharacterDescription NULL_CHARACTER = new CharacterDescription();
        private static final HashMap<String, CharacterDescription> CHARACTERS = new HashMap<>();

        public static void init() {
                A_PROTO = register(new CharacterDescription(Path.meta("characters/Aproto.json")));

                FRED = register(new CharacterDescription(Path.meta("characters/fred.json")));
                DREADMATRIX = register(new CharacterDescription(Path.meta("characters/dreadmatrix.json")));

                LOU = register(new CharacterDescription(Path.meta("characters/lou.json")));
                WILL = register(new CharacterDescription(Path.meta("characters/will.json")));
                REMI = register(new CharacterDescription(Path.meta("characters/remi.json")));
                SUMMON = register(new CharacterDescription(Path.meta("characters/summon.json")));

                HANK = register(new CharacterDescription(Path.meta("characters/hank.json")));

                

        }

        private static CharacterDescription register(CharacterDescription character) {
                if (character.isNull()) {
                        Logs.warning(character.getName() + " is NULL, check metadata.");
                        return character;
                }

                if (CHARACTERS.containsKey(character.getId())) {
                        Logs.warning(character.getId() + " already exists");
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

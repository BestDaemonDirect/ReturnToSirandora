package com.returntosirandora.characters.content;

import java.util.HashMap;

import com.badlogic.gdx.Gdx;
import com.returntosirandora.characters.defenition.CharacterDescription;
//import com.returntosirandora.content.titles.Titles;

/*
Return to Sirandora characters

**JSON attributes**

name 
desc

type
class
rarity

attribute.health
attribute.damage
attribute.speed
attribute.speedUp
attribute.stamina

path.atlas
path.portrait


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
        private static final HashMap<Integer, CharacterDescription> CHARACTERS = new HashMap<>();

        public static void init() {
                FRED = register(new CharacterDescription(Gdx.files.internal("assets/meta/characters/fred.json")));

        }

        private static CharacterDescription register(CharacterDescription character) {
                CHARACTERS.put(character.getId(), character);
                return character;
        }

        public static CharacterDescription get(int id) {
                return CHARACTERS.getOrDefault(id, NULL_CHARACTER);
        }

}

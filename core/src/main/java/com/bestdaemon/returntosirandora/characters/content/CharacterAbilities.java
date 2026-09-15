package com.bestdaemon.returntosirandora.characters.content;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterAbilityDescription;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;

public class CharacterAbilities {
    // Fred ability
    public static CharacterAbilityDescription ABILITY_FRED_0;
    public static CharacterAbilityDescription ABILITY_FRED_1;

    // Dread Matrix ability
    public static CharacterAbilityDescription ABILITY_DREADMATRIX_0;
    public static CharacterAbilityDescription ABILITY_DREADMATRIX_1;

    // Lou ability
    public static CharacterAbilityDescription ABILITY_LOU_0;
    public static CharacterAbilityDescription ABILITY_LOU_1;

    // Will ability
    public static CharacterAbilityDescription ABILITY_WILL_0;
    public static CharacterAbilityDescription ABILITY_WILL_1;

    // Remi ability
    public static CharacterAbilityDescription ABILITY_REMI_0;
    public static CharacterAbilityDescription ABILITY_REMI_1;

    // Summon ability
    public static CharacterAbilityDescription ABILITY_SUMMON_0;
    public static CharacterAbilityDescription ABILITY_SUMMON_1;

    // Hank ability
    public static CharacterAbilityDescription ABILITY_HANK_0;
    public static CharacterAbilityDescription ABILITY_HANK_1;

    // Main
    private static final CharacterAbilityDescription NULL_ABILITIY = new CharacterAbilityDescription();
    private static final HashMap<String, CharacterAbilityDescription> ABILITIES = new HashMap<>();

    public static void init() {
        ABILITY_FRED_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/0.json")));
        ABILITY_FRED_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/1.json")));

        ABILITY_DREADMATRIX_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/dreadmatrix/0.json")));
        ABILITY_DREADMATRIX_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/dreadmatrix/1.json")));

        ABILITY_LOU_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/lou/0.json")));
        ABILITY_LOU_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/lou/1.json")));

        ABILITY_WILL_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/0.json")));
        ABILITY_WILL_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/1.json")));

        ABILITY_REMI_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/remi/0.json")));
        ABILITY_REMI_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/remi/1.json")));

        ABILITY_SUMMON_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/summon/0.json")));
        ABILITY_SUMMON_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/summon/1.json")));

        ABILITY_HANK_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/hank/0.json")));
        ABILITY_HANK_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/hank/1.json")));

    }

    private static CharacterAbilityDescription register(CharacterAbilityDescription ability) {
        CharacterDescription character = Characters.get(ability.getChrId());
        if (!character.isNull()) {
            switch (ability.getWhichAbility()) {
                case 0 ->  character.setAbility1(ability);
                case 1 ->  character.setAbility2(ability);
                default ->ULogs.warning(ability + " third slot is not exist");
            }
        } else {
            ULogs.warning(ability + "`s character is NULL! check meta.");
            return ability;
        }

        if (ability.isNull()){
            ULogs.warning(ability + " is NULL! check meta.");
            return ability;
        }

        if (ABILITIES.containsKey(ability.getId())){
            ULogs.warning(ability + " already exists");
            return ability;
        }

        ABILITIES.put(ability.getId(), ability);
        return ability;
    }

    public static CharacterAbilityDescription get(int id) {
        return ABILITIES.getOrDefault(id, NULL_ABILITIY);
    }

    public static Array<CharacterAbilityDescription> byChr(String chrId){
        Array<CharacterAbilityDescription> abilities = new Array<>();

        for (CharacterAbilityDescription ability : ABILITIES.values()) {
            if (ability.getChrId().equals(chrId)) {
                abilities.add(ability);
            }
        }

        return abilities;
    }

    public static CharacterAbilityDescription byChr(String chrId, int whichAbility){
        for (CharacterAbilityDescription ability : ABILITIES.values()) {
            if (ability.getChrId().equals(chrId) && ability.getWhichAbility() == whichAbility) {
                return ability;
            }
        }

        return NULL_ABILITIY;
    }

    public static Array<CharacterAbilityDescription> all(){
        return new Array<>(ABILITIES.values().toArray(new CharacterAbilityDescription[0]));
    }

}

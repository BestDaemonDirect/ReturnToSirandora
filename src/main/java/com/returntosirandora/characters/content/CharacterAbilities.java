package com.returntosirandora.characters.content;

import java.util.HashMap;

import com.returntosirandora.characters.defenition.CharacterAbilityDescription;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.utils.ULogs;
import com.returntosirandora.utils.UPath;

public class CharacterAbilities {
    // Fred ability
    public static CharacterAbilityDescription ABILITY_FRED_0;
    public static CharacterAbilityDescription ABILITY_FRED_1;

    // Wil ability
    public static CharacterAbilityDescription ABILITY_WILL_0;
    public static CharacterAbilityDescription ABILITY_WILL_1;

    // Main
    private static final CharacterAbilityDescription NULL_ABILITIY = new CharacterAbilityDescription();
    private static final HashMap<Integer, CharacterAbilityDescription> ABILITIES = new HashMap<>();

    public static void init() {
        ABILITY_FRED_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/0.json")));
        ABILITY_FRED_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/1.json")));

        ABILITY_WILL_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/0.json")));
        ABILITY_WILL_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/1.json")));
    }

    private static CharacterAbilityDescription register(CharacterAbilityDescription ability) {
        CharacterDescription character = Characters.get(ability.getChrId());
        if (ability.getWhichAbility() == 0) {
            character.setAbility1(ability);
            ULogs.info("char", character.getId() + " ability 1 done");
        } else if (ability.getWhichAbility() == 1) {
            character.setAbility2(ability);
            ULogs.info("char", character.getId() + " ability 2 done");
        } else {
            ULogs.warning(character.getId() + " missing ability");
        }

        ABILITIES.put(ability.getId(), ability);
        return ability;
    }

    public static CharacterAbilityDescription get(int id) {
        return ABILITIES.getOrDefault(id, NULL_ABILITIY);
    }

}

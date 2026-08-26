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

    // Will ability
    public static CharacterAbilityDescription ABILITY_WILL_0;
    public static CharacterAbilityDescription ABILITY_WILL_1;

    // Dread Matrix ability
    public static CharacterAbilityDescription ABILITY_DREADMATRIX_0;
    public static CharacterAbilityDescription ABILITY_DREADMATRIX_1;

    // Main
    private static final CharacterAbilityDescription NULL_ABILITIY = new CharacterAbilityDescription();
    private static final HashMap<Integer, CharacterAbilityDescription> ABILITIES = new HashMap<>();

    public static void init() {
        ABILITY_FRED_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/0.json")));
        ABILITY_FRED_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/fred/1.json")));

        ABILITY_WILL_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/0.json")));
        ABILITY_WILL_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/will/1.json")));

        ABILITY_DREADMATRIX_0 = register(new CharacterAbilityDescription(UPath.meta("abilities/dreadmatrix/0.json")));
        ABILITY_DREADMATRIX_1 = register(new CharacterAbilityDescription(UPath.meta("abilities/dreadmatrix/1.json")));
    }

    private static CharacterAbilityDescription register(CharacterAbilityDescription ability) {
        CharacterDescription character = Characters.get(ability.getChrId());
        if (!character.isNull()) {
            if (ability.getWhichAbility() == 0) {
                character.setAbility1(ability);
            } else if (ability.getWhichAbility() == 1) {
                character.setAbility2(ability);
            } else {
                ULogs.warning(ability.getChrId() + " " + ability + " third slot is not exist");
            }
        } else {
            ULogs.warning(ability + " character is null! check meta.");
        }

        ABILITIES.put(ability.getId(), ability);
        return ability;
    }

    public static CharacterAbilityDescription get(int id) {
        return ABILITIES.getOrDefault(id, NULL_ABILITIY);
    }

}

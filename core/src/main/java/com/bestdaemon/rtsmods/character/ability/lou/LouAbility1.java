package com.bestdaemon.rtsmods.character.ability.lou;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;

public class LouAbility1 extends Ability {
    public LouAbility1(AbilityDescription description){
        super(description);
    }

    @Override
    public void onBegin(CharacterContract player) {
        player.speedMod().increase(0.5f);
        player.getStaminaSystem().getStaminaDrainMod().decrease(0.7f);
    }

    @Override
    public void onUpdate(CharacterContract player, float deltaTime) {

    }

    @Override
    public void onRemove(CharacterContract player) {
        player.speedMod().decrease(0.5f);
        player.getStaminaSystem().getStaminaDrainMod().increase(0.7f);
    }
}


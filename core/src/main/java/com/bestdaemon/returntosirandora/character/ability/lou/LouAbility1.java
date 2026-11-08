package com.bestdaemon.returntosirandora.character.ability.lou;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;

public class LouAbility1 extends Ability {
    public LouAbility1(AbilityDescription description){
        super(description);
    }

    @Override
    public void onBegin(Character player) {
        player.getSpeedSystem().getSpeedMod().increase(0.5f);
        player.getStaminaSystem().getStaminaDrainMod().decrease(0.7f);
    }

    @Override
    public void onUpdate(Character player, float deltaTime) {
        super.onUpdate(player, deltaTime);
    }

    @Override
    public void onRemove(Character player) {
        player.getSpeedSystem().getSpeedMod().decrease(0.5f);
        player.getStaminaSystem().getStaminaDrainMod().increase(0.7f);
    }
}


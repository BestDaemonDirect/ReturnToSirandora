package com.bestdaemon.rtsmods.character.ability.lou;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.effects.Effects;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;

public class LouAbility1 extends Ability {
    public LouAbility1(AbilityDescription description){
        super(description);
    }

    @Override
    public void onBegin(CharacterContract player) {
        player.addEffect(Effects.BETTER_SPEED_EFFECT_II.copy());
        player.addEffect(Effects.BETTER_STAMINA_II.copy());
    }

    @Override
    public void onUpdate(CharacterContract player, float deltaTime) {

    }

    @Override
    public void onRemove(CharacterContract player) {
    }
}


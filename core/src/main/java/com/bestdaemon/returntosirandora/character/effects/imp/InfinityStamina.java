package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class InfinityStamina extends Effect {
    public InfinityStamina(float duration){
        super(duration);
    }


    @Override
    public Effect copy() {
        return new InfinityStamina(duration).info(group, fullName, iconKey, priority);
    }

    @Override
    public void onUpdate(CharacterContract player, float deltaTime) {
        player.getStaminaSystem().regenStamina(deltaTime);
    }

    @Override
    public void onApply(CharacterContract player) {
        player.getStaminaSystem().setInfinity(true);
        player.getStaminaSystem().setExhausted(false);
    }

    @Override
    public void onRemove(CharacterContract player) {
        player.getStaminaSystem().setInfinity(false);
        
    }
}

package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class InfinityStamina extends Effect {
    public InfinityStamina(float duration){
        this(duration, "Infinity Stamina", 0);
    }

    public InfinityStamina(float duration, String fullName, int priority){
        super(duration, "infinity-stamina", fullName, "EffectInfinityStamina", priority);
    }

    @Override
    public Effect copy() {
        return new InfinityStamina(duration, fullName, priority);
    }

    @Override
    public void onUpdate(Character player, float deltaTime) {
        player.getStaminaSystem().regenStamina(deltaTime);
    }

    @Override
    public void onApply(Character player) {
        player.getStaminaSystem().setInfinity(true);
        player.getStaminaSystem().setExhausted(false);
    }

    @Override
    public void onRemove(Character player) {
        player.getStaminaSystem().setInfinity(false);
        
    }
}

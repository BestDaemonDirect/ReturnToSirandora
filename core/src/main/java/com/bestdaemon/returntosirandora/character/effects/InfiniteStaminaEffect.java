package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class InfiniteStaminaEffect extends BaseEffect{
    public InfiniteStaminaEffect(float duration){
        super(duration, "modStaminaUp");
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

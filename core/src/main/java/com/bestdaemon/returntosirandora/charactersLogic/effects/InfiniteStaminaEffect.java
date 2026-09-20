package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class InfiniteStaminaEffect extends BaseEffect{
    public InfiniteStaminaEffect(float duration){
        super(duration, "infinite-stamina");
    }

    @Override
    protected void onUpdate(Character player, float deltaTime) {
        player.regenStamina(deltaTime);
        
    }

    @Override
    public void onApply(Character player) {
        player.isInfiniteStamina = true;
        player.isExhausted = false;
    }

    @Override
    public void onRemove(Character player) {
        player.isInfiniteStamina = false;
        
    }
}

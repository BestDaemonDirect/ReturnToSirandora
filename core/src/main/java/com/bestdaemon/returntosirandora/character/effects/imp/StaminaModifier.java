package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class StaminaModifier extends SpeedModifier {
    public StaminaModifier(float duration, float coefficient, boolean isPositive){
        super(duration, coefficient, isPositive);
    }

    @Override
    public Effect copy() {
        return new StaminaModifier(duration, coefficient, isPositive).info(group, fullName, iconKey, priority);
    }

    @Override
    public void onApply(CharacterContract player) {
        if (isPositive){
            player.getStaminaSystem().getStaminaRegenMod().increase(coefficient);
            player.getStaminaSystem().getStaminaDrainMod().decrease(coefficient);
        } else {
            player.getStaminaSystem().getStaminaRegenMod().decrease(coefficient);
            player.getStaminaSystem().getStaminaDrainMod().increase(coefficient);
        }
    }

    @Override
    public void onRemove(CharacterContract player) {
        if (isPositive){
            player.getStaminaSystem().getStaminaRegenMod().decrease(coefficient);
            player.getStaminaSystem().getStaminaDrainMod().increase(coefficient);
        } else {
            player.getStaminaSystem().getStaminaRegenMod().increase(coefficient);
            player.getStaminaSystem().getStaminaDrainMod().decrease(coefficient);
        }
    }
}

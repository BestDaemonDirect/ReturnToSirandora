package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class SpeedModifier extends Effect {
    public float coefficient;
    public boolean isPositive;

    public SpeedModifier(float duration, float coefficient, boolean isPositive){
        super(duration);
        this.coefficient = coefficient;
        this.isPositive = isPositive;
    }

    @Override
    public Effect copy() {
        return new SpeedModifier(duration, coefficient, isPositive).info(group, fullName, iconKey, priority);
    }

    @Override
    public void onApply(CharacterContract player) {
        if (isPositive)
            player.speedMod().increase(coefficient);
        else
            player.speedMod().decrease(coefficient);
    }

    @Override
    public void onRemove(CharacterContract player) {
        if (isPositive)
            player.speedMod().decrease(coefficient);
        else
            player.speedMod().increase(coefficient);
    }
}

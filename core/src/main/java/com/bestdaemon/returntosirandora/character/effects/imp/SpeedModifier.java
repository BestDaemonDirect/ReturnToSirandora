package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class SpeedModifier extends Effect {
    public float speed;
    public boolean isPositive;

    public SpeedModifier(float duration, float speed, boolean isPositive){
        super(duration, "modBetterStamina");
        this.speed = speed;
        this.isPositive = isPositive;
    }

    @Override
    public Effect copy() {
        return null;
    }

    @Override
    public void onApply(CharacterContract player) {
        if (isPositive)
            player.getSpeedSystem().getSpeedMod().increase(speed);
        else
            player.getSpeedSystem().getSpeedMod().decrease(speed);
    }

    @Override
    public void onRemove(CharacterContract player) {
        if (isPositive)
            player.getSpeedSystem().getSpeedMod().decrease(speed);
        else
            player.getSpeedSystem().getSpeedMod().increase(speed);
    }
}

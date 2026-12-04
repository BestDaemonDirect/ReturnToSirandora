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
            player.speedMod().increase(speed);
        else
            player.speedMod().decrease(speed);
    }

    @Override
    public void onRemove(CharacterContract player) {
        if (isPositive)
            player.speedMod().decrease(speed);
        else
            player.speedMod().increase(speed);
    }
}

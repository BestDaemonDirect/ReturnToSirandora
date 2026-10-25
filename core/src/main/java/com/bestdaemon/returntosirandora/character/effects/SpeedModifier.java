package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class SpeedModifier extends Effect{
    public float speed;
    public boolean isPositive;

    public SpeedModifier(float duration, float speed, boolean isPositive){
        super(duration, "modBetterStamina");
        this.speed = speed;
        this.isPositive = isPositive;
    }

    @Override
    public void onApply(com.bestdaemon.returntosirandora.character.Character player) {
        if (isPositive)
            player.getSpeedPercept().increase(speed);
        else
            player.getSpeedPercept().decrease(speed);
    }

    @Override
    public void onRemove(Character player) {
        if (isPositive)
            player.getSpeedPercept().decrease(speed);
        else
            player.getSpeedPercept().increase(speed);
    }
}

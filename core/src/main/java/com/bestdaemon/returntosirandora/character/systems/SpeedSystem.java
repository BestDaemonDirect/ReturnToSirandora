package com.bestdaemon.returntosirandora.character.systems;

import com.badlogic.gdx.math.MathUtils;

public class SpeedSystem {
    private static final float MAX_SPEED_LIMIT = 2250f;
    private static final float MIN_SPEED_LIMIT = 50f;

    private static final float GAIN_RATE = 5f;

    private static final float SPRINT_MULTIPLIER = 1.5f;

    private final PercentSystem speedMod = new PercentSystem();

    private final float speed;
    private float currentSpeed;

    public SpeedSystem(float speed){
        this.speed = speed;
    }


    public float control(float deltaTime, boolean isSprint, float healthSpeedPercent){

        float targetSpeed = isSprint ? (speed * SPRINT_MULTIPLIER) : speed;

        targetSpeed *= speedMod.getPercent();
        targetSpeed *= healthSpeedPercent;

        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, GAIN_RATE * deltaTime);
        currentSpeed = MathUtils.clamp(currentSpeed, MIN_SPEED_LIMIT, MAX_SPEED_LIMIT);

        return currentSpeed;
    }

    public PercentSystem getSpeedMod(){
        return speedMod;
    }

    public float getSpeed(){
        return speed;
    }

    public float getCurrentSpeed(){
        return currentSpeed;
    }
}

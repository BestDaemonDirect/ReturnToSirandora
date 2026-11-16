package com.bestdaemon.returntosirandora.character.systems;

import com.badlogic.gdx.math.MathUtils;

public class StaminaSystem {

    private static final float EXHAUSTED_PERCEPT = 0.35f;
    private static final float STAMINA_DELAY = 0.8f;
    private static final float RAMP_SPEED = 2.5f;


    private float staminaTimer;

    private final float staminaDrain;
    private final float staminaRegen;

    private float currentStaminaDrain;
    private float currentStaminaRegen;

    private final float staminaMax;
    private float stamina;

    private boolean isInfinity;
    private boolean isExhausted;

    private final PercentSystem staminaRegenMod = new PercentSystem();
    private final PercentSystem staminaDrainMod = new PercentSystem();


    public StaminaSystem(float staminaMax, float staminaDrain, float staminaRegen){
        this.staminaDrain = staminaDrain;
        this.staminaRegen = staminaRegen;
        this.staminaMax = staminaMax;

        stamina = staminaMax;


    }

    public void control(float deltaTime, boolean isRunning){
        if (isInfinity){
            return;
        }


        if (isRunning) {
            currentStaminaRegen = 0f;
            drainStamina(deltaTime);

        } else {
            currentStaminaDrain = 0f;
            regenStamina(deltaTime);
        }

        if (isExhausted && stamina >= staminaMax * EXHAUSTED_PERCEPT) {
            isExhausted = false;
        }
    }


    public void drainStamina(float deltaTime){
        float targetStaminaDrain = staminaDrain * staminaDrainMod.getPercent();

        currentStaminaDrain = MathUtils.lerp(currentStaminaDrain, targetStaminaDrain, RAMP_SPEED * deltaTime);

        stamina -= currentStaminaDrain * deltaTime;
        stamina = Math.max(stamina, 0f);

        staminaTimer = STAMINA_DELAY;

        if (stamina <= 0f) {
            isExhausted = true;
        }

    }

    public void regenStamina(float deltaTime){
        if (staminaTimer > 0f){
            staminaTimer -= deltaTime;
            return;
        }

        float targetStaminaRegen = staminaRegen * staminaRegenMod.getPercent();

        currentStaminaRegen = MathUtils.lerp(currentStaminaRegen, targetStaminaRegen, RAMP_SPEED * deltaTime);

        stamina += currentStaminaRegen * deltaTime;

        stamina = Math.min(stamina, staminaMax);

    }

    public PercentSystem getStaminaRegenMod(){
        return staminaRegenMod;
    }

    public PercentSystem getStaminaDrainMod(){
        return staminaDrainMod;
    }

    public float staminaDrain(){
        return staminaDrain;
    }

    public float staminaRegen(){
        return staminaRegen;
    }

    public float stamina(){
        return stamina;
    }

    public float staminaMax(){
        return staminaMax;
    }

    public float getStaminaTimer(){
        return staminaTimer;
    }

    public boolean isInfinity(){
        return isInfinity;
    }

    public void setInfinity(boolean isInfinity){
        this.isInfinity = isInfinity;
    }

    public boolean isExhausted(){
        return isExhausted;
    }

    public void setExhausted(boolean isExhausted){
        this.isExhausted = isExhausted;
    }
}

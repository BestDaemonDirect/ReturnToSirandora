package com.bestdaemon.returntosirandora.character.systems;

import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.character.CharacterSettings;

public class StaminaSystem {

    private float staminaTimer;

    private final float staminaDrain;
    private final float staminaRegen;

    private float currentStaminaDrain;
    private float currentStaminaRegen;

    private final float staminaMax;
    private float stamina;

    private boolean isInfinity;
    private boolean isExhausted;
    private boolean isRunning;

    private final PercentSystem staminaRegenMod = new PercentSystem();
    private final PercentSystem staminaDrainMod = new PercentSystem();


    public StaminaSystem(float staminaMax, float staminaDrain, float staminaRegen){
        this.staminaDrain = staminaDrain;
        this.staminaRegen = staminaRegen;
        this.staminaMax = staminaMax;

        stamina = staminaMax;


    }

    public void setRunning(boolean isRunning){
        this.isRunning = isRunning;
    }

    public void control(float deltaTime){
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

        if (isExhausted && stamina >= staminaMax * CharacterSettings.EXHAUSTED_RECOVERY_THRESHOLD) {
            staminaRegenMod.increase(CharacterSettings.EXHAUSTED_MULTIPLIER);
            isExhausted = false;
        }

    }


    public void drainStamina(float deltaTime){
        float targetStaminaDrain = staminaDrain * staminaDrainMod.getPercent();

        currentStaminaDrain = MathUtils.lerp(currentStaminaDrain, targetStaminaDrain, deltaTime * 3.0f);

        stamina -= currentStaminaDrain * deltaTime;
        stamina = Math.max(stamina, 0f);

        staminaTimer = CharacterSettings.STAMINA_DELAY;

        if (stamina <= 0f) {
            if (!isExhausted){
                staminaRegenMod.decrease(CharacterSettings.EXHAUSTED_MULTIPLIER);

                isExhausted = true;
            }
        }

    }

    public void regenStamina(float deltaTime){
        if (staminaTimer > 0f){
            staminaTimer -= deltaTime;
            return;
        }

        float targetStaminaRegen = staminaRegen * staminaRegenMod.getPercent();

        currentStaminaRegen = MathUtils.lerp(currentStaminaRegen, targetStaminaRegen, deltaTime * 3.5f);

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

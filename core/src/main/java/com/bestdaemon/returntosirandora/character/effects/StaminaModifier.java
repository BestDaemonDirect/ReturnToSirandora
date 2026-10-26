package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class StaminaModifier extends Effect{
    public float drain;
    public float regen;

    public StaminaModifier(float duration, float drain, float regen){
        super(duration, "modBetterStamina");
        this.drain = drain;
        this.regen = regen;
    }

    @Override
    public void onApply(Character player) {
        player.getStaminaSystem().getStaminaDrainMod().multiply(drain);
        player.getStaminaSystem().getStaminaRegenMod().multiply(regen);
    }

    @Override
    public void onRemove(Character player) {
        player.getStaminaSystem().getStaminaDrainMod().reset();
        player.getStaminaSystem().getStaminaRegenMod().reset();
    }
}

package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class StaminaModifier extends Effect {
    public float drain;
    public float regen;

    public StaminaModifier(float duration, float drain, float regen){
        super(duration, "modBetterStamina");
        this.drain = drain;
        this.regen = regen;
    }

    @Override
    public Effect copy() {
        return null;
    }

    @Override
    public void onApply(CharacterContract player) {
        player.getStaminaSystem().getStaminaDrainMod().multiply(drain);
        player.getStaminaSystem().getStaminaRegenMod().multiply(regen);
    }

    @Override
    public void onRemove(CharacterContract player) {
        player.getStaminaSystem().getStaminaDrainMod().reset();
        player.getStaminaSystem().getStaminaRegenMod().reset();
    }
}

package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class StunEffect extends Effect {
    public StunEffect(float duration) {
        this(duration, "Stun Effect", 0);
    }

    public StunEffect(float duration, String fullName, int priority){
        super(duration, "stun-effect", fullName, "EffectStun", priority);
    }


    @Override
    public Effect copy() {
        return new StunEffect(duration, fullName, priority);
    }

    @Override
    public void onApply(CharacterContract player) {
        player.setStun(true);
    }

    @Override
    public void onRemove(CharacterContract player) {
        player.setStun(false);

    }
}

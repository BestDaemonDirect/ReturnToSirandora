package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class GhostEffect extends Effect {
    public GhostEffect(float duration){
        super(duration, "ghost-effect", "Ghost Effect", "EffectGhost", 0);
    }

    @Override
    public Effect copy() {
        return new GhostEffect(duration);
    }

    @Override
    public void onApply(CharacterContract player) {
        player.setGhost(true);
    }

    @Override
    public void onRemove(CharacterContract player) {
        player.setGhost(false);
    }
}

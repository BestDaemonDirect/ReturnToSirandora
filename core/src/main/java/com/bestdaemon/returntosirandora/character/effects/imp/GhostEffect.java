package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class GhostEffect extends Effect {
    public GhostEffect(float duration){
        super(duration);
    }

    @Override
    public Effect copy() {
        return new GhostEffect(duration).info(group, fullName, iconKey, priority);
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

package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class GhostEffect extends Effect {
    public GhostEffect(float duration){
        super(duration, "modGhost");
    }

    @Override
    public void onApply(Character player) {
        player.setGhost(true);
    }

    @Override
    public void onRemove(Character player) {
        player.setGhost(false);
    }
}

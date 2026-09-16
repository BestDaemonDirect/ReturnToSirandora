package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class GhostEffect extends BaseEffect{
    public GhostEffect(float duration){
        super(duration, "ghost");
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

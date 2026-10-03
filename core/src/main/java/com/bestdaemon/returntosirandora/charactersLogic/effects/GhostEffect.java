package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class GhostEffect extends BaseEffect{
    public GhostEffect(float duration){
        super(duration, "modGhost");
    }

    @Override
    public void onApply(Character player) {
        player.isGhost = true;
    }

    @Override
    public void onRemove(Character player) {
        player.isGhost = false;
    }
}

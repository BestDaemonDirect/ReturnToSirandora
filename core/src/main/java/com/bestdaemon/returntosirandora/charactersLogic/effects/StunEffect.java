package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class StunEffect extends BaseEffect{
    public StunEffect(float duration) {
        super(duration, "modStun");
    }


    @Override
    public void onApply(Character player) {
        player.isStunned = true;
    }

    @Override
    public void onRemove(Character player) {
        player.isStunned = false;

    }
}

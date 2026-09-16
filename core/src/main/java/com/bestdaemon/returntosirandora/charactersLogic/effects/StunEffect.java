package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class StunEffect extends BaseEffect{
    public StunEffect(float duration) {
        super(duration, "stun");
    }


    @Override
    public void onApply(Character player) {
        player.setStun(true);
    }

    @Override
    public void onRemove(Character player) {
        player.setStun(false);

    }
}

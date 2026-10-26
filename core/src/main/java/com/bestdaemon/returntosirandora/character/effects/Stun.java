package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class Stun extends Effect {
    public Stun(float duration) {
        super(duration, "modStun");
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

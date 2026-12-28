package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class StunEffect extends Effect {
    public StunEffect(float duration) {
        super(duration);
    }


    @Override
    public Effect copy() {
        return new StunEffect(duration).info(group, fullName, iconKey, priority);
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

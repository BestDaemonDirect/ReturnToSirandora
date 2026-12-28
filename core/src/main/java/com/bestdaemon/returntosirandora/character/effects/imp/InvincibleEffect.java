package com.bestdaemon.returntosirandora.character.effects.imp;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.effects.Effect;

public class InvincibleEffect extends Effect {
    public InvincibleEffect(float duration){
        super(duration);
    }

    @Override
    public Effect copy() {
        return new InvincibleEffect(duration).info(group, fullName, iconKey, priority);
    }

    @Override
    public void onApply(CharacterContract player) {
        player.getHealthSystem().setInvincible(true);
    }

    @Override
    public void onRemove(CharacterContract player) {
        player.getHealthSystem().setInvincible(false);
    }
}

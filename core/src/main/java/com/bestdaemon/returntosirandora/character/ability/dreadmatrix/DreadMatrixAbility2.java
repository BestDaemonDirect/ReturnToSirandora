package com.bestdaemon.returntosirandora.character.ability.dreadmatrix;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.effects.Effects;
import com.bestdaemon.returntosirandora.character.effects.imp.GhostEffect;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;

public class DreadMatrixAbility2 extends Ability {
    public DreadMatrixAbility2(AbilityDescription description){
        super(description);
    }

    @Override
    public void onBegin(Character player) {
        player.addEffect(Effects.GHOST_EFFECT.copy());
    }

    @Override
    public void onUpdate(Character player, float deltaTime) {
        super.onUpdate(player, deltaTime);
    }

    @Override
    public void onRemove(Character player) {
        super.onRemove(player);
    }
}

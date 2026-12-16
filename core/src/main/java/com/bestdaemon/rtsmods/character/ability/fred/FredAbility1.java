package com.bestdaemon.rtsmods.character.ability.fred;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;

public class FredAbility1 extends Ability {
    public FredAbility1(AbilityDescription description){
        super(description);
    }

    @Override
    public void onBegin(CharacterContract player) {
        super.onBegin(player);
        player.view().setColor(1, 0, 0, 1);
    }

    @Override
    public void onUpdate(CharacterContract player, float deltaTime) {
        super.onUpdate(player, deltaTime);
    }

    @Override
    public void onRemove(CharacterContract player) {
        super.onRemove(player);
        player.view().setColor(1, 1, 1, 1);
    }
}

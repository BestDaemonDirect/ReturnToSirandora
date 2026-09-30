package com.bestdaemon.returntosirandora.abilityLogic.abilities;

import com.bestdaemon.returntosirandora.abilityLogic.AbilityManager;
import com.bestdaemon.returntosirandora.abilityLogic.BaseAbility;
import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class TestAbility implements BaseAbility {
    private final AbilityManager manager;
    private float duration;

    public TestAbility(AbilityManager manager){
        this.manager = manager;
    }

    @Override
    public void apply(Character player){
        player.speedPercept.increase(0.2f);

    }

    @Override
    public void update(Character player, float deltaTime){
        duration += deltaTime;


        if (duration >= 5){
            finished(player);

            manager.setWorking(false);
            duration = 0;
        }
    }

    @Override
    public void finished(Character player){
        player.speedPercept.decrease(0.2f);



    }

}

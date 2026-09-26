package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public interface BaseAbility {
    public void apply(Character player);
    public void update(Character player, float deltaTime);
    public void finished(Character player);
}

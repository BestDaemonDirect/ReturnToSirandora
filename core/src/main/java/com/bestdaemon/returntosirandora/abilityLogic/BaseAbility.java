package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public interface BaseAbility {
    public void onApply(Character player);
    public void onUpdate(Character player, float deltaTime);
    public void onFinished(Character player);
}

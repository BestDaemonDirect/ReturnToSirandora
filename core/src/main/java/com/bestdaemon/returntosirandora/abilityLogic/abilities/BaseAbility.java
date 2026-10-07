package com.bestdaemon.returntosirandora.abilityLogic.abilities;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public interface BaseAbility {
    void onApply(Character player);
    void onUpdate(Character player, float deltaTime);
    void onFinished(Character player);
}

package com.bestdaemon.returntosirandora.ability.abilities;

import com.bestdaemon.returntosirandora.character.Character;

public interface BaseAbility {
    void onApply(Character player);
    void onUpdate(Character player, float deltaTime);
    void onFinished(Character player);
}

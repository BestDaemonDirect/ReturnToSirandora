package com.bestdaemon.returntosirandora.character.listeners;

import com.bestdaemon.returntosirandora.character.effects.BaseEffect;

public interface CharacterListener {
    void onEffectAdded(BaseEffect effect);
    void onEffectRemoved(BaseEffect effect);

}

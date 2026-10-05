package com.bestdaemon.returntosirandora.charactersLogic.utils;

import com.bestdaemon.returntosirandora.charactersLogic.effects.BaseEffect;

public interface CharacterListener {
    void onEffectAdded(BaseEffect effect);
    void onEffectRemoved(BaseEffect effect);

}

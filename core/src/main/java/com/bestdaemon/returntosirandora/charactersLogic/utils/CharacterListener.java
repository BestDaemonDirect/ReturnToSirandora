package com.bestdaemon.returntosirandora.charactersLogic.utils;

import com.bestdaemon.returntosirandora.charactersLogic.effects.BaseEffect;

public interface CharacterListener {
    public void onEffectAdded(BaseEffect effect);
    public void onEffectRemoved(BaseEffect effect);

}

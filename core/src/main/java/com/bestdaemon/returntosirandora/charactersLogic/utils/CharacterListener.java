package com.bestdaemon.returntosirandora.charactersLogic.utils;

import com.bestdaemon.returntosirandora.charactersLogic.effects.BaseEffect;

public abstract class CharacterListener {
    abstract public void onEffectAdded(BaseEffect effect);
    abstract public void onEffectRemoved(BaseEffect effect);

}

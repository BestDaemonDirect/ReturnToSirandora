package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

public class MatchMeta {
    public WorldDescription worldDescription;
    public CharacterDescription playerDescription;
    public Array<CharacterDescription> npsDescriptions = new Array<>();

    public float gameTime;

    public MatchMeta(){}
}

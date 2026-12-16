package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

public class MatchMeta {
    public WorldDescription worldDescription;
    public CharacterDescription playerDescription;
    public Array<CharacterDescription> npsDescriptions = new Array<>();

    public int killersAmount = 1;
    public int survivalsAmount = 1;
    public int protectorsAmount = 1;

    public float gameTime;

    public MatchMeta(){}

    public static class MatchResultMeta{
        public enum Winner{
            SURVIVORS,
            KILLERS
        }

        public Winner winner;
    }
}

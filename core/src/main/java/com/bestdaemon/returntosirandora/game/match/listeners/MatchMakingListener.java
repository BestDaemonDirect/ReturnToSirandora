package com.bestdaemon.returntosirandora.game.match.listeners;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.Character;

public class MatchMakingListener {
    public void onCreated(Character player, Array<Character> characters){}

    public void onTwoPlayerStanding(Character survival, Character protector, Character killer){}
    public void onLastPlayerStanding(Character lastPlayer, Character killer){}
}

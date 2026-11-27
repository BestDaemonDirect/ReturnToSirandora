package com.bestdaemon.returntosirandora.game.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.game.match.Match;

public class MatchInput extends InputAdapter{
    private final CharacterContract player;


    public MatchInput(Match match){
        player = match.getPlayers().getPlayer();
    }   

    @Override
    public boolean keyDown(int keycode) {
        if (player.getHealthSystem().isLost())
            return false;

        // Ability 1
        if (keycode == Input.Keys.Q && !player.ability2().isWorking() && player.ability1().isButton()){
            player.ability1().apply(player);
            return true;
        }

        // Ability 2
        else if (keycode == Input.Keys.E && !player.ability1().isWorking() && player.ability2().isButton()){
            player.ability2().apply(player);
            return true;
        }

        return false;
    }

}

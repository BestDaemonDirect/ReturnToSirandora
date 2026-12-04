package com.bestdaemon.returntosirandora.game.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.match.Match;

public class MatchInput extends InputAdapter{
    private final Character player;


    public MatchInput(Match match){
        player = match.getPlayers().getPlayer();
    }   

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.NUM_1 && player.abilityManager().canApply(0)){
            player.abilityManager().apply(0);
            return true;
        }

        else if (keycode == Input.Keys.NUM_2 && player.abilityManager().canApply(1)){
            player.abilityManager().apply(1);
            return true;
        }

        else if (keycode == Input.Keys.NUM_3 && player.abilityManager().canApply(2)){
            player.abilityManager().apply(2);
            return true;
        }

        else if (keycode == Input.Keys.NUM_4 && player.abilityManager().canApply(3)){
            player.abilityManager().apply(3);
            return true;
        }

        return false;
    }

}

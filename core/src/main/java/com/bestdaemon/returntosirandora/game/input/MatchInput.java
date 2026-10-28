package com.bestdaemon.returntosirandora.game.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.character.ability.Ability.AbilityType;
import com.bestdaemon.returntosirandora.game.match.Match;

import com.bestdaemon.returntosirandora.character.Character;

public class MatchInput extends InputAdapter{
    private final Character player;


    public MatchInput(Match match){
        player = match.getPlayers().getPlayer();
    }   

    @Override
    public boolean keyDown(int keycode) {
        // If Keys.Pressed and otherAbility.dontWorking and thatAbility.isButton

        // Ability 1
        if (keycode == Input.Keys.Q && !player.ability2().isWorking() && player.ability1().getType() == AbilityType.BUTTON){
            player.ability1().apply(player);
            return true;
        }

        // Ability 2
        else if (keycode == Input.Keys.E && !player.ability1().isWorking() && player.ability2().getType() == AbilityType.BUTTON){
            player.ability2().apply(player);
            return true;
        }

        return false;
    }

}

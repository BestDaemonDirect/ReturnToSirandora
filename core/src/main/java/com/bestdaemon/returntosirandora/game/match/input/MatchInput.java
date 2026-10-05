package com.bestdaemon.returntosirandora.game.match.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.abilityLogic.AbilityManager.AbilityType;
import com.bestdaemon.returntosirandora.game.GameCamera;
import com.bestdaemon.returntosirandora.game.match.Match;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class MatchInput extends InputAdapter{
    private final GameCamera camera;
    private final Character player;

    public MatchInput(Match match){
        this.camera = match.gameCamera;
        this.player = match.players.getPlayer();
    }   

    @Override
    public boolean keyDown(int keycode) {
        // Ability 1
        if (keycode == Input.Keys.Q && !player.ability2.isWorking() && player.ability1.getType() == AbilityType.BUTTON){
            player.ability1.apply(player);

            return true;
        }

        // Ability 2
        else if (keycode == Input.Keys.E && !player.ability1.isWorking() && player.ability2.getType() == AbilityType.BUTTON){
            player.ability2.apply(player);
            return true;
        }

        return false;
    }


    @Override 
    public boolean scrolled(float amountX, float amountY){
        camera.changeZoom(amountY * 0.1f);
        return true;
    }
}

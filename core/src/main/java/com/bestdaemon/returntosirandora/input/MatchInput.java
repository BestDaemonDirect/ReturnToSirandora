package com.bestdaemon.returntosirandora.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.abilityLogic.BaseAbility.AbilityType;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.match.Match;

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
        if (keycode == Input.Keys.Q && !player.ability2.isBlocked() && player.ability1.getType() == AbilityType.BUTTON){
            player.ability1.apply();

            return true;
        }

        // Ability 2
        else if (keycode == Input.Keys.E && !player.ability1.isBlocked() && player.ability2.getType() == AbilityType.BUTTON){
            player.ability2.apply();
            return true;
        }

        return false;
    }


    @Override 
    public boolean scrolled(float amountX, float amountY){
        camera.changeZoom(amountY * 0.1f);
        return true;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button){
        return false;
    }

    @Override
    public boolean touchUp(int screenX, int screenY, int pointer, int button){
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer){
        return false;
    }
}

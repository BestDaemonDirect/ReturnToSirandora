package com.bestdaemon.returntosirandora.input;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.bestdaemon.returntosirandora.camera.GameCamera;
import com.bestdaemon.returntosirandora.match.Match;

public class MatchInput extends InputAdapter{
    private final GameCamera camera;

    public MatchInput(Match match){
        this.camera = match.gameCamera;
    }   

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.Q){
            return true;
        }

        else if (keycode == Input.Keys.E){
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

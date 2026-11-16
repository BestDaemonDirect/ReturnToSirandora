package com.bestdaemon.returntosirandora.game.gamemode;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.interfaces.Listenable;

public class GameMode implements Listenable<GameMode.GameModeListener> {

    public enum GameModeState {
        BEGIN,
        UPDATE,
        ENDED
    }

    public static class GameModeListener {
        public void onBegin(GameMode gameMode){}
        public void onUpdate(GameMode gameMode, float deltaTime){}
        public void onEnded(GameMode gameMode){}
        public void onAddTime(GameMode gameMode, float amount){}
        public void onSubTime(GameMode gameMode, float amount){}
    }


    protected float gmTimer;
    protected float gmMaxTime;
    protected GameModeState gmState;

    protected Array<GameModeListener> listeners = new Array<>();


    public GameMode(float gmMaxTime){
        this.gmMaxTime = gmMaxTime;
        this.gmTimer = gmMaxTime;

        gmState = GameModeState.BEGIN;
    }

    @Override
    public void addListener(GameModeListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(GameModeListener listener) {
        listeners.removeValue(listener, true);
    }

    public void update(float deltaTime){
        if (gmState == GameModeState.BEGIN) {
            gmState = GameModeState.UPDATE;

            for (GameModeListener listener : listeners){
                listener.onBegin(this);
            }

        } else if (gmState == GameModeState.UPDATE){
            gmTimer -= deltaTime;

            for (GameModeListener listener : listeners){
                listener.onUpdate(this, deltaTime);
            }

            if (gmTimer <= 0){
                finish();
            }
        }

        gmTimer = Math.clamp(gmTimer, 0, gmMaxTime);

    }

    public void finish(){
        gmState = GameModeState.ENDED;

        for (GameModeListener listener : listeners){
            listener.onEnded(this);
        }
    }

    public void addTime(float amount){
        gmTimer += Math.abs(amount);

        for (GameModeListener listener : listeners){
            listener.onAddTime(this, amount);
        }
    }

    public void subTime(float amount){
        gmTimer -= Math.abs(amount);

        for (GameModeListener listener : listeners){
            listener.onSubTime(this, amount);
        }
    }



    public String getFormattedTime() {
        int seconds = Math.max(0, (int) Math.ceil(gmTimer));

        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public float getTime(){return gmTimer;}

    public float getMaxTime(){return gmMaxTime;}
}

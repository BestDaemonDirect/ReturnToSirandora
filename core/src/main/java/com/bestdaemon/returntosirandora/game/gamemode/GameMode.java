package com.bestdaemon.returntosirandora.game.gamemode;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.interfaces.Listenable;

public class GameMode implements Listenable<GameMode.GameModeListener> {

    public enum GameModeState {
        BEGIN,
        UPDATE,
        ENDED
    }

    public enum GameModeWinner{
        SURVIVORS,
        KILLERS,
        NO_WINNERS
    }

    public interface GameModeListener {
        void onBegin(GameMode gameMode);
        void onUpdate(GameMode gameMode, float deltaTime);
        void onEnded(GameMode gameMode, GameModeWinner winner);
        void onAddTime(GameMode gameMode, float amount);
        void onSubTime(GameMode gameMode, float amount);
        void onSetTime(GameMode gameMode, float amount);

        class Adapter implements GameModeListener{
            @Override public void onBegin(GameMode gameMode) {}
            @Override public void onUpdate(GameMode gameMode, float deltaTime){}
            @Override public void onEnded(GameMode gameMode, GameModeWinner winner) {}
            @Override public void onAddTime(GameMode gameMode, float amount) {}
            @Override public void onSubTime(GameMode gameMode, float amount) {}
            @Override public void onSetTime(GameMode gameMode, float amount){}
        }
    }

    protected float gmTimer;
    protected float gmMaxTime;
    protected float pending;
    protected float timeChangeSpeed = 10f;

    protected boolean isWorking = true;


    protected GameModeState gmState = GameModeState.BEGIN;
    protected Array<GameModeListener> listeners = new Array<>();


    public GameMode(float gmMaxTime){
        this.gmMaxTime = gmMaxTime;
        this.gmTimer = gmMaxTime;
    }

    public void update(float deltaTime){
        if (gmState == GameModeState.ENDED) return;

        if (gmState == GameModeState.BEGIN) {
            gmState = GameModeState.UPDATE;

            for (GameModeListener listener : listeners){
                listener.onBegin(this);
            }

            return;
        }

        // Calc
        if (isWorking && MathUtils.isZero(pending)) {
            gmTimer -= deltaTime;
        }

        if (pending != 0) {
            float step = Math.min(Math.abs(pending), timeChangeSpeed * deltaTime) * Math.signum(pending);
            gmTimer += step;
            pending -= step;
        }

        gmTimer = MathUtils.clamp(gmTimer, 0, gmMaxTime);

        for (GameModeListener listener : listeners) {
            listener.onUpdate(this, deltaTime);
        }

        if (gmTimer <= 0 && pending <= 0) {
            finish(GameModeWinner.SURVIVORS);
        }

    }

    public void finish(GameModeWinner winner){
        if (gmState == GameModeState.ENDED){
            return;
        }

        gmState = GameModeState.ENDED;

        for (GameModeListener listener : listeners){
            listener.onEnded(this, winner);
        }
    }

    public boolean isBegin(){return gmState == GameModeState.BEGIN;}
    public boolean isUpdate(){return gmState == GameModeState.UPDATE;}
    public boolean isEnded(){return gmState == GameModeState.ENDED;}

    public void setWork(boolean isWorking){
        this.isWorking = isWorking;
    }

    public void setChangeSpeed(float speed) {
        this.timeChangeSpeed = Math.abs(speed);
    }


    public void setTime(float amount){
        pending = MathUtils.clamp(amount, 0, gmMaxTime) - gmTimer;

        for (GameModeListener listener : listeners){
            listener.onSetTime(this, amount);
        }
    }


    public void addTime(float amount){
        pending += Math.abs(amount);

        for (GameModeListener listener : listeners){
            listener.onAddTime(this, amount);
        }
    }

    public void subTime(float amount){
        pending -= Math.abs(amount);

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
    public boolean isWorking(){return isWorking;}



    @Override
    public void addListener(GameModeListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(GameModeListener listener) {
        listeners.removeValue(listener, true);
    }
}

package com.bestdaemon.returntosirandora.match.gamemode;

public class GameMode {
    public static enum GameModeState{
        STARTING,
        UPDATE,
        END
    }

    protected GameModeState gmState = GameModeState.STARTING;
    protected float gmTimer;
    protected float gmMaxTime;


    public GameMode(float gmMaxTime){
        this.gmMaxTime = gmMaxTime;
        this.gmTimer = gmMaxTime;
    }

    public void update(float deltaTime){
        gmTimer -= deltaTime;

    }


    public GameModeState getState(){return gmState;}
    public float getTimer(){return gmTimer;}
    public float getMaxTime(){return gmMaxTime;}
}

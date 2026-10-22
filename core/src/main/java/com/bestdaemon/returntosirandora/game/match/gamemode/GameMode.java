package com.bestdaemon.returntosirandora.game.match.gamemode;

public class GameMode {

    protected float gmTimer;
    protected float gmMaxTime;

    public GameMode(float gmMaxTime){
        this.gmMaxTime = gmMaxTime;
        this.gmTimer = gmMaxTime;
    }

    public void update(float deltaTime){

        gmTimer -= deltaTime;
        gmTimer = Math.max(gmTimer, 0);

    }


    public void addTime(float amount){
        gmTimer += amount;
    }

    public void subtractTime(float amount){
        gmTimer -= amount;
    }


    public String getFormattedTime() {
        int seconds = Math.max(0, (int) Math.ceil(gmTimer));

        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    public float getTime(){return gmTimer;}

    public float getMaxTime(){return gmMaxTime;}
}

package com.bestdaemon.returntosirandora.game;



public abstract class RTSDescription{
    protected boolean isNull = false;

    public RTSDescription(){
        isNull = true;
    }

    public RTSDescription(boolean isNull){
        this.isNull = isNull;
    }

    public boolean isNull(){
        return isNull;
    }
}
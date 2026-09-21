package com.bestdaemon.returntosirandora.game.interfaces;



public abstract class Description{
    protected boolean isNull = false;


    public Description(boolean isNull){
        this.isNull = isNull;
    }

    public boolean isNull(){
        return isNull;
    }
}
package com.bestdaemon.returntosirandora.descriptions;



public abstract class Description {
    protected boolean isNull = false;

    public Description(){
        isNull = true;
    }

    public Description(boolean isNull){
        this.isNull = isNull;
    }

    public boolean isNull(){
        return isNull;
    }
}
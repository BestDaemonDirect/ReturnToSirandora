package com.bestdaemon.returntosirandora.descriptions.characters;

import com.bestdaemon.returntosirandora.descriptions.Description;

public class AbilityDescription extends Description {

    private final String ablId;
    private final String classPath;

    private final float coolDown;
    private final float timeOut;


    public AbilityDescription(String ablId, String classPath, float coolDown, float timeOut){
        super(false);

        this.ablId = ablId;
        this.classPath = classPath;
        this.coolDown = coolDown;
        this.timeOut = timeOut;
    }

    public String getId(){
        return ablId;
    }

    public String classPath(){
        return classPath;
    }

    public float coolDown() {
        return coolDown;
    }

    public float timeOut(){
        return timeOut;
    }

    @Override
    public String toString() {
        return String.format("<%s:%s>", getClass().getSimpleName(), ablId);
    }
}

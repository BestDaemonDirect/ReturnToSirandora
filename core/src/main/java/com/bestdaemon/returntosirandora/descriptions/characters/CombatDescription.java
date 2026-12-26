package com.bestdaemon.returntosirandora.descriptions.characters;

import com.bestdaemon.returntosirandora.descriptions.Description;

public class CombatDescription extends Description {
    private String comId;
    private String classPath;

    private final float coolDown;

    public CombatDescription(){
        super(true);

        coolDown = 1f;
    }

    public CombatDescription(String ablId, String classPath, float coolDown){
        super(false);

        this.comId = ablId;
        this.classPath = classPath;
        this.coolDown = coolDown;
    }

    public String getId(){
        return comId;
    }

    public String classPath(){
        return classPath;
    }

    public float coolDown() {
        return coolDown;
    }

    @Override
    public String toString() {
        return String.format("<%s:%s>", getClass().getSimpleName(), comId);
    }
}

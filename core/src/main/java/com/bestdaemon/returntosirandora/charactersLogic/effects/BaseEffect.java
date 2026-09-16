package com.bestdaemon.returntosirandora.charactersLogic.effects;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class BaseEffect {
    protected float timer;
    protected String name;

    public BaseEffect(float duration, String name){
        this.timer = duration;
        this.name = name;
    }

    public boolean isFinished() {
        return timer <= 0;
    }

    public String getName(){
        return name;
    }

    public float getTimer(){
        return timer;
    }


    public void update(Character player, float deltaTime){
        timer -= deltaTime;
        onUpdate(player, deltaTime);

    }

    protected void onUpdate(Character player, float deltaTime){

    }

    public void onApply(Character player){

    }

    public void onRemove(Character player){

    }
}

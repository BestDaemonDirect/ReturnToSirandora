package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.Character;

public class Effect {
    protected float timer;
    protected String name;

    public Effect(float duration){
        this.timer = duration;
        this.name = "modUndefined";
    }

    public Effect(float duration, String name){
        this.timer = duration;
        this.name = name;
    }

    public boolean isFinished() {
        return timer <= 0;
    }

    public float getTimer(){
        return timer;
    }

    public String getIconKey(){
        return name;
    }


    public void update(Character player, float deltaTime){
        timer -= deltaTime;
        onUpdate(player, deltaTime);

    }


    public void onUpdate(Character player, float deltaTime){}

    public void onApply(Character player){}

    public void onRemove(Character player){}
}

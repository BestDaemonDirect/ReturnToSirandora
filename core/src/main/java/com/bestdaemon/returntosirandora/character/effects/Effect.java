package com.bestdaemon.returntosirandora.character.effects;

import com.bestdaemon.returntosirandora.character.CharacterContract;

public class Effect {
    protected float timer;
    protected float duration;
    protected int priority;

    protected String iconKey;
    protected String fullName;
    protected String group;

    public Effect(float duration){
        this(duration, "base-effect", "Base Effect", null, 0);
    }

    public Effect(float duration, String group){
        this(duration, group, "Unnamed", null, 0);
    }

    public Effect(float duration, String group, String fullName, String iconKey, int priority){
        this.duration = duration;
        this.timer = duration;
        this.group = group;

        this.fullName = fullName;
        this.iconKey = iconKey;
        this.priority = priority;
    }

    public boolean isFinished() {
        return timer <= 0;
    }

    public float timer(){
        return timer;
    }
    public int priority(){return priority;}

    public String group(){return group;}
    public String fullName(){return fullName;}
    public String iconKey(){
        return iconKey;
    }


    public void update(CharacterContract player, float deltaTime){
        timer -= deltaTime;
        onUpdate(player, deltaTime);

    }


    public Effect copy(){return null;}

    public void onUpdate(CharacterContract player, float deltaTime){}
    public void onApply(CharacterContract player){}
    public void onRemove(CharacterContract player){}
}

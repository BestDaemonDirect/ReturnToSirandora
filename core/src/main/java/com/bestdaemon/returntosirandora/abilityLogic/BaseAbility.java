package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.characters.defenition.CharacterAbilityDescription;



public class BaseAbility {
    public static enum AbilityType{
        BUTTON,
        COMBAT
    }


    // Meta
    public final CharacterAbilityDescription description;

    protected boolean isBlocked;

    protected float coolDown;
    protected float timerAbility;

    protected AbilityType ablType;

    public BaseAbility(CharacterAbilityDescription description){
        this.description = description;
  
        this.coolDown = description.getCoolDown();

        this.ablType = AbilityType.BUTTON;

    }


    public void apply(){
        if (isBlocked) return;

        timerAbility = coolDown;
        isBlocked = true;
    } 


    public void update(float deltaTime){
        if (!isBlocked) return;

        timerAbility -= deltaTime;

        if (timerAbility <= 0){
            timerAbility = 0;
            isBlocked = false;

            finished();
        }

    }

    public void finished(){

    }





    // Attribute
    public AbilityType getType(){
        return ablType;
    }

    public float getTimer(){
        return timerAbility;
    }

    public boolean isBlocked(){
        return isBlocked;
    }

    public float getCoolDown(){
        return coolDown;
    }
}

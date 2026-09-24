package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.characters.defenition.CharacterAbilityDescription;



public class BaseAbility {
    public static enum AbilityType{
        BUTTON,
        COMBAT
    }


    private final CharacterAbilityDescription ability;

    protected boolean isBlocked;

    protected float coolDown;
    protected float timerAbility;

    protected AbilityType ablType;

    public BaseAbility(CharacterAbilityDescription ability){
        this.ability = ability;
  
        this.coolDown = ability.getCoolDown();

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


    // Meta
    public CharacterAbilityDescription getDescription(){return ability;}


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

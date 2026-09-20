package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.characters.defenition.CharacterAbilityDescription;


public class BaseAbility {
    private final CharacterAbilityDescription ability;

    protected boolean isBlocked;

    protected float coolDown;

    public BaseAbility(CharacterAbilityDescription ability){
        this.ability = ability;
  
        this.coolDown = ability.getCoolDown();

    }


    public void apply(){

    } 


    public void update(){

    }

    public void end(){

    }


    public CharacterAbilityDescription getDescription(){return ability;}
}

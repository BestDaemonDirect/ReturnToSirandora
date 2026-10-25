package com.bestdaemon.returntosirandora.character.ability;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterAbilityDescription;
import com.bestdaemon.returntosirandora.character.Character;



public class Ability {
    public enum AbilityType{
        BUTTON,
        COMBAT
    }


    // Meta
    public final CharacterAbilityDescription description;

    protected boolean isWorking;

    protected float coolDown;
    protected float ablTimer;

    protected AbilityType ablType;


    public Ability(CharacterAbilityDescription description){
        this.description = description;
  
        this.coolDown = description.getCoolDown();

        this.ablType = AbilityType.BUTTON;


    }


    public void apply(Character player){
        if (player.isPlayerLost()) return;

        if (isWorking || ablTimer > 0) return;

        ablTimer = coolDown;

        isWorking = true;

        activate(player);
    }

    public void activate(Character player){

    }

    public void control(Character player, float deltaTime){

    }

    public void remove(Character player){

    }


    public void update(Character player, float deltaTime){
        // Working
        if (isWorking){
            control(player, deltaTime);

        // Else counting coolDown
        } else {
            ablTimer -= deltaTime;


            if (ablTimer <= 0){
                ablTimer = 0;

            }
        }
    }



    // Attribute
    public AbilityType getType(){
        return ablType;
    }



    public float getTimer(){
        return ablTimer;
    }

    public boolean isWorking(){
        return isWorking;
    }

    public float getCoolDown(){
        return coolDown;
    }

    public void setWorking(boolean isWorking){
        this.isWorking = isWorking;
    }
}

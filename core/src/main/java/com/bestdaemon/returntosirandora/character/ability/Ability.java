package com.bestdaemon.returntosirandora.character.ability;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterAbilityDescription;
import com.bestdaemon.returntosirandora.character.Character;



public class Ability {
    public enum AbilityType{
        BUTTON,
        COMBAT
    }

    public enum AbilityState{
        NONE,
        COOLDOWN,
        BEGIN,
        UPDATE,
        END
    }


    // Meta
    public final CharacterAbilityDescription description;

    protected float coolDown;
    protected float ablTimer;

    protected AbilityType ablType = AbilityType.BUTTON;
    protected AbilityState ablState = AbilityState.NONE;


    public Ability(CharacterAbilityDescription description){
        this.description = description;
  
        coolDown = description.getCoolDown();

    }


    public void apply(Character player){
        // When player is dead he can not use ability
        if (player.isPlayerLost())
            return;

        // Protect twice
        if (ablState != AbilityState.NONE)
            return;


        ablState = AbilityState.BEGIN;
        ablTimer = coolDown;

        onBegin(player);
    }


    // public methods
    public void onBegin(Character player){

    }

    public void onUpdate(Character player, float deltaTime){
    }

    public void onRemove(Character player){
    }


    public void update(Character player, float deltaTime){
        if (ablState == AbilityState.BEGIN){
            ablState = AbilityState.UPDATE;

        } else if (ablState == AbilityState.UPDATE){
            onUpdate(player, deltaTime);

            if (ablType == AbilityType.COMBAT){
                ablState = AbilityState.END;
            }

        } else if (ablState == AbilityState.END){
            onRemove(player);
            ablState = AbilityState.COOLDOWN;

        } else if (ablState == AbilityState.COOLDOWN){
            ablTimer -= deltaTime;
            if (ablTimer <= 0){
                ablTimer = 0;
                ablState = AbilityState.NONE;
            }
        }
    }


    public void end(){
        if (ablState == AbilityState.UPDATE){
            ablState = AbilityState.END;
        }
    }




    public AbilityType getType(){
        return ablType;
    }


    public boolean isWorking(){
        return ablState == AbilityState.UPDATE;
    }


    public float getTimer(){
        return ablTimer;
    }

    public float getCoolDown(){
        return coolDown;
    }

}

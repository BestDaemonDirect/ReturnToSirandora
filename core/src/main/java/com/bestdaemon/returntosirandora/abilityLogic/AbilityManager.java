package com.bestdaemon.returntosirandora.abilityLogic;

import com.bestdaemon.returntosirandora.abilityLogic.abilities.BaseAbility;
import com.bestdaemon.returntosirandora.abilityLogic.abilities.TestAbility;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterAbilityDescription;
import com.bestdaemon.returntosirandora.charactersLogic.Character;



public class AbilityManager {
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

    // For test
    protected BaseAbility test;

    public AbilityManager(CharacterAbilityDescription description){
        this.description = description;
  
        this.coolDown = description.getCoolDown();

        this.ablType = AbilityType.BUTTON;


        this.test = new TestAbility(this);

    }


    public void apply(Character player){
        if (player.isPlayerLost()) return;

        if (isWorking || ablTimer > 0) return;

        ablTimer = coolDown;

        isWorking = true;

        test.onApply(player);
    } 


    public void update(Character player, float deltaTime){
        // Working
        if (isWorking){
            test.onUpdate(player, deltaTime);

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

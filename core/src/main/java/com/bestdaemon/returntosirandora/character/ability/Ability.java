package com.bestdaemon.returntosirandora.character.ability;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.listeners.AbilityListener;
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
    protected CharacterAbilityDescription description;

    protected float coolDown;
    protected float ablTimer;

    protected AbilityType ablType = AbilityType.BUTTON;
    protected AbilityState ablState = AbilityState.NONE;

    protected Array<AbilityListener> listeners = new Array<>();


    public Ability(CharacterAbilityDescription description){
        this.description = description;
  
        coolDown = description.coolDown();

    }

    public void addListener(AbilityListener listener){
        listeners.add(listener);
    }

    public void removeListener(AbilityListener listener){
        listeners.removeValue(listener, true);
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

        for (AbilityListener listener : listeners){
            listener.onBegin(player);
        }

        onBegin(player);
    }


    // public methods
    public void onBegin(Character player){
    }

    public void onUpdate(Character player, float deltaTime){
    }

    public void onRemove(Character player){
    }


    float time = 0; // must delete

    public void update(Character player, float deltaTime){
        if (ablState == AbilityState.BEGIN){
            ablState = AbilityState.UPDATE;

        } else if (ablState == AbilityState.UPDATE){
            for (AbilityListener listener : listeners){
                listener.onUpdate(player, deltaTime);
            }

            // Delete this soon!
            time += deltaTime;

            if (time >= coolDown){
                time = 0;
                end();
            }

            onUpdate(player, deltaTime);



        } else if (ablState == AbilityState.END){
            for (AbilityListener listener : listeners){
                listener.onEnd(player);
            }

            onRemove(player);
            ablState = AbilityState.COOLDOWN;

        } else if (ablState == AbilityState.COOLDOWN){
            for (AbilityListener listener : listeners){
                listener.onCoolDown(player, ablTimer);
            }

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

    public boolean isCoolDown(){
        return ablState == AbilityState.COOLDOWN;
    }

    public CharacterAbilityDescription description(){
        return description;
    }

    public float getTimer(){
        return ablTimer;
    }

    public float getCoolDown(){
        return coolDown;
    }

}

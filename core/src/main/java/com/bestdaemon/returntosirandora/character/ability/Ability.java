package com.bestdaemon.returntosirandora.character.ability;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;
import com.bestdaemon.returntosirandora.interfaces.Listenable;


public class Ability implements Listenable<Ability.AbilityListener> {
    public enum InputType{
        BUTTON,
        COMBAT
    }

    public enum AbilityState{
        READY,
        COOLDOWN,
        ACTIVE,
        END
    }

    public static class AbilityListener {
        public void onBegin(CharacterContract player){}
        public void onUpdate(CharacterContract player, float deltaTime){}
        public void onEnd(CharacterContract player){}
        public void onCoolDown(CharacterContract player, float timer){}
    }


    protected AbilityDescription description;

    protected float coolDown;
    protected float timeOut;

    protected float ablTimeOutTimer;
    protected float ablCoolDownTimer;

    protected InputType ablType = InputType.BUTTON;
    protected AbilityState ablState = AbilityState.READY;

    protected Array<AbilityListener> listeners = new Array<>();

    public static Ability createAbility(AbilityDescription description, String className){
        try{
            Class<?> clazz = Class.forName(className);

            return (Ability) clazz.getDeclaredConstructor(AbilityDescription.class).newInstance(description);
        } catch(Exception exc){
            throw new RuntimeException("Failed to load Ability: " + className, exc);
        }
    }


    public Ability(AbilityDescription description){
        this.description = description;
  
        coolDown = description.coolDown();
        timeOut = description.timeOut();

    }

    @Override
    public void addListener(AbilityListener listener){
        listeners.add(listener);
    }

    @Override
    public void removeListener(AbilityListener listener){
        listeners.removeValue(listener, true);
    }


    public void apply(CharacterContract player){
        if (ablState != AbilityState.READY || player.isStunned())
            return;


        ablState = AbilityState.ACTIVE;

        ablCoolDownTimer = coolDown;
        ablTimeOutTimer = timeOut;

        for (AbilityListener listener : listeners){
            listener.onBegin(player);
        }

        onBegin(player);
    }


    // public methods
    public void onBegin(CharacterContract player){
    }

    public void onUpdate(CharacterContract player, float deltaTime){
    }

    public void onRemove(CharacterContract player){
    }


    public void update(CharacterContract player, float deltaTime){
        if (ablState == AbilityState.ACTIVE){
            for (AbilityListener listener : listeners){
                listener.onUpdate(player, deltaTime);
            }

            ablTimeOutTimer -= deltaTime;

            if (ablTimeOutTimer <= 0){
                ablTimeOutTimer = 0;
                ablState = AbilityState.END;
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
                listener.onCoolDown(player, ablCoolDownTimer);
            }

            ablCoolDownTimer -= deltaTime;

            if (ablCoolDownTimer <= 0){
                ablCoolDownTimer = 0;
                ablState = AbilityState.READY;
            }
        }
    }




    public InputType inputType(){
        return ablType;
    }

    public boolean isButton(){
        return ablType == InputType.BUTTON;
    }

    public boolean isCombat(){
        return ablType == InputType.COMBAT;
    }


    public boolean isWorking(){
        return ablState == AbilityState.ACTIVE;
    }
    public boolean isCoolDown(){
        return ablState == AbilityState.COOLDOWN;
    }

    public AbilityDescription description(){
        return description;
    }

    public float coolDownTimer(){return ablCoolDownTimer;}
    public float timeOutTimer(){return ablTimeOutTimer;}

    public float coolDown(){
        return coolDown;
    }
    public float timeOut(){return timeOut;}

}

package com.bestdaemon.returntosirandora.character.ability;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.descriptions.characters.AbilityDescription;
import com.bestdaemon.returntosirandora.interfaces.Listenable;


public abstract class Ability implements Listenable<Ability.AbilityListener> {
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

    public interface AbilityListener {
        void onBegin(CharacterContract player);
        void onUpdate(CharacterContract player, float timeOutTimer);
        void onEnd(CharacterContract player);
        void onCoolDown(CharacterContract player, float coolDownTimer);

        class Adapter implements AbilityListener{
            @Override public void onBegin(CharacterContract player){}
            @Override public void onUpdate(CharacterContract player, float timeOutTimer){}
            @Override public void onEnd(CharacterContract player){}
            @Override public void onCoolDown(CharacterContract player, float coolDownTimer) {}
        }
    }


    protected AbilityDescription description;

    protected float coolDown;
    protected float timeOut;

    protected float ablTimeOutTimer;
    protected float ablCoolDownTimer;

    protected InputType ablType = InputType.BUTTON;
    protected AbilityState ablState = AbilityState.READY;

    protected Array<AbilityListener> listeners = new Array<>();


    public Ability(AbilityDescription description){
        this.description = description;
  
        coolDown = description.coolDown();
        timeOut = description.timeOut();

    }



    public void apply(CharacterContract player){
        if (ablState != AbilityState.READY){
            return;
        }


        ablState = AbilityState.ACTIVE;

        ablCoolDownTimer = coolDown;
        ablTimeOutTimer = timeOut;

        for (AbilityListener listener : listeners){
            listener.onBegin(player);
        }

        onBegin(player);
    }


    // public methods
    abstract public void onBegin(CharacterContract player);
    abstract public void onUpdate(CharacterContract player, float deltaTime);
    abstract public void onRemove(CharacterContract player);


    public void update(CharacterContract player, float deltaTime){
        if (ablState == AbilityState.ACTIVE){
            for (AbilityListener listener : listeners){
                listener.onUpdate(player, ablTimeOutTimer);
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

    public boolean isReady(){
        return ablState == AbilityState.READY;
    }

    public boolean isEnded(){
        return ablState == AbilityState.END;
    }

    public AbilityDescription description(){
        return description;
    }

    public float coolDownTimer(){return ablCoolDownTimer;}
    public float timeOutTimer(){return ablTimeOutTimer;}


    @Override
    public void addListener(AbilityListener listener){
        listeners.add(listener);
    }

    @Override
    public void removeListener(AbilityListener listener){
        listeners.removeValue(listener, true);
    }

}

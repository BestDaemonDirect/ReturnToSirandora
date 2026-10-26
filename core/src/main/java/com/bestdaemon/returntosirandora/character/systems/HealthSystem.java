package com.bestdaemon.returntosirandora.character.systems;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.listeners.HealthListener;

public class HealthSystem {
    public enum State{
        NORMAL,
        LOW_HEALTH,
        DEAD,
        GHOST
    }

    public static final float LOW_HP_SPEED = 0.55f;

    private float health;

    private final float healthMax;

    private State currentState = State.NORMAL;

    // Listeners
    private final Array<HealthListener> listeners = new Array<>();

    public HealthSystem(float healthMax){

        this.healthMax = healthMax;
        this.health = healthMax;
    }

    // Listeners
    public void addListener(HealthListener listener){
        listeners.add(listener);
    }

    public void removeListener(HealthListener listener){
        listeners.removeValue(listener, true);
    }



    // Main logic
    public void control(float deltaTime){
        if (isLost()) return;

        //
        if (health <= 0){

            currentState = State.DEAD;

            for (HealthListener listener : listeners){
                listener.onPlayerDead();
            }


        } else if (health <= healthMax * 0.35f){
            currentState = State.LOW_HEALTH;

        } else {
            currentState = State.NORMAL;
        }
    }


    public void setHealth(float amount){
        health = MathUtils.clamp(amount, 0, healthMax);
    }

    public void returnToLive(float health){
        currentState = State.NORMAL;

        this.health = health;

        for (HealthListener listener : listeners){
            listener.onReturn();
        }
    }


    public void damage(float amount){
        if (isLost()) return;

        health = Math.max(health - amount, 0f);

        for (HealthListener listener : listeners){
            listener.onDamageHit(amount);
        }
    }

    public void heal(float amount){
        if (isLost()) return;

        health = Math.min(health + amount, healthMax);

        for (HealthListener listener : listeners){
            listener.onHealing(amount);
        }
    }


    public float getSpeedPercept(){
        float speed = 1f;

        if (currentState == State.LOW_HEALTH){
            speed *= LOW_HP_SPEED;
        }

        return speed;
    }


    public float getHealth(){
        return health;
    }

    public float getHealthMax(){
        return healthMax;
    }


    public boolean isInjured(){
        return currentState == State.LOW_HEALTH;
    }

    public boolean isLost(){
        return currentState == State.DEAD || currentState == State.GHOST;
    }

    public boolean isDead(){
        return currentState == State.DEAD;
    }

    public boolean isGhost(){
        return currentState == State.GHOST;
    }

    public State getState(){
        return currentState;
    }

}

package com.bestdaemon.returntosirandora.character.systems;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.interfaces.Listenable;

public class HealthSystem implements Listenable<HealthSystem.HealthListener> {
    public enum State{
        NORMAL,
        LOW_HEALTH,
        DEAD,
        GHOST
    }

    public static class HealthListener {
        public void onPlayerDead(){}

        public void onDamageHit(float damage){}
        public void onHealing(float heal){}
        public void onReturn(){}
    }

    // attr
    public static final float LOW_HP_SPEED = 0.55f;

    private float health;
    private final float healthMax;
    private boolean isInvincible;

    private State currentState = State.NORMAL;

    // Listeners
    private final Array<HealthListener> listeners = new Array<>();

    public HealthSystem(float healthMax){

        this.healthMax = healthMax;
        this.health = healthMax;
    }

    // Listeners
    @Override
    public void addListener(HealthListener listener){
        listeners.add(listener);
    }

    @Override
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
        if (isLost() || isInvincible) return;

        health = Math.max(health - amount, 0f);

        for (HealthListener listener : listeners){
            listener.onDamageHit(amount);
        }
    }

    public void heal(float amount){
        if (isLost() || isInvincible) return;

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


    public float health(){
        return health;
    }
    public float healthMax(){
        return healthMax;
    }

    public void setInvincible(boolean isInvincible){
        this.isInvincible = isInvincible;
    }

    public boolean isInvincible(){
        return isInvincible;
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

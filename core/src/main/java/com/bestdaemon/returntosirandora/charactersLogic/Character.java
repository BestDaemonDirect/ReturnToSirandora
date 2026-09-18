package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.charactersLogic.effects.BaseEffect;
import com.bestdaemon.returntosirandora.charactersLogic.utils.PerceptStats;
import com.bestdaemon.returntosirandora.tiles.TileBlock;

public class Character extends BaseCharacter {
    // statics
    public static final float EXHAUSTED_PERCEPT = 0.45f;
    public static final float STAMINA_DELAY = 0.3f;
    public static final float SPEED_LIMIT = 2000f;
    public static final float SPEED_LERP = 5f;
    public static final float SPEED_UP = 1.4f;

    // Speed and stamina
    public final PerceptStats speedPercept = new PerceptStats();
    public final PerceptStats staminaRegenPercept = new PerceptStats();
    public final PerceptStats staminaDrainPercept = new PerceptStats();

    // Effects
    protected final Array<BaseEffect> effects = new Array<>();

    // Blocks
    protected final Array<TileBlock> tiles = new Array<>();

    // Modificators 
    protected boolean isInfiniteStamina;
    protected boolean isStunned;
    protected boolean isGhost;

  
    // IS
    public void setInfiniteStamina(boolean infinite){isInfiniteStamina = infinite;}

    // Stun
    public void setStun(boolean stun){isStunned = stun;}

    // Ghost
    public void setGhost(boolean ghost){isGhost = ghost;}
    public boolean isGhost(){return isGhost;}

    // Main
    public Character(CharacterDescription character) {
        super(character);
      
    }



    // Effect
    public void addEffect(BaseEffect effect) {
        effects.add(effect);
        effect.onApply(this);
    }

    // Tiles
    public void setBlocks(Array<TileBlock> tiles){
        this.tiles.clear();
        this.tiles.addAll(tiles);
      
    }




    public void regenStamina(float deltaTime){
        if (staminaTimer < 0f) {
            float targetStaminaRegen = staminaRegen * staminaRegenPercept.getPercent();
            stamina += targetStaminaRegen * deltaTime;

            stamina = Math.min(stamina, staminaMax);

                
        } else {
            staminaTimer -= deltaTime;
        }
    }

    public void drainStamina(float deltaTime){
        float targetStaminaDrain = staminaDrain * staminaDrainPercept.getPercent();
        stamina -= targetStaminaDrain * deltaTime;

        if (stamina <= 0f) {
            stamina = 0f;
            staminaTimer = STAMINA_DELAY;
            isExhausted = true;
        } else {
            staminaTimer = STAMINA_DELAY;                
        }
    }
    


    // ** How to control stamina? **
    protected void controlStamina(float deltaTime){
        if (isInfiniteStamina) return;

        
        if (isRunning) {
            drainStamina(deltaTime);

        } else {
            regenStamina(deltaTime);
        }

        if (isExhausted && stamina >= staminaMax * EXHAUSTED_PERCEPT) {
            isExhausted = false;
        }
    }




    // ** WASD - Moving **
    protected void controlWASD(float deltaTime) {
    
        // Can i run?
        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT);
        isRunning = isShift && !isExhausted && isMoving();

        // Which speed do i use?
        float targetSpeed = isRunning ? speed * SPEED_UP : speed;
        targetSpeed *= speedPercept.getPercent();
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, SPEED_LERP * deltaTime);
        currentSpeed = Math.min(currentSpeed, SPEED_LIMIT);

        // X direction
        if (Gdx.input.isKeyPressed(Input.Keys.D) && !isStunned) {
            velocity.x = currentSpeed;
            flipX = true;

        } else if (Gdx.input.isKeyPressed(Input.Keys.A) && !isStunned) {
            velocity.x = -currentSpeed;
            flipX = false;
        } else {
            velocity.x = 0;
        }

        // Y direction
        if (Gdx.input.isKeyPressed(Input.Keys.W) && !isStunned) {
            velocity.y = currentSpeed;

        } else if (Gdx.input.isKeyPressed(Input.Keys.S) && !isStunned) {
            velocity.y = -currentSpeed;
        } else {
            velocity.y = 0;
        }
    }



    // ** Moving by X & Y axis ** 
    protected void controlXY(float deltaTime){
        hitbox.x += velocity.x * deltaTime;
        for (TileBlock tile : tiles){
            tile.collisionWithX(this);
        }
    
        hitbox.y += velocity.y * deltaTime;
        for (TileBlock tile : tiles){
            tile.collisionWithY(this);
        }
    }

    // ** control effects ** 
    protected void controlEffects(float deltaTime) {

        for (int i = effects.size - 1; i >= 0; i--) {

            BaseEffect effect = effects.get(i);

            effect.update(this, deltaTime);

            if (effect.isFinished()) {
                effect.onRemove(this);
                effects.removeIndex(i);
            }
        }
    }

    // ** Animation controller **
    protected void controlAnimation(float deltaTime) {
        if (isStunned) {
            setAnim("stun");
        } else if (isMoving()) {
            setAnim(isRunning ? "run" : "walk");
        } else {
            setAnim("idle");
        }
    }

    // ** Main **
    public void update(float deltaTime) {
        controlEffects(deltaTime);
        
        controlWASD(deltaTime);
        controlStamina(deltaTime);
        controlAnimation(deltaTime);

        controlXY(deltaTime);

    }

}

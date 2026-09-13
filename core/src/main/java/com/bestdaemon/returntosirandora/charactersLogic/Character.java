package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.blocks.TileBlock;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;

public class Character extends BaseCharacter {
    // Stun 
    protected boolean isStunned;
    protected float stunTimer;

    // Infinite stamina 
    protected boolean isInfiniteStamina;
    protected float infiniteStaminaTimer;

    // Blocks
    protected Array<TileBlock> blocks = new Array<>();


    public Character(CharacterDescription character) {
        super(character);

    }


    public void setBlocks(Array<TileBlock> tiles){
        blocks.addAll(tiles);
      
    }


    public void infiniteStamina(float delay){
        isInfiniteStamina = true;
        isExhausted = false;
        infiniteStaminaTimer = delay;
    }


    public void stun(float stunDelay) {
        isStunned = true;
        stunTimer = stunDelay;
    }   


    protected  void controlStamina(float deltaTime){
        if (isInfiniteStamina){
            infiniteStaminaTimer -= deltaTime;

            stamina += staminaRegen * deltaTime;

            if (stamina > staminaMax) {
                stamina = staminaMax;
            }

            if (infiniteStaminaTimer <= 0){
                isInfiniteStamina = false;
            }

            return;
        }
        

        // Here stamina works
        if (isRunning) {
            
            stamina -= staminaDrain * deltaTime;

            if (stamina <= 0f) {
                stamina = 0f;
                staminaTimer = staminaDelay;
                isExhausted = true;
            } else {
                staminaTimer = staminaDelay;                
            }
            

        } else {
            if (staminaTimer < 0f) {
                stamina += staminaRegen * deltaTime;

                if (stamina > staminaMax) {
                    stamina = staminaMax;
                }
            } else {
                staminaTimer -= deltaTime;
            }

        }
    }


    // ** Is player stunned? **
    protected  void controlStun(float deltaTime){
        if (isStunned){
            stunTimer -= deltaTime;

            if (stunTimer <= 0){
                isStunned = false;
            }
        }
    }


    // ** WASD - Moving **
    protected void controlPlayer(float deltaTime) {
        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT);

        // Can i run?
        if (isExhausted && stamina >= staminaMax * staminaPercent) {
            isExhausted = false;
        }

        boolean isMoving = velocity.len2() > 0.01f;
        isRunning = isShift && isMoving && !isExhausted;

        float targetSpeed = isRunning ? speedUp : speed;
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, 10f * deltaTime);

        // X direction
        if (Gdx.input.isKeyPressed(Input.Keys.D) && !isStunned) {
            velocity.x = currentSpeed;
            setFlipX(true);

        } else if (Gdx.input.isKeyPressed(Input.Keys.A) && !isStunned) {
            velocity.x = -currentSpeed;
            setFlipX(false);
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

    // ** Animation controller **
    protected void controlAnimation(float deltaTime) {
        animTimer += deltaTime;

        if (isStunned) {
            animState = 3;
        } else if (velocity.len2() > 0.01f) {
            if (isRunning) {
                animState = 2;
            } else {
                animState = 1;
            }
        } else {
            animState = 0;
        }
    }

    // ** Moving by X axis ** 
    protected void controlX(float deltaTime){
        hitbox.x += velocity.x * deltaTime;
        for (TileBlock block : blocks){
            block.collisionWithX(this);
        }
    }


    // ** Moving by Y axis **
    protected  void controlY(float deltaTime){
        hitbox.y += velocity.y * deltaTime;
        for (TileBlock block : blocks){
            block.collisionWithY(this);
        }
    }

    // ** Main **
    public void update(float deltaTime) {
        
        controlStun(deltaTime);
        controlPlayer(deltaTime);
        controlStamina(deltaTime);
        controlAnimation(deltaTime);

        controlX(deltaTime);
        controlY(deltaTime);

    }

}

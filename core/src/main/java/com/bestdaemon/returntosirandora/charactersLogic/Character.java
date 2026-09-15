package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.math.MathUtils;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.charactersLogic.utils.PerceptStats;
import com.bestdaemon.returntosirandora.tiles.TileBlock;

public class Character extends BaseCharacter {
    // statics
    protected static float EXHAUSTED_PERCEPT = 0.45f;
    protected static float STAMINA_DELAY = 0.3f;
    protected static float SPEED_LERP = 5f;
    protected static float SPEED_UP = 1.4f;

    // Speed and stamina
    protected PerceptStats speedPercept = new PerceptStats();
    protected PerceptStats staminaRegenPercept = new PerceptStats();
    protected PerceptStats staminaDrainPercept = new PerceptStats();


    // Stun 
    protected boolean isStunned;
    protected float stunTimer;

    // Infinite stamina 
    protected boolean isInfiniteStamina;
    protected float infiniteStaminaTimer;

    // Ghost mode
    protected boolean isGhost;
    protected float ghostTimer;

    // Blocks
    protected Array<TileBlock> blocks = new Array<>();


    public Character(CharacterDescription character) {
        super(character);
        staminaRegenPercept.increase(2.75f);
    }


    public void setBlocks(Array<TileBlock> tiles){
        blocks.addAll(tiles);
      
    }


    public boolean isGhost(){
        return isGhost;
    }


    public void ghost(float delay){
        isGhost = true;
        ghostTimer = delay;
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


    protected void controlGhost(float deltaTime){
        if (!isGhost) return;

        ghostTimer -= deltaTime;

        if (ghostTimer <= 0){
            isGhost = false;
        }
        
    }


    protected void controlStamina(float deltaTime){
        if (isInfiniteStamina){
            infiniteStaminaTimer -= deltaTime;

            float targetStaminaRegen = staminaRegen * staminaRegenPercept.getPercent();
            stamina += targetStaminaRegen * deltaTime;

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
            
            float targetStaminaDrain = staminaDrain * staminaDrainPercept.getPercent();
            stamina -= targetStaminaDrain * deltaTime;

            if (stamina <= 0f) {
                stamina = 0f;
                staminaTimer = STAMINA_DELAY;
                isExhausted = true;
            } else {
                staminaTimer = STAMINA_DELAY;                
            }
            

        } else {
            if (staminaTimer < 0f) {
                float targetStaminaRegen = staminaRegen * staminaRegenPercept.getPercent();
                stamina += targetStaminaRegen * deltaTime;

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
        if (isExhausted && stamina >= staminaMax * EXHAUSTED_PERCEPT) {
            isExhausted = false;
        }

        boolean isMoving = velocity.len2() > 0.01f;
        isRunning = isShift && isMoving && !isExhausted;

        float targetSpeed = isRunning ? speed * SPEED_UP : speed;
        targetSpeed *= speedPercept.getPercent();
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, SPEED_LERP * deltaTime);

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

        controlGhost(deltaTime);

        controlX(deltaTime);
        controlY(deltaTime);

    }

}

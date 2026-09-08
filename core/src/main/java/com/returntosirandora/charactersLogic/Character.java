package com.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.returntosirandora.blocks.BaseBlock;
import com.returntosirandora.characters.defenition.CharacterDescription;

public class Character extends BaseCharacter {

    public Character(CharacterDescription character) {
        super(character);

    }

    protected void controlPlayer(float deltaTime) {
        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT);

        // Can i run?
        if (isExhausted && stamina >= staminaMax * 0.5) {
            isExhausted = false;
        }

        boolean isMoving = velocity.len2() > 0.01f;
        isRunning = isShift && isMoving && !isExhausted;

        float targetSpeed = isRunning ? speedUp : speed;
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, 10f * deltaTime);

        // X direction
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            velocity.x = currentSpeed;
            flipX = true;

        } else if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            velocity.x = -currentSpeed;
            flipX = false;
        } else {
            velocity.x = 0;
        }

        // Y direction
        if (Gdx.input.isKeyPressed(Input.Keys.W)) {
            velocity.y = currentSpeed;

        } else if (Gdx.input.isKeyPressed(Input.Keys.S)) {
            velocity.y = -currentSpeed;
        } else {
            velocity.y = 0;
        }

        // Sprint
        if (isRunning) {
            stamina -= staminaDrain * deltaTime;

            if (stamina < 0f) {
                stamina = 0;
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

    protected void controlAnimation() {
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

    public void update(float deltaTime) {
        animTimer += deltaTime;
        

        if (!isStunned) {
            controlPlayer(deltaTime);

        } else {
            velocity.setZero();
            stunTimer -= deltaTime;

            if (stunTimer <= 0) {
                isStunned = false;
            }
        }

        controlAnimation();

        hitbox.x += velocity.x * deltaTime;
        for (BaseBlock block : blocks){
            block.collisionWithX(this);
        }

        hitbox.y += velocity.y * deltaTime;
        for (BaseBlock block : blocks){
            block.collisionWithY(this);
        }

    }

}

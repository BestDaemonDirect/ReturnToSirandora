package com.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.returntosirandora.blocks.BaseBlock;
import com.returntosirandora.characters.defenition.CharacterDescription;

public class Character extends BaseCharacter {
    private final Array<BaseBlock> blocks = new Array<>();

    public void setBlocks(Array<BaseBlock> blocks) {
        this.blocks.clear();
        this.blocks.addAll(blocks);
    }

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
        boolean isRunning = isShift && isMoving && !isExhausted;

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

    protected void collisionX() {
        for (BaseBlock block : blocks) {
            block.collisionWithX(this);
        }
    }

    protected void collisionY() {
        for (BaseBlock block : blocks) {
            block.collisionWithY(this);
        }
    }

    protected void controlAnimation() {
        if (velocity.len2() > 0.01f) {
            animState = 1;
        } else {
            animState = 0;
        }
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        controlPlayer(deltaTime);
        controlAnimation();

        hitbox.x += velocity.x * deltaTime;
        collisionX();

        hitbox.y += velocity.y * deltaTime;
        collisionY();

    }

    @Override
    public void end() {
        super.end();

    }

}

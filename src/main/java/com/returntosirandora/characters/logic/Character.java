package com.returntosirandora.characters.logic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.returntosirandora.utils.SafeLoad;

public class Character extends AbstractCharacter {
    Texture texture;

    public void create() {
        texture = SafeLoad.pixmap(256, 256, 1f, 0f, 0f);
    }

    protected void controlPlayer(float deltaTime) {

        boolean isRunning = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)
                && stamina > staminaSprintThreshold;

        float currentSpeed = isRunning ? speedUp : speed;

        // X direction
        if (Gdx.input.isKeyPressed(Input.Keys.D)) {
            velocity.x = currentSpeed;

        } else if (Gdx.input.isKeyPressed(Input.Keys.A)) {
            velocity.x = -currentSpeed;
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

        position.mulAdd(velocity, deltaTime);

    }

    public void update(float deltaTime) {
        if (isStanding) {
            controlPlayer(deltaTime);
        }
    }

    public void render(SpriteBatch batch) {
        batch.draw(texture, position.x, position.y);
    }

    public void end() {
        texture.dispose();
    }

}

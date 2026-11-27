package com.bestdaemon.returntosirandora.character;


import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.world.WorldContract;

import java.util.Random;

public class AICharacter extends Character{
    private final Random random = new Random();
    private final Vector2 direction = new Vector2();

    private float timer;

    private boolean isUpdate;


    public AICharacter(CharacterDescription description, WorldContract world) {
        super(description, world);
        chooseNextAction();

        isUpdate = false;
    }

    @Override
    protected void controlMovement(float deltaTime) {
        if (!isUpdate) return;

        velocity.setZero();

        timer -= deltaTime;

        if (timer <= 0 || (direction.len2() > 0 && pushingIntoWall(direction.x, direction.y))) {
            chooseNextAction();
        }

        velocity.set(direction);

        // Flip
        if (velocity.x > 0) {
            isFlipX = inversedFlipX;
        } else if (velocity.x < 0) {
            isFlipX = !inversedFlipX;
        }
    }

    private void chooseNextAction() {
        boolean moving = random.nextFloat() > 0.3f;

        if (moving) {
            direction.set(
                    random.nextFloat() * 2f - 1f,
                    random.nextFloat() * 2f - 1f
            ).nor();

            timer = random(1.5f, 4f);
        } else {
            direction.setZero();
            timer = random(0.5f, 2f);
        }
    }

    private float random(float min, float max) {
        return min + random.nextFloat() * (max - min);
    }
}

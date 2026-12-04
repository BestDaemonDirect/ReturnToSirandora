package com.bestdaemon.returntosirandora.character;


import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.world.WorldContract;

import java.util.Random;

public class AICharacter extends Character {
    private final Random random = new Random();
    private final Vector2 direction = new Vector2();

    private float timer;
    private boolean run;
    private boolean active;

    public AICharacter(CharacterDescription description, WorldContract world) {
        super(description, world);
        chooseNextAction();
        //setActive(true);
    }

    public void setActive(boolean active) { this.active = active; }

    @Override
    protected void controlMovement(float deltaTime) {
        if (!active) return;

        timer -= deltaTime;

        if (timer <= 0 ) {
            chooseNextAction();
        }

        move(direction.x, direction.y);
        sprint(run);
    }

    private void chooseNextAction() {
        boolean moving = random.nextFloat() > 0.3f;

        if (moving) {
            direction.set(random.nextFloat() * 2f - 1f,
                    random.nextFloat() * 2f - 1f).nor();
            run = random.nextFloat() < 0.25f;      // иногда бежит, canSprint() проверит стамину
            timer = random(1.5f, 4f);
        } else {
            direction.setZero();
            run = false;
            timer = random(0.5f, 2f);
        }
    }

    private float random(float min, float max) {
        return min + random.nextFloat() * (max - min);
    }
}
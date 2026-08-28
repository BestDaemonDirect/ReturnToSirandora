package com.returntosirandora.characters.logic;

import com.badlogic.gdx.math.Vector2;
import com.returntosirandora.characters.defenition.CharacterDescription;

public class AbstractCharacter {
    protected CharacterDescription character;

    protected int health;
    protected boolean isStanding;

    protected int speed;
    protected int speedUp;

    protected float staminaDelay = 0.8f;
    protected float staminaTimer = 0.0f;
    protected float staminaSprintThreshold = 10f;
    protected float staminaRegen = 12.5f;
    protected float staminaDrain = 25f;

    protected float stamina;
    protected float staminaMax;

    protected Vector2 position;
    protected Vector2 velocity = new Vector2();

    public AbstractCharacter(CharacterDescription character) {
        this.character = character;

        this.isStanding = true;

        this.speed = character.getSpeed();
        this.speedUp = character.getSpeedUp();

        this.staminaMax = character.getStamina();
        this.stamina = staminaMax;

        this.health = character.getHealth();
    }

    public void setPos(float x, float y) {
        this.position = new Vector2(x, y);
    }

    public int getHealth() {
        return health;
    }

    public float getStamina() {
        return stamina;
    }

    public float getMaxStamina() {
        return staminaMax;
    }

    public float getX() {
        return position.x;
    }

    public float getY() {
        return position.y;
    }

    public Vector2 getPos() {
        return position;
    }

}

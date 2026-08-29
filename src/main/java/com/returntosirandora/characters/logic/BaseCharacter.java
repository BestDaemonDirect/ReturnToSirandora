package com.returntosirandora.characters.logic;

import com.badlogic.gdx.math.Vector2;

import java.util.HashMap;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import com.returntosirandora.characters.defenition.CharacterDescription;
//import com.returntosirandora.utils.UPath;
import com.returntosirandora.utils.UPath;

public class BaseCharacter {
    // Meta
    protected CharacterDescription character;

    // Health
    protected int health;

    // Speed
    protected int speed;
    protected int speedUp;
    protected float currentSpeed = 0f;

    // Stamina
    protected boolean isExhausted = false;

    protected float staminaDelay = 0.8f;
    protected float staminaTimer = 0.0f;
    protected float staminaSprintThreshold = 10f;
    protected float staminaRegen = 12.5f;
    protected float staminaDrain = 25f;

    protected float stamina;
    protected float staminaMax;

    // Flip
    protected boolean flipX = false;

    // Position
    protected Vector2 position = new Vector2();
    protected Vector2 velocity = new Vector2();

    // Animation
    protected final HashMap<Integer, Animation<TextureRegion>> animationDict = new HashMap<>();
    protected TextureAtlas mainAtlas;
    protected Sprite mainSprite;
    protected int animState = 0;
    protected float animTimer = 0f;

    public BaseCharacter(CharacterDescription character) {
        this.character = character;

        this.speed = character.getSpeed();
        this.speedUp = character.getSpeedUp();

        this.staminaMax = character.getStamina();
        this.stamina = staminaMax;

        this.health = character.getHealth();

        this.mainAtlas = new TextureAtlas(UPath.images(character.getAtlasPath()));
        this.animationDict.put(0, new Animation<>(0.1f, mainAtlas.findRegions("chrIdle"), Animation.PlayMode.LOOP));
        this.animationDict.put(1, new Animation<>(0.1f, mainAtlas.findRegions("chrWalk"), Animation.PlayMode.LOOP));

        this.mainSprite = new Sprite();
        this.mainSprite.setSize(64, 96);

    }

    public void setPos(float x, float y) {
        this.position = new Vector2(x, y);
    }

    public boolean isExhausted() {
        return isExhausted;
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

    public void update(float deltaTime) {
        animTimer += deltaTime;
    }

    public void render(SpriteBatch batch) {
        Animation<TextureRegion> currentAnim = animationDict.get(animState);

        TextureRegion currentFrame = currentAnim.getKeyFrame(animTimer);

        mainSprite.setRegion(currentFrame);
        mainSprite.setPosition(position.x, position.y);
        mainSprite.setFlip(flipX, false);

        mainSprite.draw(batch);

    }

    public void end() {
        if (mainAtlas != null) {
            mainAtlas.dispose();
        }
    }

}

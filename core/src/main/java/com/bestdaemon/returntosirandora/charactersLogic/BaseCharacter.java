package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


import java.util.HashMap;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class BaseCharacter {
    // Meta
    protected CharacterDescription character;

    // Health
    protected int health;

    // Speed
    protected boolean isRunning;

    protected int speed;
    protected float currentSpeed;

    // Stamina
    protected boolean isExhausted;
    protected float staminaTimer = 0.0f;

    protected float staminaRegen = 15f;
    protected float staminaDrain = 25f;


    protected float stamina;
    protected float staminaMax;

    // Flip
    private boolean flipX;

    // Position
    protected Rectangle hitbox = new Rectangle(0, 0, 64, 96);
    protected Vector2 velocity = new Vector2();

    // Animation
    protected final HashMap<Integer, Animation<TextureRegion>> animationDict = new HashMap<>();

    protected Sprite mainSprite;
    protected int animState;
    protected float animTimer;

    public BaseCharacter(CharacterDescription character) {
        this.character = character;

        this.speed = character.getSpeed();

        this.staminaMax = character.getStamina();
        this.stamina = staminaMax;

        this.health = character.getHealth();

       
        TextureAtlas mainAtlas = UAssets.get(UPath.images(character.getAtlasPath()), TextureAtlas.class);
        this.animationDict.put(0, new Animation<>(0.1f, mainAtlas.findRegions("chrIdle"), Animation.PlayMode.LOOP));
        this.animationDict.put(1, new Animation<>(0.1f, mainAtlas.findRegions("chrWalk"), Animation.PlayMode.LOOP));
        this.animationDict.put(2, new Animation<>(0.1f, mainAtlas.findRegions("chrRun"), Animation.PlayMode.LOOP));
        this.animationDict.put(3, new Animation<>(0.1f, mainAtlas.findRegions("chrStun"), Animation.PlayMode.LOOP));

        this.mainSprite = new Sprite();
        this.mainSprite.setSize(64, 96);

    }


    protected void setFlipX(boolean flipX){
        this.flipX = flipX;
    }

    public void setExhausted(boolean exhausted){
        isExhausted = exhausted;
    }

    public void setPosition(float x, float y) {
        hitbox.x = x;
        hitbox.y = y;
    }

    public void setPosition(Vector2 pos){
        hitbox.setPosition(pos.x, pos.y);
    }

    


    public boolean isKiller() {
        return character.isKiller();
    }

    public boolean isSurvival() {
        return character.isSurvival();
    }

    public boolean isProtector() {
        return character.isProtector();
    }

    public boolean isExhausted() {
        return isExhausted;
    }

    public Vector2 getPosition() {
        return new Vector2(hitbox.x, hitbox.y);
    }

    public CharacterDescription getDescription() {
        return character;
    }

    public int getHealth() {
        return health;
    }

    public float getStamina() {
        return stamina;
    }

    public float getMaxStamina(){
        return staminaMax;
    }

    public float getSpeed(){
        return currentSpeed;
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public Vector2 getVelocity() {
        return velocity;
    }


    public void render(SpriteBatch batch) {
        Animation<TextureRegion> animation = animationDict.get(animState);

        if (animation == null || animation.getKeyFrames().length == 0) {
            return;
        }

        TextureRegion currentFrame = animation.getKeyFrame(animTimer);

        mainSprite.setRegion(currentFrame);
        mainSprite.setPosition(hitbox.x, hitbox.y);
        mainSprite.setFlip(flipX, false);

        mainSprite.draw(batch);

    }
}

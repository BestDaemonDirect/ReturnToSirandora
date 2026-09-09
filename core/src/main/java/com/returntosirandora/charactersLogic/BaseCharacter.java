package com.returntosirandora.charactersLogic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import java.util.HashMap;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.returntosirandora.blocks.BaseBlock;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.utils.UAssets;
import com.returntosirandora.utils.UPath;

public class BaseCharacter {
    // Meta
    protected CharacterDescription character;

    // Health
    protected int health;

    // Stun
    protected boolean isStunned;
    protected float stunTimer = 0f;

    // Speed
    protected boolean isRunning;

    protected int speed;
    protected int speedUp;
    protected float currentSpeed = 0f;

    // Stamina
    protected boolean isExhausted;

    protected float staminaDelay = 0.8f;
    protected float staminaTimer = 0.0f;
    protected float staminaSprintThreshold = 10f;
    protected float staminaRegen = 15f;
    protected float staminaDrain = 25f;

    protected float stamina;
    protected float staminaMax;

    // Blocks
    protected Array<BaseBlock> blocks = new Array<>();

    // Flip
    protected boolean flipX;

    // Position
    protected Rectangle hitbox = new Rectangle(0, 0, 64, 96);
    protected Vector2 velocity = new Vector2();

    // Animation
    protected final HashMap<Integer, Animation<TextureRegion>> animationDict = new HashMap<>();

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

        // 0 - Idle, 1 - Walk, 2 - Run, 3 - Stun, 4 - dead
       
        TextureAtlas mainAtlas = UAssets.get(UPath.images(character.getAtlasPath()), TextureAtlas.class);
        this.animationDict.put(0, new Animation<>(0.1f, mainAtlas.findRegions("chrIdle"), Animation.PlayMode.LOOP));
        this.animationDict.put(1, new Animation<>(0.1f, mainAtlas.findRegions("chrWalk"), Animation.PlayMode.LOOP));
        this.animationDict.put(2, new Animation<>(0.1f, mainAtlas.findRegions("chrRun"), Animation.PlayMode.LOOP));
        this.animationDict.put(3, new Animation<>(0.1f, mainAtlas.findRegions("chrStun"), Animation.PlayMode.LOOP));

        this.mainSprite = new Sprite();
        this.mainSprite.setSize(64, 96);

    }

    // Only set
    public void setBlocks(Array<BaseBlock> blocks){
        this.blocks.addAll(blocks);
        
    }

    public void setPosition(float x, float y) {
        hitbox.x = x;
        hitbox.y = y;
    }

    public void giveStun(float stunDelay) {
        isStunned = true;
        stunTimer = stunDelay;
    }

    // Only get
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

    public Rectangle getHitbox() {
        return hitbox;
    }

    public Vector2 getVelocity() {
        return velocity;
    }

    // Main methods
    public void render(SpriteBatch batch) {
        Animation<TextureRegion> currentAnim = animationDict.getOrDefault(animState, animationDict.get(0));

        TextureRegion currentFrame = currentAnim.getKeyFrame(animTimer);

        mainSprite.setRegion(currentFrame);
        mainSprite.setPosition(hitbox.x, hitbox.y);
        mainSprite.setFlip(flipX, false);

        mainSprite.draw(batch);

    }



}

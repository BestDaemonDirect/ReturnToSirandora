package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ObjectMap;

import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;


import com.bestdaemon.returntosirandora.abilityLogic.BaseAbility;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class BaseCharacter {
    // Meta
    private CharacterDescription character;

    // Health
    protected int health;

    // Speed
    protected boolean isRunning;

    protected int speed;
    protected float currentSpeed;

    // Stamina
    
    protected float staminaTimer;

    protected float staminaRegen;
    protected float staminaDrain;

    protected float stamina;
    protected float staminaMax;

    // Sprite attr
    protected float alpha = 1f;
    protected boolean flipX;

    // Position
    protected Rectangle hitbox = new Rectangle(0, 0, 64, 96);
    protected Vector2 velocity = new Vector2();

    // Abilities
    protected BaseAbility ability1;
    protected BaseAbility ability2;

    // Animation
    private ObjectMap<String, Animation<TextureRegion>> animations = new ObjectMap<>();
    private String animState = "idle";
    private float animTimer;

    protected Sprite mainSprite;
    
    

    public BaseCharacter(CharacterDescription character) {
        this.character = character;

        this.speed = character.getSpeed();

        this.staminaDrain = character.getStaminaDrain();
        this.staminaRegen = character.getStaminaRegen();

        this.staminaMax = character.getStamina();
        this.stamina = staminaMax;

        this.health = character.getHealth();

        // Ability
        this.ability1 = new BaseAbility(character.getAbility1());
        this.ability2 = new BaseAbility(character.getAbility2());

       
        // Animations and sprite
        TextureAtlas mainAtlas = UAssets.get(UPath.images(character.getAtlasPath()), TextureAtlas.class);

        this.mainSprite = new Sprite();
        this.mainSprite.setSize(64, 96);


        this.animations.put("idle", new Animation<>(0.1f, mainAtlas.findRegions("chrIdle"), Animation.PlayMode.LOOP));
        this.animations.put("walk", new Animation<>(0.1f, mainAtlas.findRegions("chrWalk"), Animation.PlayMode.LOOP));
        this.animations.put("run", new Animation<>(0.1f, mainAtlas.findRegions("chrRun"), Animation.PlayMode.LOOP));
        this.animations.put("stun", new Animation<>(0.1f, mainAtlas.findRegions("chrStun"), Animation.PlayMode.LOOP));

        

    }



    public void setAnim(String anim){animState = anim;}

    public void setPosition(Vector2 pos){hitbox.setPosition(pos.x, pos.y);}
    public Vector2 getPosition() {return new Vector2(hitbox.x, hitbox.y);}
    

    // Ability get
    public BaseAbility getAbility1(){return ability1;}
    public BaseAbility getAbility2(){return ability2;}


    // Roles
    public boolean isKiller() {return character.isKiller();}
    public boolean isSurvival() {return character.isSurvival();}
    public boolean isProtector() {return character.isProtector();}

    // Moving
    public boolean isMoving() {return velocity.len2() > 0.01f;}

    
    // Meta
    public CharacterDescription getDescription() {return character;}

    // Attributes
    public int getHealth() {return health;}

    public float getStamina() {return stamina;}

    public float getMaxStamina(){return staminaMax;}

    public float getSpeed(){return currentSpeed;}

    public Rectangle getHitbox() {return hitbox;}

    public Vector2 getVelocity() {return velocity;}


    // Finally rendering
    public void render(SpriteBatch batch, float deltaTime) {
        animTimer += deltaTime;

        Animation<TextureRegion> animation = animations.get(animState);

        if (animation == null || animation.getKeyFrames().length == 0) {
            return;
        }

        TextureRegion currentFrame = animation.getKeyFrame(animTimer);

        mainSprite.setRegion(currentFrame);
        
        mainSprite.setPosition(hitbox.x, hitbox.y);
        mainSprite.setFlip(flipX, false);
        mainSprite.setAlpha(alpha);

        mainSprite.draw(batch);

    }
}

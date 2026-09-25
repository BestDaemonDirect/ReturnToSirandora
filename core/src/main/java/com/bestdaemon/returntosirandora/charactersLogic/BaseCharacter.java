package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.abilityLogic.BaseAbility;
import com.bestdaemon.returntosirandora.characters.content.CharacterAbilities;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.graphics.animations.AnimationController;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

public class BaseCharacter {
    public static enum CharacterState {
        NORMAL,
        LOW_HEALTH,
        DEAD,
        GHOST
    }


    // Meta
    public final CharacterDescription description;

    // Character state
    protected CharacterState currentState = CharacterState.NORMAL;

    // Health
    protected int health;

    // Speed
    protected float speed;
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
    public final BaseAbility ability1;
    public final BaseAbility ability2;

    // Animation
    private final AnimationController animController;
    private String animState = "idle";

    // Can animation work with his basic animation condition?
    protected boolean isBasicCondition = true;

    // Hot to draw a character
    private final Sprite mainSprite;
    
    

    public BaseCharacter(CharacterDescription description) {
        this.description = description;

        this.speed = description.getSpeed();

        this.staminaDrain = description.getStaminaDrain();
        this.staminaRegen = description.getStaminaRegen();

        this.staminaMax = description.getStamina();
        this.stamina = staminaMax;

        this.health = description.getHealth();

        // Ability
        if (description.getAbility1() != null){
            this.ability1 = new BaseAbility(description.getAbility1());
        } else {
            this.ability1 = new BaseAbility(CharacterAbilities.NULL_ABILITIY);
        }
        
        if (description.getAbility2() != null){
            this.ability2 = new BaseAbility(description.getAbility2());
        } else {
            this.ability2 = new BaseAbility(CharacterAbilities.NULL_ABILITIY);
        }

       
        // Animations and sprite
        TextureAtlas mainAtlas = UAssets.get(UPath.images(description.getAtlasPath()), TextureAtlas.class);
        animController = new AnimationController(mainAtlas);

        animController.register("idle", "chrIdle");
        animController.register("walk", "chrWalk");
        animController.register("run", "chrRun");
        animController.register("stun", "chrStun");

        mainSprite = new Sprite();
        mainSprite.setSize(64, 96);


        
    }



    public void setAnim(String anim){
        setAnim(anim, true);
    }

    public void setAnim(String anim, boolean basicCondition){
        isBasicCondition = basicCondition;
        animState = anim;
    }


    // Roles
    public boolean isKiller() {return description.isKiller();}
    public boolean isSurvival() {return description.isSurvival();}
    public boolean isProtector() {return description.isProtector();}


    // Attributes
    public int getHealth() {return health;}


    public float getStamina() {return stamina;}
    public float getMaxStamina(){return staminaMax;}
    public float getStaminaTimer(){return staminaTimer;}

    public float getSpeed(){return currentSpeed;}


    // Physic
    public void setPosition(Vector2 pos){hitbox.setPosition(pos.x, pos.y);}
    public Vector2 getPosition() {return new Vector2(hitbox.x, hitbox.y);}

    public Rectangle getHitbox() {return hitbox;}
    public Vector2 getVelocity() {return velocity;}


    // Finally rendering
    public void render(SpriteBatch batch, float deltaTime) {
    
        TextureRegion currentFrame = animController.getFrame(deltaTime, animState);
        
        if (currentFrame != null) mainSprite.setRegion(currentFrame);
        
        mainSprite.setPosition(hitbox.x, hitbox.y);
        mainSprite.setFlip(flipX, false);
        mainSprite.setAlpha(alpha);

        mainSprite.draw(batch);

    }
}

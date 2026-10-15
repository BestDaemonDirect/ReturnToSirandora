package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


import com.bestdaemon.returntosirandora.ability.AbilityManager;

import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;

import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterAnimationDescription;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.graphics.animations.AnimationController2D;
import com.bestdaemon.returntosirandora.world.entities.Entity;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;


public class BaseCharacter extends Entity {
    // Meta
    public final CharacterDescription description;

    // Health
    protected final HealthSystem health;

    // Speed
    protected float speed;
    protected float currentSpeed;
    protected boolean isRunning;

    // Stamina
    protected final StaminaSystem stamina;

    // Ghost and stun
    protected boolean isStunned;
    protected boolean isGhost;


    // Sprite attr
    protected boolean inversedFlipX;


    // Position
    protected Vector2 velocity;

    // Abilities
    public final AbilityManager ability1;
    public final AbilityManager ability2;

    // Animation
    private final AnimationController2D animController;

    protected boolean isBasicCondition = true;

    public final String DEAD_ANIM = "dead";

    public final String IDLE_ANIM = "idle";
    public final String WALK_ANIM = "walk";
    public final String RUN_ANIM = "run";
    public final String STUN_ANIM = "stun";

    public final String IDLE_LH_ANIM = "idleLH";
    public final String WALK_LH_ANIM = "walkLH";
    public final String STUN_LH_ANIM = "stunLH";

    public final String IDLE_ND_ANIM = "idleND";
    public final String WALK_ND_ANIM = "walkND";
    public final String STUN_ND_ANIM = "stunND";
    
    

    public BaseCharacter(CharacterDescription description) {
        this.description = description;

        this.speed = description.getSpeed();

        // Component Stamina
        this.stamina = new StaminaSystem(
                description.getStamina(),
                description.getStaminaDrain(),
                description.getStaminaRegen());

        // Component Health
        this.health = new HealthSystem(description.getHealth());

        this.renderOffsetX = description.getOffsetX();
        this.renderOffsetY = description.getOffsetY();

        this.renderWidth = description.getRenderWidth();
        this.renderHeight = description.getRenderHeight();
        this.inversedFlipX = description.isInversedFlipX();

        // Ability
        this.ability1 = new AbilityManager(description.getAbility1());
        this.ability2 = new AbilityManager(description.getAbility2());


       
        // Animations
        TextureAtlas mainAtlas;

        if (UPath.images(description.getAtlasPath()).exists()){
            mainAtlas = UAssets.get(UPath.images(description.getAtlasPath()), TextureAtlas.class);
        } else {
            mainAtlas = UAssets.get(UPath.images(ContentPaths.STRING_DEFAULT_ATLAS), TextureAtlas.class);
        }


        animController = new AnimationController2D(mainAtlas, IDLE_ANIM);


        // Custom animations
        for (CharacterAnimationDescription animation : description.getAnimations()){
            animController.register(animation.name, animation.atlasName, animation.duration, animation.loop);
        }

        // Basic animations
        animController.register(IDLE_ANIM, "chrIdle");
        animController.register(WALK_ANIM, "chrWalk");
        animController.register(RUN_ANIM, "chrRun");
        animController.register(STUN_ANIM, "chrStun");

        animController.register(IDLE_LH_ANIM, "chrIdleLH");
        animController.register(WALK_LH_ANIM, "chrWalkLH");
        animController.register(STUN_LH_ANIM, "chrStunLH");

        animController.register(IDLE_ND_ANIM, "chrIdleND");
        animController.register(WALK_ND_ANIM, "chrWalkND");
        animController.register(STUN_ND_ANIM, "chrStunND");

        animController.register(DEAD_ANIM, "chrDead", 0.25f, false);


        // Physic
        this.velocity = new Vector2();
        this.hitbox = new Rectangle(0, 0, renderWidth / 2f, renderHeight / 2f);

    }


    // Animation
    public void setAnim(String animState){
        setAnim(animState, true);
    }

    public void setAnim(String animState, boolean basicCondition){
        isBasicCondition = basicCondition;
        animController.setAnimState(animState);
    }

    // For render
    @Override
    public TextureRegion getRegion(float deltaTime){
        return animController.getFrame(deltaTime);
    }



    // Roles
    public boolean isKiller() {return description.isKiller();}
    public boolean isSurvival() {return description.isSurvival();}
    public boolean isProtector() {return description.isProtector();}


    // Game logic
    public boolean isPlayerLost(){
        return health.isLost();
    }

    public HealthSystem.State getState(){
        return health.getState();
    }

    // Component
    public HealthSystem getHealthSystem(){
        return health;
    }

    public StaminaSystem getStaminaSystem(){
        return stamina;
    }


    // Attributes
    public void setStun(boolean isStunned){
        this.isStunned = isStunned;
    }

    public boolean isStunned(){
        return isStunned;
    }

    public void setGhost(boolean isGhost){
        this.isGhost = isGhost;
    }

    public boolean isGhost(){
        return isGhost;
    }

    public boolean isMoving(){
        return velocity.len2() >= 0.05f;
    }

    public boolean canMoving(){
        return !health.isDead() && !isStunned;
    }

    public boolean isRunning(){
        return isRunning;
    }

    public float getHealthTimer(){return health.getTimer();}
    public float getHealthMax(){return health.getHealthMax();}
    public float getHealth() {return health.getHealth();}


    public float getStamina() {return stamina.getStamina();}
    public float getMaxStamina(){return stamina.getStaminaMax();}
    public float getStaminaTimer(){return stamina.getStaminaTimer();}

    public float getSpeed(){return currentSpeed;}


    // Physic
    public Vector2 getVelocity() {return velocity;}

}

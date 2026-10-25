package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


import com.bestdaemon.returntosirandora.character.ability.Ability;

import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.SpeedSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;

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
    protected final SpeedSystem speed;
    protected boolean isSprint;

    // Stamina
    protected final StaminaSystem stamina;

    // Ghost and stun
    protected boolean isStunned;
    protected boolean isGhost;

    // Its me?
    protected boolean isMe;

    // Sprite attr
    protected boolean inversedFlipX;

    // Position
    protected Vector2 velocity;

    // Abilities
    public final Ability ability1;
    public final Ability ability2;

    // Animation
    protected final AnimationController2D animController;

    protected boolean isBasicCondition = true;

    public static final String DEAD_ANIM = "dead";
    public static final String IDLE_ANIM = "idle";
    public static final String WALK_ANIM = "walk";
    public static final String RUN_ANIM = "run";
    public static final String STUN_ANIM = "stun";
    public static final String IDLE_LH_ANIM = "idleLH";
    public static final String WALK_LH_ANIM = "walkLH";

    

    public BaseCharacter(CharacterDescription description) {
        this.description = description;

        // Component Speed
        this.speed = new SpeedSystem(description.getSpeed());

        // Component Stamina
        this.stamina = new StaminaSystem(
                description.getStamina(),
                description.getStaminaDrain(),
                description.getStaminaRegen());

        // Component Health
        this.health = new HealthSystem(description.getHealth());


        // Render
        this.renderOffsetX = description.getOffsetX();
        this.renderOffsetY = description.getOffsetY();

        this.renderWidth = description.getRenderWidth();
        this.renderHeight = description.getRenderHeight();

        this.inversedFlipX = description.getInversedFlipX();
        this.isFlipY = description.getInversedFlipY();

        // Ability
        this.ability1 = new Ability(description.getAbility1());
        this.ability2 = new Ability(description.getAbility2());


       
        // Animations
        TextureAtlas mainAtlas = UAssets.get(UPath.images(description.getAtlasPath()), TextureAtlas.class);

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

    public boolean isAnimationFinished(){
        return animController.isFinished();
    }



    // Roles
    public boolean isKiller() {
        return description.isKiller();
    }

    public boolean isSurvival() {
        return description.isSurvival();
    }

    public boolean isProtector() {
        return description.isProtector();
    }



    // Game logic
    public boolean isPlayerLost(){
        return health.isLost();
    }


    // Component
    public HealthSystem getHealthSystem(){
        return health;
    }

    public SpeedSystem getSpeedSystem(){
        return speed;
    }

    public StaminaSystem getStaminaSystem(){
        return stamina;
    }


    // Attributes
    public void setMain(boolean isMe){
        this.isMe = isMe;
    }

    public boolean isMain(){
        return isMe;
    }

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

    public boolean isReallyRunning(){
        return velocity.len2() >= 160000f && isSprint;
    }

    public boolean canMoving(){
        return !health.isDead() && !isStunned;
    }

    public boolean isSprint(){
        return isSprint;
    }


    public Vector2 getVelocity() {
        return velocity;
    }

}

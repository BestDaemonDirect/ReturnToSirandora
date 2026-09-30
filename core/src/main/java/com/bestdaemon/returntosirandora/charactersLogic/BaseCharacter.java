package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;


import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.returntosirandora.abilityLogic.AbilityManager;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.characters.content.CharacterAbilities;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.graphics.animations.AnimationController;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;


public class BaseCharacter {
    public enum CharacterState {
        NORMAL,
        LOW_HEALTH,
        ALMOST_DEAD,
        DEAD,
        GHOST
    }


    // Meta
    public final CharacterDescription description;

    // Character state
    protected CharacterState currentState = CharacterState.NORMAL;

    // Health
    protected float nearDeathTimer;

    protected float health;
    protected float healthMax;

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
    protected boolean inversedFlipX;
    protected boolean flipX;

    protected float renderWidth;
    protected float renderHeight;

    // Position
    protected Rectangle hitbox = new Rectangle(0, 0, 64, 64);
    protected Vector2 velocity = new Vector2();

    // Abilities
    public final AbilityManager ability1;
    public final AbilityManager ability2;

    // Animation
    private final AnimationController animController;

    // Can animation work with his basic animation condition?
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

        this.staminaDrain = description.getStaminaDrain();
        this.staminaRegen = description.getStaminaRegen();

        this.staminaMax = description.getStamina();
        this.stamina = staminaMax;

        this.healthMax = description.getHealth();
        this.health = healthMax;

        this.renderWidth = description.getRenderWidth();
        this.renderHeight = description.getRenderHeight();
        this.inversedFlipX = description.isInversedFlipX();

        // Ability
        if (description.getAbility1() != null){
            this.ability1 = new AbilityManager(description.getAbility1());
        } else {
            this.ability1 = new AbilityManager(CharacterAbilities.NULL_ABILITIY);
        }
        
        if (description.getAbility2() != null){
            this.ability2 = new AbilityManager(description.getAbility2());
        } else {
            this.ability2 = new AbilityManager(CharacterAbilities.NULL_ABILITIY);
        }

       
        // Animations
        TextureAtlas mainAtlas;

        if (UPath.images(description.getAtlasPath()).exists()){
            mainAtlas = UAssets.get(UPath.images(description.getAtlasPath()), TextureAtlas.class);
        } else {
            mainAtlas = UAssets.get(UPath.images(ContentPaths.STRING_DEFAULT_ATLAS), TextureAtlas.class);
        }


        animController = new AnimationController(mainAtlas, IDLE_ANIM);


        // Custom animations
        for (ObjectMap<String, Object> animation : description.getAnimations()){
            animController.register(
                    (String)animation.get("name", "null"),
                    (String)animation.get("atlasName", "null"),
                    (float)animation.get("dur", 0.1f),
                    (boolean)animation.get("loop", true)
            );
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
    public TextureRegion getFrame(float deltaTime){
        return animController.getFrame(deltaTime);
    }

    public float getRenderWidth(){return renderWidth;}
    public float getRenderHeight(){return renderHeight;}

    public boolean isFlipX(){return flipX;}
    public float getAlpha(){return alpha;}


    // Roles
    public boolean isKiller() {return description.isKiller();}
    public boolean isSurvival() {return description.isSurvival();}
    public boolean isProtector() {return description.isProtector();}


    // Game logic
    public boolean isPlayerLost(){return currentState == CharacterState.DEAD;}
    public CharacterState getCurrentState(){ return currentState;}


    // Attributes
    public float getHealthTimer(){return nearDeathTimer;}

    public float getHealthMax(){return healthMax;}
    public float getHealth() {return health;}


    public float getStamina() {return stamina;}
    public float getMaxStamina(){return staminaMax;}
    public float getStaminaTimer(){return staminaTimer;}

    public float getSpeed(){return currentSpeed;}


    // Physic
    public void setPosition(Vector2 pos){hitbox.setPosition(pos.x, pos.y);}
    public Vector2 getPosition() {return new Vector2(hitbox.x, hitbox.y);}

    public Rectangle getHitbox() {return hitbox;}
    public Vector2 getVelocity() {return velocity;}


    @Override
    public String toString(){
        return "<Character: " + description + ">";
    }
}

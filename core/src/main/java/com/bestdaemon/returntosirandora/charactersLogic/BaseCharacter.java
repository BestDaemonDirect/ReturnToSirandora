package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.bestdaemon.returntosirandora.abilityLogic.AbilityManager;
import com.bestdaemon.returntosirandora.characters.content.CharacterAbilities;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.graphics.animations.AnimationController;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.UPath;

// Если здоровья меньше 35% - LOW_HEALTH
// Если здоровья 0 - ALMOST_DEAD
// Если ALMOST_DEAD и посчитали 5 секунд и игрок не востановил здоровье - DEAD
// Есть кнопка выхода в меню или кнопка слежение - GHOST

// LOW_HEALTH = 45% процентов движется медленнее
// ALMOST_DEAD = 95% процентов движется медленее
// DEAD - не движется
// GHOST - обычное состояние игрока и проход сквозь стены

public class BaseCharacter {
    public static enum CharacterState {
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
    private String animState = "idle";

    // Can animation work with his basic animation condition?
    protected boolean isBasicCondition = true;

    
    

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
        TextureAtlas mainAtlas = UAssets.get(UPath.images(description.getAtlasPath()), TextureAtlas.class);
        animController = new AnimationController(mainAtlas);

        animController.register("idle", "chrIdle");
        animController.register("walk", "chrWalk");
        animController.register("run", "chrRun");
        animController.register("stun", "chrStun");

        // Soon...
        //animController.register("idleLH", "chrIdleLH");
        //animController.register("walkLH", "chrWalkLH");
        //animController.register("idleND", "chrIdleND");
        //animController.register("walkND", "chrWalkND");
        //animController.register("dead", "chrDead", false);

    }



    public void setAnim(String anim){
        setAnim(anim, true);
    }

    public void setAnim(String anim, boolean basicCondition){
        isBasicCondition = basicCondition;
        animState = anim;
    }

    // For render
    public TextureRegion getFrame(float deltaTime){return animController.getFrame(deltaTime, animState);}

    public float getRenderWidth(){return renderWidth;}
    public float getRenderHeight(){return renderHeight;}

    public boolean isFlipX(){return flipX;}
    public float getAlpha(){return alpha;}


    // Roles
    public boolean isKiller() {return description.isKiller();}
    public boolean isSurvival() {return description.isSurvival();}
    public boolean isProtector() {return description.isProtector();}


    // Attributes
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

}

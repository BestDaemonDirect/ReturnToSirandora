package com.bestdaemon.returntosirandora.charactersLogic;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ObjectSet;


import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.charactersLogic.effects.BaseEffect;
import com.bestdaemon.returntosirandora.charactersLogic.utils.CharacterListener;
import com.bestdaemon.returntosirandora.charactersLogic.utils.PerceptStats;
import com.bestdaemon.returntosirandora.world.entities.tiles.TileBlock;
import com.bestdaemon.returntosirandora.world.World;


public class Character extends BaseCharacter {
    // statics
    public static final float SAVE_ME_TIME = 5f;

    public static final float EXHAUSTED_PERCEPT = 0.35f;
    public static final float STAMINA_DELAY = 0.3f;
    public static final float SPEED_FOR_RUN = 160000f;
    public static final float SPEED_LIMIT = 1250f;
    public static final float SPEED_GAIN_RATE = 5f;

    public static final float SPEED_SPRINT = 1.4f;
    public static final float SPEED_LOW_HP = 0.55f;
    public static final float SPEED_NEAR_DEATH = 0.15f;

    public static final float CHASE_DISTANCE = 1500f;


    // Speed and stamina
    public final PerceptStats speedPercept = new PerceptStats();
    public final PerceptStats staminaRegenPercept = new PerceptStats();
    public final PerceptStats staminaDrainPercept = new PerceptStats();

    // World
    protected final World world;

    private final Array<TileBlock> nearbyStatics = new Array<>();
    protected int currentHash;
    protected int lastHash;

    // Effects
    protected final Array<BaseEffect> effects = new Array<>();

    // Tiles
    protected final ObjectSet<TileBlock> touchingTiles = new ObjectSet<>();
    protected final ObjectSet<TileBlock> preTouchingTiles = new ObjectSet<>();


    // Collision count
    protected final ObjectMap<String, Integer> collisionCount = new ObjectMap<>();

    // Listeners
    protected final Array<CharacterListener> characterListeners = new Array<>();


    // Attribute for purposes
    protected boolean isRunning;

    // Public effects
    public boolean isExhausted;
    public boolean isInfiniteStamina;
    public boolean isStunned;
    public boolean isNotZero;
    public boolean isGhost;

    // Main player
    protected boolean isMain;

    public Character(CharacterDescription character, World world){
        this(character, world, false);
    }

    public Character(CharacterDescription character, World world, boolean isMain) {
        super(character);

        this.isMain = isMain;

        this.nearDeathTimer = SAVE_ME_TIME;

        this.world = world;

        this.currentHash = world.getStaticHashId(hitbox.x, hitbox.y);
        this.lastHash = currentHash;

    }

    // World
    public World getWorld(){return world;}

    public Array<TileBlock> getNearbyStatics(){
        return nearbyStatics;
    }


    // Public getter
    public boolean isMain(){return isMain;}
    public boolean isMoving(){return velocity.len2() > 0.01f;}
    public boolean isRunning(){return isRunning;}


    // Collisions count
    public int plusTileType(String tileType){
        collisionCount.put(tileType, collisionCount.get(tileType, 0) + 1);
        return collisionCount.get(tileType);
    }

    public int minusTileType(String tileType){
        collisionCount.put(tileType, collisionCount.get(tileType, 0) - 1);
        return collisionCount.get(tileType);
    }


    // Listeners
    public void addListener(CharacterListener listener){
        characterListeners.add(listener);
    }



    // Effect
    public void addEffect(BaseEffect effect) {
        effects.add(effect);
        effect.onApply(this);

        for (CharacterListener listener : characterListeners){
            listener.onEffectAdded(effect);
        }
    }

    // ** control effects **
    protected void controlEffects(float deltaTime) {

        for (int i = effects.size - 1; i >= 0; i--) {

            BaseEffect effect = effects.get(i);

            effect.update(this, deltaTime);

            if (effect.isFinished()) {
                effect.onRemove(this);
                effects.removeIndex(i);
                for (CharacterListener listener : characterListeners){
                    listener.onEffectRemoved(effect);
                }
            }
        }
    }

    // ** control abilities
    protected void controlAbilities(float deltaTime){
        ability1.update(this, deltaTime);
        ability2.update(this, deltaTime);
    }

    

    // Regen and Drain stamina
    public void regenStamina(float deltaTime){
        if (staminaTimer < 0f) {
            float targetStaminaRegen = staminaRegen * staminaRegenPercept.getPercent();
            stamina += targetStaminaRegen * deltaTime;

            stamina = Math.min(stamina, staminaMax);

                
        } else {
            staminaTimer -= deltaTime;
        }
    }

    public void drainStamina(float deltaTime){
        float targetStaminaDrain = staminaDrain * staminaDrainPercept.getPercent();
        stamina -= targetStaminaDrain * deltaTime;

        if (stamina <= 0f) {
            stamina = 0f;
            staminaTimer = STAMINA_DELAY;
            isExhausted = true;
        } else {
            staminaTimer = STAMINA_DELAY;                
        }
    }





    // ** How to control stamina? **
    protected void controlStamina(float deltaTime){
        if (isInfiniteStamina) return;

        
        if (isRunning) {
            drainStamina(deltaTime);

        } else {
            regenStamina(deltaTime);
        }

        if (isExhausted && stamina >= staminaMax * EXHAUSTED_PERCEPT) {
            isExhausted = false;
        }
    }






    // ** Control health and character state **
    protected void controlHealth(float deltaTime){
        if (currentState == CharacterState.GHOST || currentState == CharacterState.DEAD) return;

        //
        if (health <= 0){
            currentState = CharacterState.ALMOST_DEAD;

            nearDeathTimer -= deltaTime;

            if (nearDeathTimer <= 0 ){
                currentState = CharacterState.DEAD;
            }

        // Just states
        } else if (health <= healthMax * 0.35f){
            currentState = CharacterState.LOW_HEALTH;
        } else {
            currentState = CharacterState.NORMAL;
        }

        // Clear timer
        if (currentState != CharacterState.ALMOST_DEAD){
            nearDeathTimer = SAVE_ME_TIME;
        }
    }





    // ** WASD - Moving **
    protected void controlMoving(float deltaTime) {
        // If character dead do nothing
        if (currentState == CharacterState.DEAD) {
            velocity.setZero();
            return;
        }


        // Can character run?
        boolean isInjured = currentState == CharacterState.ALMOST_DEAD || currentState == CharacterState.LOW_HEALTH;

        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) && !isInjured;
        isRunning = isShift && !isExhausted && isMoving();

        // How fast can character run?
        float targetSpeed = isRunning ? (speed * SPEED_SPRINT) : speed;

        float healthMultiplier = 1.0f;
        if (currentState == CharacterState.LOW_HEALTH) {
            healthMultiplier = SPEED_LOW_HP;
        } else if (currentState == CharacterState.ALMOST_DEAD) {
            healthMultiplier = SPEED_NEAR_DEATH;
        }

        targetSpeed *= healthMultiplier * speedPercept.getPercent();
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, SPEED_GAIN_RATE * deltaTime);
        currentSpeed = MathUtils.clamp(currentSpeed, 100, SPEED_LIMIT);

        // X direction
        boolean isLeft = Gdx.input.isKeyPressed(Input.Keys.A);
        boolean isRight = Gdx.input.isKeyPressed(Input.Keys.D);

        if ((isLeft && isRight) && !isStunned && !isNotZero){
            velocity.x = 0;

        } else if (isRight && !isStunned) {
            velocity.x = currentSpeed;
            isFlipX = !inversedFlipX;

        } else if (isLeft && !isStunned) {
            velocity.x = -currentSpeed;
            isFlipX = inversedFlipX;

        } else {
            if (!isNotZero){
                velocity.x = 0;
            }

        }

        // Y direction
        boolean isUp = Gdx.input.isKeyPressed(Input.Keys.W);
        boolean isDown = Gdx.input.isKeyPressed(Input.Keys.S);

        if ((isUp && isDown) && !isStunned && !isNotZero){
            velocity.y = 0;

        } else if (isUp && !isStunned) {
            velocity.y = currentSpeed;

        } else if (isDown && !isStunned) {
            velocity.y = -currentSpeed;
        } else {
            if (!isNotZero) {
                velocity.y = 0;
            }
        }


    }


    // Hash
    private void updateHash(){
        float x = hitbox.x;
        float y = hitbox.y;

        currentHash = world.getStaticHashId(x, y);

        if (currentHash != lastHash){
            lastHash = currentHash;

            nearbyStatics.clear();
            nearbyStatics.addAll(world.getNearbyStatic(x, y));
        }

    }




    // ** Moving by X & Y axis ** 
    protected void controlXY(float deltaTime){
        preTouchingTiles.clear();
        preTouchingTiles.addAll(touchingTiles);

        touchingTiles.clear();

        // Move character and collide with his tiles
        hitbox.x += velocity.x * deltaTime;
        hitbox.x = MathUtils.clamp(hitbox.x, 0, 6400 - hitbox.width);

        for (TileBlock tile : nearbyStatics){
            if (tile.collisionWithX(this)){
                touchingTiles.add(tile);
            }
        }
    
        hitbox.y += velocity.y * deltaTime;
        hitbox.y = MathUtils.clamp(hitbox.y, 0, 6400 - hitbox.height);

        for (TileBlock tile : nearbyStatics){
            if (tile.collisionWithY(this)){
                touchingTiles.add(tile);
            }
        }


        // Enter and Exit
        for (TileBlock tile : touchingTiles) {
            if (!preTouchingTiles.contains(tile))
                tile.enter(this);
        }

        for (TileBlock tile : preTouchingTiles){
            if (!touchingTiles.contains(tile))
                tile.exit(this);
        }

    }



    // ** Animation controller **
    protected void controlAnimation() {
        if (!isBasicCondition) return;

        // If dead play this
        if (currentState == CharacterState.DEAD) {
            setAnim("dead");
            return;
        }

        // Define prefix
        String prefix = switch (currentState) {
            case LOW_HEALTH -> "LH";
            case ALMOST_DEAD -> "ND";
            default -> "";
        };

        // Conditions
        if (isStunned) {
            setAnim("stun" + prefix);
        }
        else if (isMoving()) {
            if (velocity.len2() > SPEED_FOR_RUN && isRunning) {
                setAnim("run" + prefix);
            } else {
                setAnim("walk" + prefix);
            }
        }
        else {
            setAnim("idle" + prefix);
        }

    }


    // ** Main **
    public void update(float deltaTime) {

        updateHash();

        controlAbilities(deltaTime);
        controlEffects(deltaTime);

        controlHealth(deltaTime);
        controlMoving(deltaTime);
        controlStamina(deltaTime);

        controlXY(deltaTime);

        controlAnimation();

    }

}

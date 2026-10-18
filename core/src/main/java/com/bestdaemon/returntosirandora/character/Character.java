package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectSet;

import com.bestdaemon.returntosirandora.character.systems.PerceptStats;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.character.effects.BaseEffect;
import com.bestdaemon.returntosirandora.character.listeners.CharacterListener;


import com.bestdaemon.returntosirandora.world.entities.tiles.TileBlock;
import com.bestdaemon.returntosirandora.world.World;


public class Character extends BaseCharacter {
    // statics
    public static final float SPEED_FOR_RUN = 160000f;
    public static final float SPEED_MAX_LIMIT = 1250f;
    public static final float SPEED_MIN_LIMIT = 100f;
    public static final float SPEED_GAIN_RATE = 5f;

    public static final float SPEED_SPRINT = 1.4f;

    public static final float CHASE_DISTANCE = 1500f;


    // Speed
    public final PerceptStats speedPercept = new PerceptStats();

    // World
    protected final World world;

    protected final ObjectSet<String> touchingTiles = new ObjectSet<>();
    protected final ObjectSet<String> preTouchingTiles = new ObjectSet<>();

    private final Array<TileBlock> nearbyStatics = new Array<>();

    protected int currentHash;
    protected int lastHash;

    // Effects
    protected final Array<BaseEffect> effects = new Array<>();

    // Listeners
    protected final Array<CharacterListener> characterListeners = new Array<>();



    public Character(CharacterDescription character, World world) {
        super(character);

        this.world = world;

        this.currentHash = world.getStaticHashId(hitbox.x, hitbox.y);
        this.lastHash = currentHash;





    }

    // World
    public Array<TileBlock> getNearbyStatics(){
        return nearbyStatics;
    }



    // Listeners
    public void addListener(CharacterListener listener){
        characterListeners.add(listener);
    }

    public void removeListener(CharacterListener listener){
        characterListeners.removeValue(listener, true);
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





    // ** WASD - Moving **
    protected void controlMoving(float deltaTime) {

        // Can character run?
        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT) && !health.isInjured();

        isRunning = isShift && !stamina.isExhausted() && isMoving();

        // How fast can character run?
        float targetSpeed = isRunning ? (speed * SPEED_SPRINT) : speed;


        targetSpeed *= health.getSpeedPercept() * speedPercept.getPercent();
        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, SPEED_GAIN_RATE * deltaTime);
        currentSpeed = MathUtils.clamp(currentSpeed, SPEED_MIN_LIMIT, SPEED_MAX_LIMIT);


        // X direction
       if (Gdx.input.isKeyPressed(Input.Keys.D) && canMoving()) {
            velocity.x = currentSpeed;
            isFlipX = !inversedFlipX;

        } else if (Gdx.input.isKeyPressed(Input.Keys.A) && canMoving()) {
            velocity.x = -currentSpeed;
            isFlipX = inversedFlipX;

        } else {
            velocity.x = 0;

        }

        // Y direction
        if (Gdx.input.isKeyPressed(Input.Keys.W) && canMoving()) {
            velocity.y = currentSpeed;

        } else if (Gdx.input.isKeyPressed(Input.Keys.S) && canMoving()) {
            velocity.y = -currentSpeed;

        } else {
            velocity.y = 0;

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
            nearbyStatics.addAll(world.getNearbyStatic(x, y, 1));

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

        for (TileBlock tile : world.getCollisions()){
            tile.collisionWithX(this);
        }

        for (TileBlock tile : nearbyStatics){
            if (tile.collisionWithX(this)){
                touchingTiles.add(tile.getGroup());
            }
        }
    
        hitbox.y += velocity.y * deltaTime;
        hitbox.y = MathUtils.clamp(hitbox.y, 0, 6400 - hitbox.height);

        for (TileBlock tile : world.getCollisions()){
            tile.collisionWithY(this);
        }

        for (TileBlock tile : nearbyStatics){
            if (tile.collisionWithY(this)){
                touchingTiles.add(tile.getGroup());
            }
        }



        // Enter
        for (String tileName : touchingTiles) {
            if (!preTouchingTiles.contains(tileName)) {
                TileBlock tile = world.getTileDict().get(tileName);

                if (tile != null) {
                    tile.enter(this);
                }
            }
        }

        // Exit
        for (String tileName : preTouchingTiles) {
            if (!touchingTiles.contains(tileName)) {
                TileBlock tile = world.getTileDict().get(tileName);

                if (tile != null) {
                    tile.exit(this);
                }
            }
        }

    }



    // ** Animation controller **
    protected void controlAnimation() {
        if (!isBasicCondition) return;

        // If dead play this
        if (health.isDead()) {
            setAnim("dead");
            return;
        }

        // Define prefix
        String prefix = switch (getState()) {
            case LOW_HEALTH -> "LH";
            case NEAR_DEATH -> "ND";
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


    protected void test(){
        if (Gdx.input.isKeyJustPressed(Input.Keys.R)){
            health.damage(health.getHealthMax());
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.T)){
            health.heal(35f);
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.Y)){
            health.heal(health.getHealthMax());
        }
    }


    // ** Main **
    public void update(float deltaTime) {
        test();

        updateHash();

        controlAbilities(deltaTime);
        controlEffects(deltaTime);

        health.control(deltaTime);
        controlMoving(deltaTime);
        stamina.control(deltaTime, isRunning);

        controlXY(deltaTime);

        controlAnimation();

    }

}

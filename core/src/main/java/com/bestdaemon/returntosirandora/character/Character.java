package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectSet;

import com.bestdaemon.returntosirandora.character.systems.PerceptStats;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.listeners.CharacterListener;


import com.bestdaemon.returntosirandora.world.entities.tiles.TileBlock;
import com.bestdaemon.returntosirandora.world.World;


public class Character extends BaseCharacter {
    // statics
    public static final float SPEED_MAX_LIMIT = 1250f;
    public static final float SPEED_MIN_LIMIT = 100f;
    public static final float SPEED_GAIN_RATE = 5f;

    public static final float SPEED_SPRINT = 1.4f;


    // Speed
    public final PerceptStats speedPercept = new PerceptStats();

    // World
    protected final World world;

    protected final ObjectSet<String> touchingTiles = new ObjectSet<>();
    protected final ObjectSet<String> preTouchingTiles = new ObjectSet<>();

    private final Array<TileBlock> nearbyStatics = new Array<>();

    protected int currentHash = 1;
    protected int lastHash = 0;

    // Effects
    protected final Array<Effect> effects = new Array<>();

    // Listeners
    protected final Array<CharacterListener> characterListeners = new Array<>();


    public Character(CharacterDescription character, World world) {
        super(character);

        this.world = world;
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
    public void addEffect(Effect effect) {
        effects.add(effect);
        effect.onApply(this);

        for (CharacterListener listener : characterListeners){
            listener.onEffectAdded(effect);
        }
    }

    // ** control effects **
    protected void controlEffects(float deltaTime) {

        for (int i = effects.size - 1; i >= 0; i--) {

            Effect effect = effects.get(i);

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

        isSprint = isShift && !stamina.isExhausted() && isMoving();

        // How fast can character run?
        float targetSpeed = isSprint ? (speed * SPEED_SPRINT) : speed;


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
        // State collision
        preTouchingTiles.clear();
        preTouchingTiles.addAll(touchingTiles);

        touchingTiles.clear();


        // Move character and collide with his rects and tiles
        hitbox.x += velocity.x * deltaTime;
        hitbox.x = MathUtils.clamp(hitbox.x, 0, 6400 - hitbox.width);

        for (Rectangle rect : world.getRects()){
            if (isGhost) break;

            if (rect.overlaps(hitbox)) {
                if (velocity.x > 0) {
                    hitbox.x = rect.x - hitbox.width;
                } else if (velocity.x < 0) {
                    hitbox.x = rect.x + rect.width;
                }

                velocity.x = 0;
            }
        }

        for (TileBlock tile : nearbyStatics){
            if (tile.collideWithX(this)){
                touchingTiles.add(tile.getGroup());
            }
        }

        hitbox.y += velocity.y * deltaTime;
        hitbox.y = MathUtils.clamp(hitbox.y, 0, 6400 - hitbox.height);

        for (Rectangle rect : world.getRects()){
            if (isGhost) break;

            if (rect.overlaps(hitbox)) {
                if (velocity.y > 0) {
                    hitbox.y = rect.y - hitbox.height;
                } else if (velocity.y < 0) {
                    hitbox.y = rect.y + rect.height;
                }
                velocity.y = 0;
            }
        }

        for (TileBlock tile : nearbyStatics){
            if (tile.collideWithY(this)){
                touchingTiles.add(tile.getGroup());
            }
        }




        // Enter - Collide
        for (String tileName : touchingTiles) {
            TileBlock tile = world.getTileDict().get(tileName);

            if (tile == null) continue;

            tile.collideWithMe(this, deltaTime);

            if (!preTouchingTiles.contains(tileName)) {
                tile.enter(this);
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

        // Stun
        if (isStunned){
            setAnim("stun");
            return;
        }

        // Define prefix
        String prefix = switch (getState()) {
            case LOW_HEALTH -> "LH";
            case NEAR_DEATH -> "ND";
            default -> "";
        };


        // Conditions
        if (isMoving()) {

            if (isReallyRunning()) {
                setAnim("run" + prefix);
            } else {
                setAnim("walk" + prefix);
            }
        } else {
            setAnim("idle" + prefix);
        }

    }


    // ** Main **
    public void update(float deltaTime) {
        updateHash();

        controlAbilities(deltaTime);
        controlEffects(deltaTime);

        health.control(deltaTime);
        controlMoving(deltaTime);
        stamina.control(deltaTime, isSprint);

        controlXY(deltaTime);

        controlAnimation();

    }

}

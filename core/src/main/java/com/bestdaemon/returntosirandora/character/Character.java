package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectSet;

import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.listeners.CharacterListener;
import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.SpeedSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.world.World;
import com.bestdaemon.returntosirandora.entities.Entity;
import com.bestdaemon.returntosirandora.entities.tiles.TileBlock;

import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.GameObjectInstance;


public class Character extends Entity {
    // Meta
    protected final CharacterDescription description;

    // EntityRef
    protected EntityRef entityRef;
    protected EntityRef animationRef;
    protected GameObjectInstance instance;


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
    protected final Ability ability1;
    protected final Ability ability2;

    // World
    protected World world;

    // Animation
    protected boolean ignoreAnim = false;
    protected String currentAnim;

    // Tiles
    protected final ObjectSet<String> touchingTiles = new ObjectSet<>();
    protected final ObjectSet<String> preTouchingTiles = new ObjectSet<>();

    private final Array<TileBlock> nearbyTiles = new Array<>();

    protected int currentHash = 1;
    protected int lastHash = 0;

    // Effects
    protected final Array<Effect> effects = new Array<>();

    // Listeners
    protected final Array<CharacterListener> characterListeners = new Array<>();


    public Character(CharacterDescription description, World world) {
        this.world = world;
        this.description = description;

        instance = world.api.gameObjects().spawn("will", 0, 0);
        entityRef = instance.root();
        animationRef = instance.requireMember("playerAnimation");

        // Component Speed
        speed = new SpeedSystem(description.getSpeed());

        // Component Stamina
        stamina = new StaminaSystem(
                description.getStamina(),
                description.getStaminaDrain(),
                description.getStaminaRegen());

        // Component Health
        health = new HealthSystem(description.getHealth());


        // Render
        inversedFlipX = description.getInversedFlipX();
        isFlipY = description.getInversedFlipY();

        // Ability
        ability1 = Ability.createAbility(description.ability1(), description.abilityClass1());
        ability2 = Ability.createAbility(description.ability2(), description.abilityClass2());

        // Physic
        velocity = new Vector2();
        hitbox = new Rectangle(0, 0, 16, 16);

    }

    // Animation
    public void setAnim(String animName){
        setAnim(animName, false);
    }

    public void setAnim(String animName, boolean ignoreAnim){
        this.ignoreAnim = ignoreAnim;
        if (animName.equals(currentAnim)) return;

        currentAnim = animName;
        animationRef.animation().play(animName, "default");
    }


    // Description
    public CharacterDescription description(){
        return description;
    }

    // Abilities
    public Ability ability1(){
        return ability1;
    }
    public Ability ability2(){
        return ability2;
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


    public boolean isMoving(){return velocity.len2() >= 0.05f;}
    public boolean isReallyRunning(){
        return velocity.len2() >= 160000f && isSprint;
    }
    public boolean canMoving(){
        return !health.isDead() && !isStunned;
    }
    public boolean isSprint(){
        return isSprint;
    }



    // Listeners
    public void addListener(CharacterListener listener){
        characterListeners.add(listener);
    }
    public void removeListener(CharacterListener listener){
        characterListeners.removeValue(listener, true);
    }



    // Effects
    public void addEffect(Effect effect) {
        effects.add(effect);
        effect.onApply(this);

        for (CharacterListener listener : characterListeners){
            listener.onEffectAdded(effect);
        }
    }

    public void removeEffect(Effect effect){
        effects.removeValue(effect, true);
        effect.onRemove(this);

        for (CharacterListener listener : characterListeners){
            listener.onEffectRemoved(effect);
        }

    }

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

    protected void controlAbilities(float deltaTime){
        ability1.update(this, deltaTime);
        ability2.update(this, deltaTime);
    }


    protected void controlMoving(float deltaTime) {

        boolean isShift = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT);


        isSprint = isShift && !stamina.isExhausted() && !health.isInjured() && isMoving();

        float currentSpeed = speed.control(deltaTime, isSprint, health.getSpeedPercept());


        if (Gdx.input.isKeyPressed(Input.Keys.D) && canMoving()) {
            velocity.x = currentSpeed;
            isFlipX = !inversedFlipX;

        } else if (Gdx.input.isKeyPressed(Input.Keys.A) && canMoving()) {
            velocity.x = -currentSpeed;
            isFlipX = inversedFlipX;

        } else {
            velocity.x = 0;

        }


        if (Gdx.input.isKeyPressed(Input.Keys.W) && canMoving()) {
            velocity.y = currentSpeed;

        } else if (Gdx.input.isKeyPressed(Input.Keys.S) && canMoving()) {
            velocity.y = -currentSpeed;

        } else {
            velocity.y = 0;

        }
    }

    protected void controlLimitMovement(){
        if (hitbox.x <= world.minX() && velocity.x < 0)
            velocity.x = 0;

        if (hitbox.x >= world.maxX() && velocity.x > 0)
            velocity.x = 0;

        if (hitbox.y <= world.minY() && velocity.y < 0)
            velocity.y = 0;

        if (hitbox.y >= world.maxY() && velocity.y > 0)
            velocity.y = 0;
    }


    protected void controlHash(){
        float x = hitbox.x;
        float y = hitbox.y;

        currentHash = world.getStaticHashId(x, y);

        if (currentHash != lastHash){
            lastHash = currentHash;

            nearbyTiles.clear();
            nearbyTiles.addAll(world.getNearbyStatic(x, y, 1));

        }

    }




    // ** Moving by X & Y axis **
    protected void controlXY(float deltaTime){
        preTouchingTiles.clear();
        preTouchingTiles.addAll(touchingTiles);
        touchingTiles.clear();

        controlLimitMovement();

        hitbox.x += velocity.x * deltaTime;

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

        for (TileBlock tile : nearbyTiles){
            if (tile.collideWithX(this)){
                touchingTiles.add(tile.getGroup());
            }
        }

        hitbox.y += velocity.y * deltaTime;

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

        for (TileBlock tile : nearbyTiles){
            if (tile.collideWithY(this)){
                touchingTiles.add(tile.getGroup());
            }
        }



        for (String tileName : touchingTiles) {
            TileBlock tile = world.getTileDict().get(tileName);

            if (tile == null) continue;

            tile.collideWithMe(this, deltaTime);

            if (!preTouchingTiles.contains(tileName)) {
                tile.enter(this);
            }

        }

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
        if (ignoreAnim) return;

        if (health.isDead()) {
            setAnim("chrDead");
            return;
        }

        if (isStunned){
            setAnim("chrStun");
            return;
        }

        // Define prefix
        String prefix = health.isInjured() ? "LH" : "";

        if (isMoving()) {
            if (isReallyRunning()) {
                setAnim("chrRun" + prefix);
            } else {
                setAnim("chrWalk" + prefix);
            }
        } else {
            setAnim("chrIdle" + prefix);
        }

    }

    protected void controlEntity(){
        entityRef.transform().setPosition(hitbox.x, hitbox.y);

        float scaleX = Math.abs(animationRef.transform().scaleX());
        float scaleY = Math.abs(animationRef.transform().scaleY());

        animationRef.transform().setScaleX(isFlipX ? -scaleX : scaleX);
        animationRef.transform().setScaleY(isFlipY ? -scaleY : scaleY);

    }


    // ** Main **
    public void update(float deltaTime) {
        controlHash();

        controlAbilities(deltaTime);
        controlEffects(deltaTime);

        health.control(deltaTime);
        controlMoving(deltaTime);
        stamina.control(deltaTime, isSprint);

        controlXY(deltaTime);

        controlAnimation();
        controlEntity();

    }

}

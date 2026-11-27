package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectSet;

import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.SpeedSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.entities.CollisionCategory;
import com.bestdaemon.returntosirandora.entities.Entity;
import com.bestdaemon.returntosirandora.interfaces.Listenable;


import com.bestdaemon.returntosirandora.world.WorldContract;
import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.GameObjectInstance;


public class Character extends Entity implements Listenable<Character.CharacterListener>, CharacterContract {
    public static class CharacterListener {
        public void onEffectAdded(CharacterContract character, Effect effect){}
        public void onEffectUpdate(CharacterContract character, Effect effect, float deltaTime){}
        public void onEffectRemoved(CharacterContract character, Effect effect){}
    }


    // Meta
    protected final CharacterDescription description;

    // Animation and physic
    protected boolean ignoreAnim = false;
    protected String currentAnim;

    protected EntityRef animationRef;
    protected Body playerBody;

    protected Vector2 velocity = new Vector2();

    // Health
    protected final HealthSystem health;

    // Speed
    protected final SpeedSystem speed;
    protected boolean isSprint;

    // Stamina
    protected final StaminaSystem stamina;
    protected float sprintHold;

    // Ghost and stun
    protected boolean isStunned;
    protected boolean isGhost;

    // Is main player
    protected boolean isMain;

    // Sprite attr
    protected boolean inversedFlipX;

    // Abilities
    protected final Ability ability1;
    protected final Ability ability2;

    // World
    protected WorldContract world;

    // Effects
    protected final Array<Effect> effects = new Array<>();
    protected final ObjectSet<String> effectFilters = new ObjectSet<>();

    // Listeners
    protected final Array<CharacterListener> characterListeners = new Array<>();

    public Character(CharacterDescription description, WorldContract world){
        this(description, world, false);
    }


    public Character(CharacterDescription description, WorldContract world, boolean isMain) {
        this.isMain = isMain;
        this.world = world;
        this.description = description;

        // Physic body
        GameObjectInstance instance = world.api().gameObjects().spawn("will", 0, 0, 1);

        EntityRef root = instance.root();

        animationRef = instance.requireMember("playerAnimation");
        playerBody = world.api().physics().body(root);


        // Components
        speed = new SpeedSystem(description.getSpeed());

        stamina = new StaminaSystem(description.getStamina(),
                description.getStaminaDrain(), description.getStaminaRegen());

        health = new HealthSystem(description.getHealth());


        // Render
        inversedFlipX = description.getInversedFlipX();
        isFlipX = inversedFlipX;
        isFlipY = description.getInversedFlipY();

        // Ability
        ability1 = Ability.createAbility(description.ability1(), description.abilityClass1());
        ability2 = Ability.createAbility(description.ability2(), description.abilityClass2());

    }

    // Physics (Override)
    @Override
    public Vector2 getPosition(){
        return playerBody.getPosition().cpy().scl(world.ppm());
    }

    @Override
    public void setPosition(Vector2 position){
        playerBody.setTransform(position.x / world.ppm(), position.y / world.ppm(), playerBody.getAngle());
    }

    @Override
    public float getX(){
        return playerBody.getPosition().x * world.ppm();
    }

    @Override
    public float getY(){
        return playerBody.getPosition().y * world.ppm();
    }


    // Animation
    @Override
    public void setAnim(String animName){
        setAnim(animName, false);
    }

    @Override
    public void setAnim(String animName, boolean ignoreAnim){
        this.ignoreAnim = ignoreAnim;
        if (animName.equals(currentAnim)) return;

        currentAnim = animName;
        animationRef.animation().play(animName, "default");
    }


    // Description
    @Override
    public CharacterDescription description(){
        return description;
    }

    // Abilities
    @Override
    public Ability ability1(){
        return ability1;
    }

    @Override
    public Ability ability2(){
        return ability2;
    }


    // Roles
    @Override
    public boolean isKiller() {
        return description.isKiller();
    }

    @Override
    public boolean isSurvival() {
        return description.isSurvival();
    }

    @Override
    public boolean isProtector() {
        return description.isProtector();
    }



    // Component
    @Override
    public HealthSystem getHealthSystem(){
        return health;
    }

    @Override
    public SpeedSystem getSpeedSystem(){
        return speed;
    }

    @Override
    public StaminaSystem getStaminaSystem(){
        return stamina;
    }


    // Attributes
    @Override
    public boolean isMain(){
        return isMain;
    }

    @Override
    public boolean isStunned(){
        return isStunned;
    }

    @Override
    public boolean isGhost(){
        return isGhost;
    }

    @Override
    public boolean isMoving() {
        return velocity.len2() > 0.05f;
    }

    @Override
    public boolean canMoving(){
        return !health.isDead() && !isStunned;
    }

    @Override
    public boolean isSprint(){
        return isSprint;
    }

    @Override
    public void setStun(boolean isStunned){
        this.isStunned = isStunned;
    }

    @Override
    public void setGhost(boolean isGhost){
        this.isGhost = isGhost;

        Fixture fixture = playerBody.getFixtureList().first();
        Filter filter = fixture.getFilterData();

        if (isGhost){
            filter.maskBits = CollisionCategory.GHOST;
        } else {
            filter.maskBits = CollisionCategory.WALL;
        }

        fixture.setFilterData(filter);
    }




    // Listeners
    @Override
    public void addListener(CharacterListener listener){
        characterListeners.add(listener);
    }

    @Override
    public void removeListener(CharacterListener listener){
        characterListeners.removeValue(listener, true);
    }



    // Effects
    @Override
    public void addEffect(Effect effectItem){
        String group = effectItem.group();

        effectFilters.add(group);

        for (int i = effects.size - 1; i >= 0; i--){
            Effect effect = effects.get(i);

            if (!effect.group().equals(group)) {
                continue;
            }

            if (effect.priority() >= effectItem.priority()){
                return;
            }

            effects.removeIndex(i);

            for (CharacterListener listener : characterListeners){
                listener.onEffectRemoved(this, effect);
            }
        }

        effects.add(effectItem);

        effectItem.onApply(this);

        for (CharacterListener listener : characterListeners){
            listener.onEffectAdded(this, effectItem);
        }
    }



    protected void controlEffects(float deltaTime) {
        for (int i = effects.size - 1; i >= 0; i--) {

            Effect effect = effects.get(i);

            effect.update(this, deltaTime);

            for (CharacterListener listener : characterListeners){
                listener.onEffectUpdate(this, effect, deltaTime);
            }

            if (effect.isFinished()) {
                effect.onRemove(this);

                effectFilters.remove(effect.group());
                effects.removeIndex(i);

                for (CharacterListener listener : characterListeners){
                    listener.onEffectRemoved(this, effect);
                }
            }
        }
    }





    protected boolean pushingIntoWall(float dirX, float dirY) {
        Array<Contact> contacts = playerBody.getWorld().getContactList();

        for (int i = 0; i < contacts.size; i++) {
            Contact c = contacts.get(i);

            if (!c.isTouching()) continue;
            if (c.getFixtureA().isSensor() || c.getFixtureB().isSensor()) continue;

            Vector2 n = c.getWorldManifold().getNormal();
            float nx = n.x, ny = n.y;

            if (c.getFixtureB().getBody() == playerBody) {
                nx = -nx;
                ny = -ny;
            }

            if (dirX * nx + dirY * ny > 0.9f) return true;
        }
        return false;
    }



    protected void controlMovement(float deltaTime) {
        // Movement
        velocity.setZero();

        if (canMoving()){
            if (Gdx.input.isKeyPressed(Input.Keys.A)){
                velocity.x -= 1;
                isFlipX = !inversedFlipX;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.D)){
                velocity.x += 1;
                isFlipX = inversedFlipX;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.W)){
                velocity.y += 1;
            }

            if (Gdx.input.isKeyPressed(Input.Keys.S)){
                velocity.y -= 1;
            }
        }
    }


    protected void controlPlayer(float deltaTime){
        boolean hasInput = velocity.len2() > 0;

        velocity.nor();

        boolean wantsSprint = Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT)
                && hasInput
                && !pushingIntoWall(velocity.x, velocity.y)
                && !stamina.isExhausted()
                && !health.isInjured();

        if (wantsSprint) {
            sprintHold += deltaTime;
        } else {
            sprintHold = 0;
        }

        isSprint = sprintHold >= 0.15f;

        float currentSpeed = speed.control(deltaTime, isSprint, health.getSpeedPercept());

        velocity.scl(currentSpeed);
        playerBody.setLinearVelocity(velocity.x / world.ppm(), velocity.y / world.ppm());


        // flip
        animationRef.sprite().setFlip(isFlipX, isFlipY);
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
        String prefix = health.isInjured() ? ":Low" : "";

        if (isMoving()) {
            if (isSprint) {
                setAnim("chrRun" + prefix);
            } else {
                setAnim("chrWalk" + prefix);
            }
        } else {
            setAnim("chrIdle" + prefix);
        }

    }



    // ** Main **
    public void update(float deltaTime) {
        ability1.update(this, deltaTime);
        ability2.update(this, deltaTime);

        controlEffects(deltaTime);

        controlMovement(deltaTime);
        controlPlayer(deltaTime);

        health.control(deltaTime);
        stamina.control(deltaTime, isSprint);

        controlAnimation();

    }

}

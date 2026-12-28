package com.bestdaemon.returntosirandora.character;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectSet;

import com.bestdaemon.returntosirandora.character.ability.AbilityManager;
import com.bestdaemon.returntosirandora.character.combat.CombatSystem;
import com.bestdaemon.returntosirandora.character.effects.Effect;
import com.bestdaemon.returntosirandora.character.systems.HealthSystem;
import com.bestdaemon.returntosirandora.character.systems.PercentSystem;
import com.bestdaemon.returntosirandora.character.systems.StaminaSystem;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.entities.CollisionCategory;
import com.bestdaemon.returntosirandora.entities.Entity;
import com.bestdaemon.returntosirandora.game.config.CharacterOptions;
import com.bestdaemon.returntosirandora.graphics.CharacterView;
import com.bestdaemon.returntosirandora.interfaces.Listenable;
import com.bestdaemon.returntosirandora.world.WorldContract;


import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.GameObjectInstance;


public class Character extends Entity implements Listenable<Character.CharacterListener>, CharacterContract {
    public interface CharacterListener {
        void onEffectAdded(CharacterContract character, Effect effect);
        void onEffectUpdate(CharacterContract character, Effect effect, float deltaTime);
        void onEffectRemoved(CharacterContract character, Effect effect);

        class Adapter implements CharacterListener {
            @Override public void onEffectAdded(CharacterContract c, Effect e) {}
            @Override public void onEffectUpdate(CharacterContract c, Effect e, float dt) {}
            @Override public void onEffectRemoved(CharacterContract c, Effect e) {}
        }
    }

    // Meta
    protected final CharacterDescription description;

    // Animation and physic
    protected GameObjectInstance goInstance;
    protected CharacterView characterView;
    protected Body playerBody;

    // Health
    protected final HealthSystem health;

    // Combat
    protected final CombatSystem combat;

    // Speed
    private final PercentSystem speedMod = new PercentSystem();
    private final float speed;
    private float currentSpeed;
    protected boolean isSprint;

    // Stamina
    protected final StaminaSystem stamina;
    private boolean wantsSprint;

    // Properties
    protected boolean wantsMoving = true;
    protected boolean isStunned;
    protected boolean isGhost;
    protected boolean isMain;


    // Abilities
    protected final AbilityManager ablManager;

    // World
    protected WorldContract world;

    // Effects
    private final Array<Effect> effects = new Array<>();
    private final ObjectSet<String> effectFilters = new ObjectSet<>();

    // Listeners
    private final Array<CharacterListener> characterListeners = new Array<>();

    public Character(CharacterDescription description, WorldContract world){
        this(description, world, false);
    }


    public Character(CharacterDescription description, WorldContract world, boolean isMain) {
        this.isMain = isMain;
        this.world = world;
        this.description = description;

        // Components
        speed = description.getSpeed();

        stamina = new StaminaSystem(
                description.getStamina(),
                description.getStaminaDrain(),
                description.getStaminaRegen()
        );

        health = new HealthSystem(description.getHealth());
        combat = new CombatSystem(this);

        ablManager = new AbilityManager(this);



        // Physic body
        String pixSprId = "basic-chr";

        if (description.exists()){
            pixSprId = description.getId();
        }

       goInstance = world
                .api()
                .gameObjects()
                .spawn(pixSprId, 0, 0, world.description().activeLayer());

        EntityRef root = goInstance.root();

        characterView = new CharacterView(goInstance.requireMember("playerAnimation"), this, pixSprId);
        playerBody = world.api().physics().body(root);

    }

    @Override
    public Body body() {
        return playerBody;
    }

    @Override
    public CharacterView view() {
        return characterView;
    }

    @Override
    public WorldContract world() {
        return world;
    }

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




    // Description
    @Override
    public CharacterDescription description(){
        return description;
    }

    // Abilities
    public AbilityManager abilityManager(){
        return ablManager;
    }



    // Systems
    @Override
    public HealthSystem getHealthSystem(){
        return health;
    }

    public CombatSystem getCombatSystem(){
        return combat;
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
        return !health.isDead() && !isStunned && wantsMoving;
    }

    @Override
    public void wantsMoving(boolean wantsMoving) {
        this.wantsMoving = wantsMoving;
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
            filter.maskBits = CollisionCategory.ZONE;
        } else {
            filter.maskBits = CollisionCategory.WALL | CollisionCategory.ZONE | CollisionCategory.RAGDOLL;
        }

        fixture.setFilterData(filter);
    }

    @Override
    public PercentSystem speedMod(){
        return speedMod;
    }

    @Override
    public float speed(){
        return speed;
    }

    @Override
    public float currentSpeed(){
        return currentSpeed;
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

    // Movement
    protected void stop() {
        velocity.setZero();
    }

    protected void move(float x, float y) {
        velocity.set(x, y);
    }

    protected void sprint(boolean isShift) {
        wantsSprint = isShift;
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



    private void controlEffects(float deltaTime) {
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




    protected void controlMovement(float deltaTime) {
        float x = 0, y = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.A)){
            x -= 1;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.D)){
            x += 1;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.W)){
            y += 1;
        }

        if (Gdx.input.isKeyPressed(Input.Keys.S)){
            y -= 1;
        }

        move(x, y);
        sprint(Gdx.input.isKeyPressed(Input.Keys.SHIFT_LEFT));

    }


    private void controlPlayer(float deltaTime){
        velocity.nor();

        isSprint = wantsSprint && isMoving() && !stamina.isExhausted();

        float targetSpeed = isSprint ? (speed * CharacterOptions.instance.sprint_multiplier) : speed;

        targetSpeed *= speedMod.getPercent();
        targetSpeed *= health.getSpeedPercept();

        currentSpeed = MathUtils.lerp(currentSpeed, targetSpeed, deltaTime * 3.5f);
        currentSpeed = MathUtils.clamp(currentSpeed,
                CharacterOptions.instance.min_speed_limit,
                CharacterOptions.instance.max_speed_limit);

        velocity.scl(currentSpeed);
        playerBody.setLinearVelocity(velocity.x / world.ppm(), velocity.y / world.ppm());


        combat.control(deltaTime);
        health.control(deltaTime);

        stamina.control(deltaTime);
        stamina.setRunning(isSprint);

        characterView.update();
    }


    public void update(float deltaTime) {
        ablManager.update(deltaTime);

        controlEffects(deltaTime);


        stop();
        if (canMoving()){
            controlMovement(deltaTime);
        }

        controlPlayer(deltaTime);
    }

    public void dispose(){
        goInstance.despawn();
    }

}

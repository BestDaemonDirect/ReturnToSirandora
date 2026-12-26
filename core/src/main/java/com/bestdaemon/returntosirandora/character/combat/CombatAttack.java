package com.bestdaemon.returntosirandora.character.combat;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.*;
import com.badlogic.gdx.utils.Pool;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.world.WorldContract;

public abstract class CombatAttack implements Pool.Poolable {
    public enum Kind {
        MOVING,
        ATTACHED
    }

    protected WorldContract world;
    protected CharacterContract owner;
    protected Kind kind;
    protected Vector2 dir;
    protected float speed;
    protected float lifeTime;


    protected Body body;
    protected float ageTimer;
    private boolean dead;

    protected CombatAttack(CharacterContract owner, Vector2 dir, float lifeTime) {
        this(owner, dir, 0f, lifeTime);
    }

    protected CombatAttack(CharacterContract owner, Vector2 dir, float speed, float lifeTime) {
        this.world = owner.world();
        this.owner = owner;
        this.dir = new Vector2(dir).nor();
        this.kind = speed == 0 ? Kind.ATTACHED : Kind.MOVING;
        this.speed = speed / world.ppm();
        this.lifeTime = lifeTime;
    }

    abstract protected Shape createShape();
    abstract protected boolean canHit(CharacterContract c);

    protected void onSpawn() {}
    protected void onUpdate(float delta) {}
    protected void onHit(CharacterContract target){}
    protected void onWallHit() {}
    protected void onExpire() {}
    protected void onDestroy() {}

    protected Vector2 center() {
        return owner.body().getWorldCenter();
    }

    protected boolean isOwner(CharacterContract c){
        return c == owner;
    }

    public final void spawn() {
        BodyDef def = new BodyDef();
        def.type = BodyDef.BodyType.KinematicBody;
        def.bullet = true;
        def.fixedRotation = true;
        def.gravityScale = 0f;
        def.position.set(center());
        def.angle = dir.angleRad();
        body = world.physics().createBody(def);

        Shape shape = createShape();
        FixtureDef fd = new FixtureDef();
        fd.shape = shape;
        fd.isSensor = true;
        body.createFixture(fd).setUserData(this);
        shape.dispose();

        if (kind == Kind.MOVING) {
            body.setLinearVelocity(new Vector2(dir).scl(speed));
        }
        onSpawn();
    }

    public final void update(float delta) {
        if (dead){
            return;
        }

        ageTimer += delta;

        if (kind == Kind.ATTACHED) {
            body.setTransform(center(), dir.angleRad());
        }

        onUpdate(delta);

        if (ageTimer >= lifeTime) {
            onExpire();
            kill();
        }
    }

    public final void contactCharacter(CharacterContract c) {
        if (dead || !canHit(c)){
            return;
        }
        onHit(c);
    }

    public final void contactWall() {
        if (!dead){
            if (kind == Kind.MOVING) kill();
            onWallHit();
        }
    }

    public final void kill() { dead = true; }
    public final boolean isDead() { return dead; }

    @Override
    public void reset() {
        onDestroy();

        if (body != null) {
            world.physics().destroyBody(body);
            body = null;
        }
    }


}

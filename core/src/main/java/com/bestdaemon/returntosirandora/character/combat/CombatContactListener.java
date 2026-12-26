package com.bestdaemon.returntosirandora.character.combat;

import com.badlogic.gdx.physics.box2d.*;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.world.WorldContract;

public class CombatContactListener implements ContactListener {
    private final WorldContract world;

    public CombatContactListener(WorldContract world) {
        this.world = world;
    }

    @Override
    public void beginContact(Contact c) {
        handle(c.getFixtureA(), c.getFixtureB());
        handle(c.getFixtureB(), c.getFixtureA());
    }

    private void handle(Fixture a, Fixture b) {
        if (!(a.getUserData() instanceof CombatAttack p)) return;
        if (b.getUserData() instanceof CombatAttack) return;

        CharacterContract ch = world.findCharacter(b.getBody());
        if (ch != null) {
            p.contactCharacter(ch);
        } else if (!b.isSensor()) {
            p.contactWall();
        }
    }

    @Override public void endContact(Contact c) {}
    @Override public void preSolve(Contact c, Manifold m) {}
    @Override public void postSolve(Contact c, ContactImpulse i) {}
}
package com.bestdaemon.rtsmods.character.combat;


import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Shape;
import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.combat.CombatAttack;
import com.bestdaemon.returntosirandora.character.combat.Shapes;

public class DreadMatrixCombat extends CombatAttack {
    public DreadMatrixCombat(CharacterContract owner, Vector2 dir){
        super(owner, dir, 0.3f);
    }

    @Override
    protected boolean canHit(CharacterContract c) {
        return !isOwner(c);
    }

    @Override
    protected void onSpawn() {

    }

    @Override
    protected void onUpdate(float delta) {

    }

    @Override
    protected void onExpire() {

    }

    @Override
    protected void onDestroy() {

    }

    @Override
    protected void onHit(CharacterContract target) {
        target.getHealthSystem().damage(1000);
    }

    @Override
    protected Shape createShape() {
        return Shapes.cone(world, 50f, 30f);
    }
}

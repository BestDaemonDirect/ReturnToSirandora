package com.bestdaemon.returntosirandora.graphics;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import games.pixscape.runtime.api.GameObjectInstance;

public class CharacterView extends EntityView {
    private final CharacterContract player;
    private boolean isLocked;

    public CharacterView(GameObjectInstance instance, CharacterContract player) {
        super(instance, player, "playerAnimation");
        this.player = player;
    }


    @Override
    public void play(String animName) {
        if (isLocked) {
            return;
        }
        super.play(animName);
    }

    public void playLocked(String animName) {
        isLocked = true;
        super.play(animName);
    }

    public void unlock() {
        isLocked = false;
    }

    public boolean isLocked() {
        return isLocked;
    }

    @Override
    public void update() {
        super.update();

        if (player.getHealthSystem().isDead()) {
            isLocked = false;
            play("chrDead");
            return;
        }

        if (player.isStunned()) {
            play("chrStun");
            return;
        }


        if (isLocked) {
            return;
        }

        String suffix = player.getHealthSystem().isInjured() ? ":Low" : "";

        String base;
        if (!player.isMoving()) {
            base = "chrIdle";
        } else if (player.isSprint()) {
            base = "chrRun";
        } else {
            base = "chrWalk";
        }

        play(base + suffix);
    }
}
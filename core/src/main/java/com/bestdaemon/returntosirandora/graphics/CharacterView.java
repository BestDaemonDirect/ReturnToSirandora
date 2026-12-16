package com.bestdaemon.returntosirandora.graphics;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import games.pixscape.runtime.api.EntityRef;

public class CharacterView extends EntityView {
    private final CharacterContract player;
    private boolean isLocked;

    private final String chrAnimId;

    public CharacterView(EntityRef entityRef, CharacterContract player, String chrAnimId) {
        super(entityRef, player);

        this.player = player;
        this.chrAnimId = chrAnimId;
    }


    @Override
    public void play(String animName) {
        if (isLocked) {
            return;
        }
        super.play(animName);
    }

    @Override
    public void play(String animName, String clipName, boolean isLoop){
        if (isLocked){
            return;
        }

        super.play(animName, clipName, isLoop);
    }



    public void playLocked(String animName) {
        isLocked = true;
        super.play(animName);
    }

    public void playLocked(String animName, String clipName, boolean isLoop){
        isLocked = true;
        super.play(animName, clipName, isLoop);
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
        String chrId = chrAnimId;

        if (player.getHealthSystem().isDead()) {
            isLocked = false;
            play(chrId + "-dead", EntityView.CLIP_NAME, false);
            return;
        }

        if (player.isStunned()) {
            play(chrId + "-stun");
            return;
        }


        if (isLocked) {
            return;
        }

        String suffix = player.getHealthSystem().isInjured() ? ":Low" : "";

        String base;
        if (!player.isMoving()) {
            base = chrId + "-idle";
        } else if (player.isSprint()) {
            base = chrId + "-run";
        } else {
            base = chrId + "-walk";
        }

        play(base + suffix);
    }
}
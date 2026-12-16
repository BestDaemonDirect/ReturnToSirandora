package com.bestdaemon.returntosirandora.graphics;

import com.bestdaemon.returntosirandora.entities.EntityContract;
import games.pixscape.runtime.api.EntityRef;

public class EntityView {
    public static final String CLIP_NAME = "default";

    protected boolean isFlipX;
    protected boolean isFlipY;

    private String currentAnim;

    protected final EntityRef animation;
    private final EntityContract entity;

    public EntityView(EntityRef entityRef, EntityContract entity){
        this.animation = entityRef;
        this.entity = entity;

    }

    public void play(String animName){
        play(animName, CLIP_NAME, true);
    }

    public void play(String animName, String clipName, boolean isLoop){
        if (!animation.animation().hasAnimation(animName, clipName) || animName.equals(currentAnim)){
            return;
        }

        currentAnim = animName;
        animation.animation().setLoop(isLoop);
        animation.animation().play(animName, clipName);
    }

    public void update(){
        if (entity.getVelocity().x < 0){
            isFlipX = true;
        } else if (entity.getVelocity().x > 0){
            isFlipX = false;
        }

        animation.sprite().setFlip(isFlipX, isFlipY);
    }


    public void setColor(float r, float g, float b, float a){
        animation.sprite().setTint(r, g, b, a);
    }

    public void setFlipX(boolean flipX){
        setFlip(flipX, isFlipY);
    }

    public void setFlipY(boolean flipY){
        setFlip(isFlipX, flipY);
    }

    public void setFlip(boolean flipX, boolean flipY){
        this.isFlipX = flipX;
        this.isFlipY = flipY;
        animation.sprite().setFlip(flipX, flipY);
    }
}

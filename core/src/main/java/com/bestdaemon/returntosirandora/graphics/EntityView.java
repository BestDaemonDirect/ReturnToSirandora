package com.bestdaemon.returntosirandora.graphics;

import com.bestdaemon.returntosirandora.entities.EntityContract;
import games.pixscape.runtime.api.AnimationFacade;
import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.GameObjectInstance;

public class EntityView {
    private boolean isFlipX;
    private boolean isFlipY;

    private String currentAnim;

    private final EntityRef animation;
    private final EntityContract entity;

    public EntityView(GameObjectInstance instance, EntityContract entity, String nameTag){
        animation = instance.requireMember(nameTag);
        this.entity = entity;

    }

    public void play(String animName){
        if (animName.equals(currentAnim)){
            return;
        }

        currentAnim = animName;
        animation.animation().play(animName, "default");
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

package com.bestdaemon.returntosirandora.graphics.animations;



import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;


public class AnimationController2D {
    private final ObjectMap<String, Animation<TextureRegion>> animations = new ObjectMap<>();
    private final TextureAtlas animAtlas;
    private float animTimer;

    private Animation<TextureRegion> currentAnim;

    private String curState;
    private String lastState;

    public AnimationController2D(TextureAtlas animAtlas, String animState){
        this.animAtlas = animAtlas;
        this.curState = animState;
        this.lastState = curState;

    }

    public void register(String name, String atlasName){
        register(name, atlasName, 0.1f, true);
    }

    public void register(String name, String atlasName, float duration){
        register(name, atlasName, duration, true);
    }

    public void register(String name, String atlasName, boolean isLoop){
        register(name, atlasName, 0.1f, isLoop);
    }


    public void register(String name, String atlasName, float duration, boolean isLoop){
        Array<AtlasRegion> frames = animAtlas.findRegions(atlasName);

        if (frames.size == 0 || animations.containsKey(name)){
            return;
        }

        Animation.PlayMode animMode = isLoop ? Animation.PlayMode.LOOP : Animation.PlayMode.NORMAL;
        animations.put(name, new Animation<>(duration, frames, animMode));
    }

    public void setAnimState(String animState){
        curState = animState;
    }

    public boolean isFinished(){
        return currentAnim.isAnimationFinished(animTimer);
    }


    public TextureRegion getFrame(float deltaTime){
        if (!lastState.equals(curState)){
            animTimer = 0;
            lastState = curState;
        }

        currentAnim = animations.get(curState);

        if (currentAnim == null || currentAnim.getKeyFrames().length == 0) {
            return null;
        }

        animTimer += deltaTime;

        return currentAnim.getKeyFrame(animTimer);


    }
}
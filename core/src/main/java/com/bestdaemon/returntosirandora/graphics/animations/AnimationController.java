package com.bestdaemon.returntosirandora.graphics.animations;



import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureAtlas.AtlasRegion;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.utils.ULogs;


public class AnimationController {
    private final ObjectMap<String, Animation<TextureRegion>> animations = new ObjectMap<>();
    private final TextureAtlas animAtlas;
    private float animTimer;

    public AnimationController(TextureAtlas animAtlas){
        this.animAtlas = animAtlas;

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
        Animation.PlayMode animMode = isLoop ? Animation.PlayMode.LOOP : Animation.PlayMode.NORMAL;

        if (frames.size == 0){
            ULogs.warning(name + ":" + atlasName + " is empty");
            return;
        }

        if (animations.containsKey(name)){
            ULogs.warning(name + ":" + atlasName + " already exists");
            return;
        }

        animations.put(name, new Animation<>(duration, frames, animMode));
    }   


    public TextureRegion getFrame(float deltaTime, String curState){
        animTimer += deltaTime;

        Animation<TextureRegion> animation = animations.get(curState);

        if (animation == null || animation.getKeyFrames().length == 0) {
            return null;
        }

        return animation.getKeyFrame(animTimer);


    }
}
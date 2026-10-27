package com.bestdaemon.returntosirandora.graphics.animations;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterAnimationDescription;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

public class CharacterAnimation2D extends AnimationController2D{

    public static final String DEAD_ANIM = "dead";
    public static final String IDLE_ANIM = "idle";
    public static final String WALK_ANIM = "walk";
    public static final String RUN_ANIM = "run";
    public static final String STUN_ANIM = "stun";
    public static final String IDLE_LH_ANIM = "idleLH";
    public static final String WALK_LH_ANIM = "walkLH";

    public CharacterAnimation2D(TextureAtlas spriteSheet, CharacterDescription description){
        super(spriteSheet, IDLE_ANIM);

        for (CharacterAnimationDescription animation : description.getAnimations()){
            register(animation.name, animation.atlasName, animation.duration, animation.loop);
        }

        // Basic animations
        register(IDLE_ANIM, "chrIdle");
        register(WALK_ANIM, "chrWalk");
        register(RUN_ANIM, "chrRun");

        register(STUN_ANIM, "chrStun");

        register(IDLE_LH_ANIM, "chrIdleLH");
        register(WALK_LH_ANIM, "chrWalkLH");

        register(DEAD_ANIM, "chrDead", 0.25f, false);

    }
}

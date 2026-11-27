package com.bestdaemon.utils;

import com.badlogic.gdx.math.MathUtils;

public class DistanceUtils {
    public static float deltaAlpha(float delta){
        return MathUtils.clamp(delta, 0f, 1f);
    }


    public static float normalized(float distance, float maxDistance) {
        if (maxDistance <= 0f) {
            return 1f;
        }

        return MathUtils.clamp(distance / maxDistance, 0f, 1f);
    }

    public static float proximity(float distance, float maxDistance) {
        return 1f - normalized(distance, maxDistance);
    }
}

package com.bestdaemon.utils;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;

public class DistanceUtils {
    public static float between(Vector2 first, Vector2 second) {
        return first.dst(second);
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

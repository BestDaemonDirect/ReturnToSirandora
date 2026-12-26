package com.bestdaemon.returntosirandora.character.combat;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.physics.box2d.CircleShape;
import com.badlogic.gdx.physics.box2d.PolygonShape;
import com.bestdaemon.returntosirandora.world.WorldContract;

public class Shapes {
    private Shapes() {}

    public static CircleShape circle(WorldContract w, float radius) {
        return circle(w, radius, 0f);
    }


    public static CircleShape circle(WorldContract w, float radius, float offset) {
        float ppm = w.ppm();
        CircleShape s = new CircleShape();
        s.setRadius(radius / ppm);
        s.setPosition(new com.badlogic.gdx.math.Vector2(offset / ppm, 0f));
        return s;
    }


    public static PolygonShape box(WorldContract w, float length, float width, float offset) {
        float ppm = w.ppm();
        PolygonShape s = new PolygonShape();
        s.setAsBox(
                length / 2f / ppm,
                width / 2f / ppm,
                new com.badlogic.gdx.math.Vector2((offset + length / 2f) / ppm, 0f),
                0f
        );
        return s;
    }


    public static PolygonShape cone(WorldContract w, float range, float arcDegrees) {
        float ppm = w.ppm();
        arcDegrees = Math.min(arcDegrees, 170f);

        int points = 7;
        float[] v = new float[(points + 1) * 2];

        for (int i = 0; i < points; i++) {
            float angle = (-arcDegrees / 2f + arcDegrees * i / (points - 1)) * MathUtils.degRad;
            v[2 + i * 2]     = MathUtils.cos(angle) * range / ppm;
            v[2 + i * 2 + 1] = MathUtils.sin(angle) * range / ppm;
        }

        PolygonShape s = new PolygonShape();
        s.set(v);
        return s;
    }
}

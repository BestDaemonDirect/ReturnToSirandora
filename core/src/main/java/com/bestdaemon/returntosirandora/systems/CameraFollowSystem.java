package com.bestdaemon.returntosirandora.systems;

import com.artemis.BaseSystem;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;


import com.bestdaemon.returntosirandora.world.entities.Entity;
import com.bestdaemon.utils.Logs;

public class CameraFollowSystem extends BaseSystem {
    private static final float MIN_ZOOM = 1f;
    private static final float MAX_ZOOM = 4.5f;

    private static final float MIN_BORDER = 0f;
    private static final float MAX_BORDER = 6400f;

    private final OrthographicCamera camera;

    private final float minBorder;
    private final float maxBorder;

    private Entity target;


    public CameraFollowSystem(OrthographicCamera camera){
        this(camera, MIN_BORDER, MAX_BORDER);
    }

    public CameraFollowSystem(OrthographicCamera camera, float minBorder, float maxBorder){
        this.camera = camera;
        this.minBorder = minBorder;
        this.maxBorder = maxBorder;
    }


    public void setTarget(Entity target){
        this.target = target;
    }

    public void changeZoom(float amount) {
        camera.zoom = MathUtils.clamp(camera.zoom + amount, MIN_ZOOM, MAX_ZOOM);
    }


    @Override
    protected void processSystem() {
        if (target == null){
            return;
        }

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        camera.position.x = MathUtils.clamp(target.getX(), halfWidth + minBorder, maxBorder - halfWidth);

        camera.position.y = MathUtils.clamp(target.getY(), halfHeight + minBorder, maxBorder - halfHeight);

        camera.update();
    }

    public float getZoom(){
        return camera.zoom;
    }


}

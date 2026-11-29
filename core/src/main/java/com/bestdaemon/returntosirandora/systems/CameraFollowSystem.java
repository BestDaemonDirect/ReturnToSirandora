package com.bestdaemon.returntosirandora.systems;

import com.artemis.BaseSystem;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;

import com.bestdaemon.returntosirandora.entities.Entity;
import com.bestdaemon.returntosirandora.entities.EntityContract;

public class CameraFollowSystem extends BaseSystem {
    private static final float MIN_ZOOM = 0.3f;
    private static final float MAX_ZOOM = 4.5f;

    private static final float MIN_BORDER = 0f;
    private static final float MAX_BORDER = 6400f;

    private static final EntityContract FALLBACK_ENTITY = new Entity();

    private final OrthographicCamera camera;

    private float minBorderX;
    private float maxBorderX;
    private float minBorderY;
    private float maxBorderY;

    private EntityContract target;


    public CameraFollowSystem(OrthographicCamera camera){
        this(camera, MIN_BORDER, MAX_BORDER);
    }

    public CameraFollowSystem(OrthographicCamera camera, float minBorder, float maxBorder){
        this.camera = camera;

        minBorderX = minBorderY = minBorder;
        maxBorderX = maxBorderY = maxBorder;

    }


    public void setBorders(float minBorderX, float maxBorderX, float minBorderY, float maxBorderY){
        this.minBorderX = minBorderX;
        this.maxBorderX = maxBorderX;

        this.minBorderY = minBorderY;
        this.maxBorderY = maxBorderY;
    }


    public void setTarget(EntityContract target){
        this.target = target != null ? target : FALLBACK_ENTITY;
    }

    public void setZoom(float zoom){
        camera.zoom = zoom;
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

        camera.position.x = MathUtils.clamp(target.getX(), halfWidth + minBorderX, maxBorderX - halfWidth);

        camera.position.y = MathUtils.clamp(target.getY(), halfHeight + minBorderY, maxBorderY - halfHeight);

        camera.update();
    }

    public float zoom(){
        return camera.zoom;
    }

    public OrthographicCamera camera(){
        return camera;
    }


}

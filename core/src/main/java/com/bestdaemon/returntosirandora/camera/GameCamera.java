package com.bestdaemon.returntosirandora.camera;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GameCamera {
    private static final float MIN_ZOOM = 0.8f;
    private static final float MAX_ZOOM = 1.7f;

    private static final float MIN_B = 0f;
    private static final float MAX_B = 6400f;

    private final OrthographicCamera camera;
    private final Viewport viewport;

    private final float minBorder;
    private final float maxBorder;

    public GameCamera(){
        this(MIN_B, MAX_B);
    }

    public GameCamera(float minBorder, float maxBorder) {
        camera = new OrthographicCamera();

        viewport = new ScreenViewport(camera);

        this.minBorder = minBorder;
        this.maxBorder = maxBorder;
    }

   

    public void changeZoom(float amount) {
        camera.zoom = MathUtils.clamp(camera.zoom + amount, MIN_ZOOM, MAX_ZOOM);
    }

    public void update(float deltaTime, Vector2 targetPosition) {

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        camera.position.x = MathUtils.clamp(targetPosition.x, halfWidth + minBorder, maxBorder - halfWidth);

        camera.position.y = MathUtils.clamp(targetPosition.y, halfHeight + minBorder, maxBorder - halfHeight);

        camera.update();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);

    }

    public float getZoom(){
        return camera.zoom;
    }

    public OrthographicCamera getOrtho() {
        return camera;
    }

    public Matrix4 getCombined() {
        return camera.combined;
    }
}

package com.bestdaemon.returntosirandora.camera;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;

public class GameCamera {
    public static final float MIN_ZOOM = 0.5f;
    public static final float MAX_ZOOM = 1.5f;

    public static final float MIN_B = 0f;
    public static final float MAX_B = 6400f;

    private final OrthographicCamera camera;
    private final Viewport viewport;

    public GameCamera() {
        camera = new OrthographicCamera();

        viewport = new ScreenViewport(camera);

        camera.zoom = 1.0f;
    }

    private void setZoom(float zoom) {
        camera.zoom = MathUtils.clamp(zoom, MIN_ZOOM, MAX_ZOOM);
    }

    public void changeZoom(float amount) {
        setZoom(camera.zoom + amount);
    }

    public void update(float deltaTime, Vector2 targetPosition) {

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        camera.position.x = MathUtils.clamp(targetPosition.x, halfWidth + MIN_B, MAX_B - halfWidth);

        camera.position.y = MathUtils.clamp(targetPosition.y, halfHeight + MIN_B, MAX_B - halfHeight);

        camera.update();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);

    }

    public float getZoom(){
        return camera.zoom;
    }

    public OrthographicCamera getCamera() {
        return camera;
    }

    public Matrix4 getCombined() {
        return camera.combined;
    }
}

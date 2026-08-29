package com.returntosirandora;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

public class GameCamera {
    private OrthographicCamera camera;
    private ExtendViewport viewport;

    public GameCamera() {
        camera = new OrthographicCamera(800, 600);

        viewport = new ExtendViewport(1280f, 720f, camera);
    }

    public void update(float deltaTime, float targetX, float targetY) {

        camera.position.x = targetX;

        camera.position.y = targetY;

        camera.update();
    }

    public void resize(int width, int height) {
        viewport.update(width, height, true);
    }

    public OrthographicCamera getCamera() {
        return camera;
    }

    public Matrix4 getCombined() {
        return camera.combined;
    }
}

package com.returntosirandora.camera;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.ExtendViewport;

public class GameCamera {
    private OrthographicCamera camera;
    private ExtendViewport viewport;
    float timer = 0f;

    public GameCamera() {
        camera = new OrthographicCamera(800, 600);
        camera.zoom += 0.2f;

        viewport = new ExtendViewport(1280f, 720f, camera);
    }

    public void update(Vector2 targetPosition) {

        float halfWidth = camera.viewportWidth * camera.zoom / 2f;
        float halfHeight = camera.viewportHeight * camera.zoom / 2f;

        camera.position.x = MathUtils.clamp(
                targetPosition.x,
                halfWidth,
                6400f - halfWidth);

        camera.position.y = MathUtils.clamp(
                targetPosition.y,
                halfHeight,
                6400f - halfHeight);

        timer += Gdx.graphics.getDeltaTime();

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

package com.bestdaemon.returntosirandora.graphics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Interpolation;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Disposable;

public class ScreenFade implements Disposable {
    private static final float MAX_DELTA = 1f / 30f;
    private static final float CLEAR = 0f;
    private static final float BLACK = 1f;

    private final ShapeRenderer renderer = new ShapeRenderer();

    private float alpha = BLACK;
    private float startAlpha;
    private float targetAlpha;
    private float duration;
    private float elapsed;

    private boolean active;
    private Runnable onComplete;

    public ScreenFade() {
        renderer.getProjectionMatrix().setToOrtho2D(0f, 0f, 1f, 1f);
        renderer.updateMatrices();
    }

    public void show(float duration) {
        reset(BLACK);
        fadeIn(duration);
    }

    public void hide() {
        reset(BLACK);
    }

    public void fadeIn(float duration) {
        start(CLEAR, duration, null);
    }

    public void fadeOut(float duration, Runnable callback) {
        if (active && targetAlpha == BLACK) return;
        start(BLACK, duration, callback);
    }

    public void reset(float alpha) {
        this.alpha = MathUtils.clamp(alpha, CLEAR, BLACK);
        startAlpha = this.alpha;
        targetAlpha = this.alpha;
        duration = 0f;
        elapsed = 0f;
        active = false;
        onComplete = null;
    }

    private void start(float target, float fullDuration, Runnable callback) {
        startAlpha = alpha;
        targetAlpha = target;
        duration = Math.max(fullDuration * Math.abs(target - alpha), 0.001f);
        elapsed = 0f;
        onComplete = callback;
        active = true;
    }

    public void update(float delta) {
        if (!active) return;

        elapsed += Math.min(delta, MAX_DELTA);
        float progress = Math.min(elapsed / duration, 1f);
        alpha = Interpolation.fade.apply(startAlpha, targetAlpha, progress);

        if (progress < 1f) return;

        active = false;
        Runnable callback = onComplete;
        onComplete = null;

        if (callback != null) callback.run();
    }

    public void render() {
        if (alpha <= CLEAR) return;

        Gdx.gl.glEnable(GL20.GL_BLEND);
        Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);

        renderer.begin(ShapeRenderer.ShapeType.Filled);
        renderer.setColor(0f, 0f, 0f, alpha);
        renderer.rect(0f, 0f, 1f, 1f);
        renderer.end();

        Gdx.gl.glDisable(GL20.GL_BLEND);
    }

    public boolean isActive() {
        return active;
    }

    @Override
    public void dispose() {
        renderer.dispose();
    }
}
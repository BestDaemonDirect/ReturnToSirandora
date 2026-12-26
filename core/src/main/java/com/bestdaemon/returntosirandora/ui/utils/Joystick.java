package com.bestdaemon.returntosirandora.ui.utils;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Styleable;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;



public class Joystick extends Table implements Styleable<Joystick.JoystickStyle> {
    public interface JoystickListener {
        void onPress();
        void onMove(Vector2 direction);
        void onRelease(Vector2 direction);

        class Adapter implements JoystickListener{
            @Override public void onPress(){}
            @Override public void onMove(Vector2 direction) {}
            @Override public void onRelease(Vector2 direction){}
        }
    }

    private static final float DEAD_ZONE = 0.1f;
    private static final float RETURN_SPEED = 12f;
    private static final float BOUNDS_PADDING = 0.7f;

    private JoystickStyle style;

    private final Vector2 knobPosition = new Vector2();
    private final Vector2 direction = new Vector2();
    private boolean isTouched;

    // Listener
    private JoystickListener listener;

    public void setListener(JoystickListener listener) {
        this.listener = listener;
    }

    public Joystick(JoystickStyle style){
        this.style = style;

        setTouchable(Touchable.enabled);

        addListener(new InputListener(){
            @Override
            public boolean touchDown(InputEvent event, float x, float y, int pointer, int button) {
                if (isOutsideBounds(x, y)) {
                    return false;
                }

                isTouched = true;

                updateKnob(x, y);
                updateDirection();

                if (listener != null) listener.onPress();
                return true;
            }

            @Override
            public void touchDragged(InputEvent event, float x, float y, int pointer) {
                if (!isTouched) return;

                if (isOutsideBounds(x, y)) {
                    cancelTouch();
                    return;
                }

                updateKnob(x, y);
                updateDirection();
            }

            @Override
            public void touchUp(InputEvent event, float x, float y, int pointer, int button) {
                cancelTouch();
            }
        });
    }


    private boolean isOutsideBounds(float x, float y) {
        float paddingX = getWidth() * BOUNDS_PADDING;
        float paddingY = getHeight() * BOUNDS_PADDING;

        return x < -paddingX || x > getWidth() + paddingX ||
                y < -paddingY || y > getHeight() + paddingY;
    }

    private void cancelTouch() {
        if (!isTouched) return;

        isTouched = false;


        if (listener != null) listener.onRelease(new Vector2(direction));
        direction.setZero();
    }


    private void updateKnob(float x, float y){
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f;

        float currentX = x - centerX;
        float currentY = y - centerY;

        float maxDistance = getWidth() / 2f - getWidth() / 4.8f;

        knobPosition.set(currentX, currentY);

        if (knobPosition.len() > maxDistance) {
            knobPosition.setLength(maxDistance);
        }
    }

    private void updateDirection() {
        float distance = knobPosition.len();
        float maxDistance = getWidth() / 2f - getWidth() / 4.8f;

        if (distance <= maxDistance * DEAD_ZONE) {
            direction.setZero();
            return;
        }

        direction.set(knobPosition).nor();

        if (listener != null) listener.onMove(direction);

    }


    @Override
    public void act(float delta) {
        super.act(delta);

        if (!isTouched) {
            knobPosition.lerp(Vector2.Zero, Math.min(1f, RETURN_SPEED * delta));
        }
    }

    @Override
    public void draw(Batch batch, float parentAlpha) {
        if (style.background != null){
            batch.setColor(1, 1, 1, style.backgroundAlpha * parentAlpha);
            style.background.draw(batch, getX(), getY(), getWidth(), getHeight());
        }

        if (style.knob != null) {
            batch.setColor(1, 1, 1, style.knobAlpha * parentAlpha);

            float knobWidth = getWidth() / 2.4f;
            float knobHeight = getHeight() / 2.4f;

            float x = getX() + getWidth() / 2f + knobPosition.x - knobWidth / 2f;
            float y = getY() + getHeight() / 2f + knobPosition.y - knobHeight / 2f;

            style.knob.draw(batch, x, y, knobWidth, knobHeight);
        }


    }

    public JoystickStyle getStyle(){
        return style;
    }

    public void setStyle(JoystickStyle style){
        this.style = style;
    }


    public static class JoystickStyle{
        public Drawable background;
        public Drawable knob;

        public float backgroundAlpha = 1f;
        public float knobAlpha = 1f;

        public JoystickStyle(){}
    }
}

package com.bestdaemon.returntosirandora.ui.styles;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;

public class StyleSizes {
    public static final float ICON_SIZE = 128f;
    public static final float JOYSTICK_SIZE = 256;
    public static final float PORTRAIT_SIZE = 288f;

    public static final float BUTTON_W = 192;
    public static final float BUTTON_H = 64;

    public static final float TIMER_W = 192;
    public static final float TIMER_H = 72;

    public static final float DESK_W;
    public static final float DESK_H;

    static {
        Graphics.DisplayMode mode = Gdx.graphics.getDisplayMode();

        DESK_W = mode.width;
        DESK_H = mode.height;
    }
}

package com.returntosirandora.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

public class RTSLabel extends Label {
    public RTSLabel() {
        super("some", createStyle());
    }

    private static LabelStyle createStyle() {
        LabelStyle style = new LabelStyle();
        style.font = TrueTypeFont.getFont(16, Color.WHITE);
        return style;
    }
}

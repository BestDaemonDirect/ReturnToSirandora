package com.returntosirandora.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;

public class RTSLabel extends Label {
    public RTSLabel(int fontSize) {
        super("some", createStyle(fontSize));
    }

    private static LabelStyle createStyle(int fontSize) {
        LabelStyle style = new LabelStyle();
        style.font = TrueTypeFont.getFont(fontSize, Color.WHITE);
        return style;
    }
}

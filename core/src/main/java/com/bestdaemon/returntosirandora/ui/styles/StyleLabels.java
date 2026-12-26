package com.bestdaemon.returntosirandora.ui.styles;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class StyleLabels {
    public static final Label.LabelStyle font16;
    public static final Label.LabelStyle font32;

    static {
        font16 = new Label.LabelStyle();
        font16.font = FontManager.getFont(FontManager.SIZE16);

        font32 = new Label.LabelStyle();
        font32.font = FontManager.getFont(FontManager.SIZE32);
    }
}

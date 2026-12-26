package com.bestdaemon.returntosirandora.ui.styles;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bestdaemon.returntosirandora.GameAssets;

public class StyleButtons {
    public static final Button.ButtonStyle bigStyle;
    public static final Button.ButtonStyle litStyle;

    public static final TextButton.TextButtonStyle bigTextStyle;
    public static final TextButton.TextButtonStyle litTextStyle;

    static {
        TextureAtlas atlas = GameAssets.getAtlas("ui");

        bigStyle = new Button.ButtonStyle();
        bigStyle.up = new TextureRegionDrawable(atlas.findRegion("ButtonUp"));
        bigStyle.over = new TextureRegionDrawable(atlas.findRegion("ButtonOver"));
        bigStyle.down = new TextureRegionDrawable(atlas.findRegion("ButtonUp"));

        litStyle = new Button.ButtonStyle();
        litStyle.up = new TextureRegionDrawable(atlas.findRegion("SmallButtonUp"));
        litStyle.over = new TextureRegionDrawable(atlas.findRegion("SmallButtonOver"));
        litStyle.down = new TextureRegionDrawable(atlas.findRegion("SmallButtonUp"));

        bigTextStyle = new TextButton.TextButtonStyle(
                bigStyle.up,
                bigStyle.down,
                bigStyle.checked,
                StyleLabels.font16.font
        );
        bigTextStyle.over = bigStyle.over;

        litTextStyle = new TextButton.TextButtonStyle(
                litStyle.up,
                litStyle.down,
                litStyle.checked,
                StyleLabels.font16.font
        );
        litTextStyle.over = litStyle.over;

    }
}

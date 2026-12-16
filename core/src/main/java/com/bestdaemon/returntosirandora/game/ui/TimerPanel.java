package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;

public class TimerPanel extends Container<Table> {
    private final Label label;

    public TimerPanel(TextureAtlas atlas) {
        Label.LabelStyle style = new Label.LabelStyle();
        style.font = FontManager.instance.getFont(FontManager.SIZE32);
        label = new Label("", style);

        Table content = new Table();
        content.add(label).top();
        setActor(content);
        setBackground(new TextureRegionDrawable(atlas.findRegion("TimerBackground")));
        fill();
    }

    public void setTime(String text) {
        label.setText(text);
    }
}
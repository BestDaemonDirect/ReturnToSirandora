package com.bestdaemon.returntosirandora.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Container;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bestdaemon.returntosirandora.ui.styles.StyleLabels;

public class TimerPanel extends Container<Table> {
    private final Label label;

    public TimerPanel(TextureAtlas atlas) {
        label = new Label("", StyleLabels.font32);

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
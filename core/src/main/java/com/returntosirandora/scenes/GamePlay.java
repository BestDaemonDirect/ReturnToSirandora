package com.returntosirandora.scenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.returntosirandora.match.Match;
import com.returntosirandora.ui.TrueTypeFont;

public class GamePlay extends BaseScene {
    Match match;
    Label label;

    @Override
    public void create(String sceneName) {

        String chrId = router.getSceneData().getOrDefault("chrId", "lou");
        String mapId = router.getSceneData().getOrDefault("mapId", "castle");

        match = new Match(chrId, mapId);

        LabelStyle labelStyle = new LabelStyle();
        labelStyle.font = TrueTypeFont.getFont(32, Color.BLUE);

        label = new Label("", labelStyle);

        mainStage.addActor(label);

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);

        match.update(deltaTime);

        label.setText(((int) match.getPlayers().getPlayer().getStamina()));

        if (match.getState() == Match.MatchState.REDIRECT) {
            router.redirectingTo("menu");
        }

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        match.resize(width, height);

    }

    @Override
    public void render(float deltaTime) {
        match.render(deltaTime);
        super.render(deltaTime);
    }

    @Override
    public void dispose() {
        super.dispose();

        match.dispose();

    }
}

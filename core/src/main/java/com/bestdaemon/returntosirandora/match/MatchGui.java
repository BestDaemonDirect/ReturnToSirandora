package com.bestdaemon.returntosirandora.match;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.bestdaemon.returntosirandora.ui.TrueTypeFont;

public class MatchGui {
    private final Match match;
    private final Stage stage;

    Label label;

    public MatchGui(Match match, Stage stage){
        this.match = match;
        this.stage = stage;


        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = TrueTypeFont.getFont(16);
        label = new Label("", labelStyle);

        stage.addActor(label);
    }


    public void update(float deltaTime){
        label.setText((int)match.players.getPlayer().getStamina());
    }


    
}

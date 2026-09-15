package com.bestdaemon.returntosirandora.match;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.bestdaemon.returntosirandora.ui.TrueTypeFont;

import com.bestdaemon.returntosirandora.charactersLogic.Character;

public class MatchGui {
    private final Match match;
   

    Label labelStamina;
    Label labelSpeed;

    public MatchGui(Match match, Stage stage){
        this.match = match;
      


        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = TrueTypeFont.getFont(32);


        labelStamina = new Label("Stamina: -", labelStyle);
        labelSpeed = new Label("Speed: -", labelStyle);

        Table table = new Table();
        table.top().left();
        table.pad(25);

        table.add(labelStamina).left().row();
        table.add(labelSpeed).left().padTop(10).row();

        table.setFillParent(true);

        stage.addActor(table);
    }


    public void update(float deltaTime){
        Character player = match.players.getPlayer();
        
        labelStamina.setText("Stamina: " + (int) player.getStamina());
        labelSpeed.setText("Speed: " + (int) player.getSpeed());
    }


    
}

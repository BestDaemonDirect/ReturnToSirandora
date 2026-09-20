package com.bestdaemon.returntosirandora.match;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.bestdaemon.returntosirandora.ui.TrueTypeFont;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.content.ContentPaths;

public class MatchGui {
    private final Match match;
   

    Label labelStamina;
    Label labelSpeed;
   

    public MatchGui(Match match, Stage stage){
        this.match = match;

        TextureAtlas abilityIcons = UAssets.get(ContentPaths.CHARACTER_ABILITY_ATLAS, TextureAtlas.class);
      
        Image image1 = new Image(abilityIcons.findRegion(match.players.getPlayer().getAbility1().getDescription().getIconKey()));
        Image image2 = new Image(abilityIcons.findRegion(match.players.getPlayer().getAbility2().getDescription().getIconKey()));


        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = TrueTypeFont.getFont(32);

        labelStamina = new Label("Stamina: -", labelStyle);
        labelSpeed = new Label("Speed: -", labelStyle);
      

        Table statsTable = new Table();
        statsTable.setFillParent(true);
        statsTable.top().left();
        statsTable.pad(25);

        statsTable.add(labelStamina).left().row();
        statsTable.add(labelSpeed)
                .left()
                .padTop(10)
                .row();

        

    
        Table abilitiesTable = new Table();
        abilitiesTable.setFillParent(true);


        abilitiesTable.add(image1).size(128).padRight(10);

        abilitiesTable.add(image2).size(128).padLeft(10);

        abilitiesTable.bottom();
        abilitiesTable.padBottom(25);

        
        stage.addActor(statsTable);
        stage.addActor(abilitiesTable);
    }


    public void update(float deltaTime){
        Character player = match.players.getPlayer();

        labelStamina.setText("Stamina: " + (int) player.getStamina());
        labelSpeed.setText("Speed: " + (int) player.getSpeed());
      
    }


    
}

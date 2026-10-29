package com.bestdaemon.returntosirandora.game.match;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.Sprite;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;

import com.badlogic.gdx.scenes.scene2d.utils.SpriteDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;


import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.ui.FontManager;
import com.bestdaemon.returntosirandora.ui.Joystick;
import com.bestdaemon.returntosirandora.character.Character;

public class MatchGui {
    private final Match match;
   

    Label labelStamina;
    Label labelSpeed;
    Label labelTimer;

    Label labelAbility1Timer;
    Label labelAbility2Timer;

    Button abilityButton1;
    Button abilityButton2;



   

    public MatchGui(Match match, Stage stage){
        this.match = match;

        Character player = match.getPlayers().getPlayer();

        TextureAtlas abilityIcons = GameAssets.instance.getAtlas("ability-icons");
      
        TextureRegion ability1Region = abilityIcons.findRegion(player.ability1().description.getIconKey());
        TextureRegion ability2Region = abilityIcons.findRegion(player.ability2().description.getIconKey());
        
        

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE32);


        labelTimer = new Label("", labelStyle);
        labelStamina = new Label("", labelStyle);
        labelSpeed = new Label("", labelStyle);
      

        Table statsTable = new Table();
        statsTable.setFillParent(true);
        statsTable.top().left();
        statsTable.pad(25);

        statsTable.add(labelTimer).left().row();
        statsTable.add(labelStamina).left().row();
        statsTable.add(labelSpeed).left().padTop(10).row();

        
        // Content
        Button.ButtonStyle abilityStyle = new Button.ButtonStyle();

        TextureRegionDrawable ability1Drawable = new TextureRegionDrawable(ability1Region);
        TextureRegionDrawable ability2Drawable = new TextureRegionDrawable(ability2Region);

        Sprite sprite1 = new Sprite(ability1Region);
        sprite1.setColor(0.4f, 0.4f, 0.4f, 1f);

        Sprite sprite2 = new Sprite(ability2Region);
        sprite2.setColor(0.4f, 0.4f, 0.4f, 1f);

        SpriteDrawable ability1Disabled = new SpriteDrawable(sprite1);
        SpriteDrawable ability2Disabled = new SpriteDrawable(sprite2);

        abilityStyle.up = ability1Drawable;
        abilityStyle.down = ability1Drawable;
        abilityStyle.disabled = ability1Disabled;

        abilityButton1 = new Button(abilityStyle);
        abilityButton2 = new Button(abilityStyle);


        abilityButton1.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!abilityButton1.isDisabled())
                        player.ability1().apply(player);
                }
            });

            abilityButton2.addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    if (!abilityButton2.isDisabled())
                        player.ability2().apply(player);
                }
            });

    
        labelAbility1Timer = new Label("Ready", labelStyle);
        labelAbility2Timer = new Label("Ready", labelStyle);

        Table ability1Table = new Table();
        ability1Table.add(abilityButton1).size(128).row();
        ability1Table.add(labelAbility1Timer).padTop(5);

        Table ability2Table = new Table();
        ability2Table.add(abilityButton2).size(128).row();
        ability2Table.add(labelAbility2Timer).padTop(5);

        Table abilitiesTable = new Table();
        abilitiesTable.setFillParent(true);

        abilitiesTable.add(ability1Table).padRight(10);
        abilitiesTable.add(ability2Table).padLeft(10);

        abilitiesTable.bottom();
        abilitiesTable.padBottom(25);

        stage.addActor(statsTable);
        stage.addActor(abilitiesTable);

        stage.addActor(new Joystick());


    }


    public void update(float deltaTime){
        Character player = match.getPlayers().getPlayer();

        // Test
        labelStamina.setText(String.format("Stamina: %.1f/%.1f",
                player.getStaminaSystem().stamina(),
                player.getStaminaSystem().staminaMax()));


        labelSpeed.setText(String.format("Speed: %.1f", player.getSpeedSystem().currentSpeed()));
        labelTimer.setText(match.getGameMode().getFormattedTime());


        // Ability
        float ability1Timer = player.ability1().getTimer();
        float ability2Timer = player.ability2().getTimer();

        if (ability1Timer > 0 && player.ability1().isCoolDown()) {
            labelAbility1Timer.setText(String.format("%.1f", ability1Timer));
        } else {
            labelAbility1Timer.setText("");
        }

        if (ability2Timer > 0 && player.ability2().isCoolDown()) {
            labelAbility2Timer.setText(String.format("%.1f", ability2Timer));
        } else {
            labelAbility2Timer.setText("");
        }


        // Disable ability
        abilityButton1.setDisabled(!player.ability1().isWorking() &&
                (player.ability1().getTimer() > 0 || player.ability2().isWorking()));

        abilityButton2.setDisabled(!player.ability2().isWorking() &&
                (player.ability2().getTimer() > 0 || player.ability1().isWorking()));


        
    }





    
}

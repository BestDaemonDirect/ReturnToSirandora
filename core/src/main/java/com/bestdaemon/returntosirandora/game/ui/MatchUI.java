package com.bestdaemon.returntosirandora.game.ui;


import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.GameAssets;

import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.ui.ActActor;
import com.bestdaemon.returntosirandora.ui.Joystick;

public class MatchUI {

    Match match;
    OrthographicCamera camera;

    public MatchUI(Match match, Stage stage, OrthographicCamera camera){
        this.match = match;
        this.camera = camera;

        Character player = match.getPlayers().getPlayer();

        TextureAtlas uiAtlas = GameAssets.instance.getAtlas("ui");
        TextureAtlas ablAtlas = GameAssets.instance.getAtlas("ability-icons");

        ActActor actActor = new ActActor();


        // Adding
        Table root = new Table();
        root.setFillParent(true);
        root.bottom().pad(20);

        Joystick.JoystickStyle joystickStyle = new Joystick.JoystickStyle();
        joystickStyle.background = new TextureRegionDrawable(uiAtlas.findRegion("JoystickBackground"));
        joystickStyle.backgroundAlpha = 0.5f;

        joystickStyle.knob = new TextureRegionDrawable(uiAtlas.findRegion("Knob2"));

        Joystick joystick = new Joystick(joystickStyle);

        //Image backgroundImage = new Image(uiAtlas.findRegion("UserBackground"));
        //backgroundImage.setColor(1, 1, 1, 0.7f);

        //Image iconImage = new Image(uiAtlas.findRegion(player.description().iconId()));

        Abilities abilities = new Abilities(player, ablAtlas);
        HealthBar healthBar = new HealthBar(player, uiAtlas, actActor);
        StaminaBar staminaBar = new StaminaBar(player, uiAtlas);


        Table barsRoot = new Table();

        barsRoot.add(healthBar).width(176).height(10).left().padBottom(50).row();
        barsRoot.add(staminaBar).width(176).height(10).left();

        root.add(barsRoot).left().bottom().padRight(150);

        root.add().expandX();

        root.add(abilities).bottom().padLeft(50);

        root.add().expandX();
        root.add(joystick).size(256);



        stage.addActor(root);
        stage.addActor(actActor);
    }

}

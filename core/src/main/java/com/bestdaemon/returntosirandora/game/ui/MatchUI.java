package com.bestdaemon.returntosirandora.game.ui;


import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;

import com.bestdaemon.returntosirandora.GameAssets;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.ui.ActActor;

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

        Abilities abilities = new Abilities(player, uiAtlas, ablAtlas);
        HealthBar healthBar = new HealthBar(player, uiAtlas, actActor);
        StaminaBar staminaBar = new StaminaBar(player, uiAtlas);
        PlayerBar playerBar = new PlayerBar(player, uiAtlas);

        Table barsRoot = new Table();
        barsRoot.add(playerBar).left();
        barsRoot.add(healthBar).left().row();
        barsRoot.add(staminaBar).left().padTop(15);

        root.add(barsRoot).left().bottom();
        root.add().expandX().uniformX();
        root.add(abilities).bottom();
        root.add().expandX().uniformX();

        stage.addActor(root);
        stage.addActor(actActor);

        //stage.addActor(new Joystick(player, uiAtlas));


    }

}

package com.returntosirandora.subscenes;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;

import com.returntosirandora.ui.ListenerUtils;

public class Lobby extends BaseSubScene {

    @Override
    public void create(Stage stage) {

        TextButton play = new TextButton("Play", menu.textButtonStyle);
        play.getLabel().setFontScale(18 / 64f);
        play.setTransform(true);
        play.addListener(ListenerUtils.scaleHover(play));
        play.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                menu.router.redirectingTo("match");
            }
        });

        TextButton characters = new TextButton("Characters", menu.textButtonStyle);
        characters.getLabel().setFontScale(16 / 64f);
        characters.setTransform(true);
        characters.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                menu.redirect("characters");
            }
        });
        characters.addListener(ListenerUtils.scaleHover(characters));

        Button settings = new Button(menu.smallButtonStyle);
        settings.setTransform(true);
        settings.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                menu.redirect("settings");
            }
        });
        settings.addListener(ListenerUtils.scaleHover(settings));

        Table leftMenu = new Table();

        leftMenu.add(play)
                .width(220)
                .height(75)
                .growX()
                .row();

        leftMenu.add(characters)
                .width(220)
                .height(65)
                .growX()
                .padTop(12)
                .row();

        leftMenu.add(settings)
                .width(65)
                .height(65)
                .left()
                .padTop(12);

        root.add(leftMenu)
                .width(220)
                .left()
                .top()
                .fillY();

        stage.addActor(root);
    }

}

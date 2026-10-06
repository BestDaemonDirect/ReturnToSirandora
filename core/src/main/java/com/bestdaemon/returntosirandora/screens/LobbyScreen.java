package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.bestdaemon.returntosirandora.ui.FontManager;

public class LobbyScreen extends BaseScreen{

    public LobbyScreen(){
        super();


        Table root = new Table();
        root.setFillParent(true);
        root.setTransform(true);
        root.validate();

        stage.addActor(root);

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE64);
        labelStyle.fontColor = Color.CHARTREUSE;

        Label label = new Label("Hi", labelStyle);
        root.add(label);


        label.setOrigin(Align.center);
        label.addAction(Actions.parallel(
            Actions.forever(Actions.rotateBy(90f, 2f)),
            Actions.scaleTo(2f, 2f, 1f),
            Actions.color(Color.RED, 1f)
        ));

    }


    @Override
    public void dispose() {
        super.dispose();
    }
}

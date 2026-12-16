package com.bestdaemon.returntosirandora.screens;


import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Button;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.game.config.Options;

public class MenuScreen extends BaseScreen {
    private final Stage stage;

    public MenuScreen(ScreenManager screenManager){
        super(screenManager);

        stage = new Stage(new ScreenViewport());

        TextureAtlas uiAtlas = GameAssets.instance.getAtlas("ui");


        Button.ButtonStyle buttonBigStyle = new Button.ButtonStyle();
        buttonBigStyle.up = new TextureRegionDrawable(uiAtlas.findRegion("ButtonUp"));
        buttonBigStyle.over = new TextureRegionDrawable(uiAtlas.findRegion("ButtonOver"));
        buttonBigStyle.down = new TextureRegionDrawable(uiAtlas.findRegion("ButtonUp"));

        Button.ButtonStyle buttonLitStyle = new Button.ButtonStyle();
        buttonLitStyle.up = new TextureRegionDrawable(uiAtlas.findRegion("SmallButtonUp"));
        buttonLitStyle.over = new TextureRegionDrawable(uiAtlas.findRegion("SmallButtonOver"));
        buttonLitStyle.down = new TextureRegionDrawable(uiAtlas.findRegion("SmallButtonUp"));

        Button buttonPlay = new Button(buttonBigStyle);
        Button buttonCharacters = new Button(buttonLitStyle);
        Button buttonCollection = new Button(buttonLitStyle);
        Button buttonOptions = new Button(buttonLitStyle);
        Button buttonCredits = new Button(buttonLitStyle);

        buttonPlay.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                screenManager.showGame();
            }
        });

        buttonCharacters.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // TODO: открыть персонажей
            }
        });

        buttonCollection.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // TODO: открыть коллекцию
            }
        });

        buttonOptions.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // TODO: открыть настройки
            }
        });

        buttonCredits.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                // TODO: открыть авторов
            }
        });

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        root.add(buttonPlay).size(268.8f, 89).colspan(2).padBottom(20);
        root.row();

        root.add(buttonCharacters).size(140, 89).pad(5);
        root.add(buttonCollection).size(140, 89).pad(5);
        root.row();

        root.add(buttonOptions).size(140, 89).pad(5);
        root.add(buttonCredits).size(140, 89).pad(5);

    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(stage);
    }

    @Override
    public void hide() {
        Gdx.input.setInputProcessor(null);
    }



    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render(float deltaTime) {
        if (Gdx.input.isKeyJustPressed(Options.instance.key_escape)){
            screenManager.showGame();
        }


        stage.act(deltaTime);
        stage.draw();
    }
}

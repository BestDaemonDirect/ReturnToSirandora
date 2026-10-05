package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics.DisplayMode;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.*;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;


public class TestGui extends ApplicationAdapter {
    Stage stage;

    @Override
    public void create() {
        // Create Stage
        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        Skin skin = new Skin(UPath.root("ui/test.json"));

        Texture texture = new Texture(UPath.root("icon256.png"));
        TextureRegion textureRegion = new TextureRegion(texture);

        Sprite sprite = new Sprite(texture);
        sprite.setColor(0.1f, 0.1f, 0.7f, 1.0f);

        NinePatch myPatch = new NinePatch(skin.getRegion("up"), 1, 1, 1, 1);

        NinePatch ninePatch = new NinePatch(texture, 50, 50, 20, 20);



        Drawable drawable1 = new TextureRegionDrawable(texture);

        Drawable drawable2 = new SpriteDrawable(sprite);

        Drawable drawable3 = new NinePatchDrawable(ninePatch);

        Drawable drawable4 = new TiledDrawable(textureRegion);

        Image image = new Image(skin.getRegion("up"));

        Button button = new Button(skin);


        root.add(button).width(450).height(130).row();
        root.add(image).width(450).height(130);


    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void render() {


        Gdx.gl20.glClearColor(0.7f, 0.7f, 0.7f, 1f);
        Gdx.gl20.glClear(GL20.GL_COLOR_BUFFER_BIT);

        stage.act();
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
    }




    public static void main(String[] argv){
        Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
        config.setTitle("Return to Sirandora: Test");

        DisplayMode displayMode = Lwjgl3ApplicationConfiguration.getDisplayMode();

        config.setWindowedMode((int)(displayMode.width * 0.7), (int)(displayMode.height * 0.7));

        config.setWindowIcon("assets/icon16.png", "assets/icon32.png", "assets/icon64.png", "assets/icon128.png",
                "assets/icon256.png");

        new Lwjgl3Application(new TestGui(), config);
    }
}

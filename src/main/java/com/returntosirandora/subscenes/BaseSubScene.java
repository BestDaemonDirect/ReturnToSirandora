package com.returntosirandora.subscenes;

import java.util.function.Consumer;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.returntosirandora.core.protocol.ApplicationInterface;
import com.returntosirandora.core.protocol.RouterInterface;

public class BaseSubScene {
    public ApplicationInterface game;

    public RouterInterface router;
    public AssetManager assets;
    public Consumer<String> redirect;

    public BaseSubScene initSubScene(ApplicationInterface game, Consumer<String> redirect) {
        this.game = game;

        this.router = game.getRouter();
        this.assets = game.getAssets();
        this.redirect = redirect;

        return this;
    }

    public void create(Stage stage) {

    }

    public void dispose() {

    }
}

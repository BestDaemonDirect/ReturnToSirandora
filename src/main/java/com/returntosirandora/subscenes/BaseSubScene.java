package com.returntosirandora.subscenes;

import java.util.function.Consumer;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.returntosirandora.core.protocol.ApplicationInterface;
import com.returntosirandora.core.protocol.runtime.PathsInterface;
import com.returntosirandora.core.protocol.runtime.RouterInterface;

public class BaseSubScene {
    public ApplicationInterface game;
    public PathsInterface paths;
    public RouterInterface router;
    public AssetManager assets;
    public Consumer<String> redirect;

    public BaseSubScene initSubScene(ApplicationInterface game, Consumer<String> redirect) {
        this.game = game;
        this.paths = game.getPaths();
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

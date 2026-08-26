package com.returntosirandora.subscenes;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.returntosirandora.core.protocol.RouterInterface;
import com.returntosirandora.scenes.Menu;

public class BaseSubScene {
    public Menu menu;
    public RouterInterface router;
    public AssetManager assets;

    public BaseSubScene initSubScene(Menu menu) {
        this.menu = menu;

        this.router = menu.router;
        this.assets = menu.assets;

        return this;
    }

    public void create(Stage stage) {

    }

    public void dispose() {

    }
}

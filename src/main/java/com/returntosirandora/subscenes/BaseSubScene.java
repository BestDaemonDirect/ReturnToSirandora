package com.returntosirandora.subscenes;

import java.util.Map;

import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.returntosirandora.scenes.Menu;
import com.returntosirandora.ui.DrawableManager;

public class BaseSubScene {
    public Menu menu;

    public Table root;
    public DrawableManager drawableMan;

    public BaseSubScene initSubScene(Menu menu) {
        this.menu = menu;

        this.drawableMan = new DrawableManager();
        this.root = new Table();
        this.root.setFillParent(true);

        return this;
    }

    public void show(Map<String, String> subSceneInfo) {
        this.root.setVisible(true);
    }

    public void hide() {
        this.root.setVisible(false);
    }

    public void create(Stage stage) {

    }

    public void dispose() {

    }
}

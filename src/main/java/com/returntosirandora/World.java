package com.returntosirandora;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.renderers.OrthogonalTiledMapRenderer;

public class World {
    private static float UNIT_SCALE = 6f;

    private OrthogonalTiledMapRenderer renderer;
    private TiledMap map;

    public World(FileHandle file) {
        this(file, null);
    }

    public World(FileHandle file, SpriteBatch batch) {
        map = new TmxMapLoader().load(file.path());

        if (batch == null) {
            renderer = new OrthogonalTiledMapRenderer(map, UNIT_SCALE);
        } else {
            renderer = new OrthogonalTiledMapRenderer(map, UNIT_SCALE, batch);
        }

    }

    public void setView(OrthographicCamera camera) {
        renderer.setView(camera);
    }

    public void render(int index) {
        renderer.render(new int[] { index });
    }

    public void dispose() {
        renderer.dispose();
        map.dispose();
    }
}

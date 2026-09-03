package com.returntosirandora;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;

public class World {

    private TiledMap map;

    public World(FileHandle file) {
        map = new TmxMapLoader().load(file.path());

        // TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("logic");

    }

    public TiledMap getMap() {
        return map;
    }

    public void dispose() {
        map.dispose();
    }
}

package com.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.utils.Array;
import com.returntosirandora.blocks.BaseBlock;

public class World {

    private TiledMap map;
    private Array<BaseBlock> blocks = new Array<>();

    public World(FileHandle file) {
        map = new TmxMapLoader().load(file.path());
      
    }

    private void createTiles() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("background");

        for (int x = 0; x < layer.getWidth(); x++) {
            for (int y = 0; y < layer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = layer.getCell(x, y);

                if (cell == null)
                    continue;

                TiledMapTile tile = cell.getTile();

                if (tile == null)
                    continue;

                String blockType = tile.getProperties().get("blockType", "null", String.class);

                if (blockType.equals("solid")) {
                    blocks.add(new BaseBlock(x, y));
                }
            }
        }

    }

    public Array<BaseBlock> getTiles() {
        return blocks;
    }

    public TiledMap getMap() {
        return map;
    }

    public void dispose() {
        map.dispose();
    }
}

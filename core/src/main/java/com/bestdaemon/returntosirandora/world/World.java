package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.tiles.BushTile;
import com.bestdaemon.returntosirandora.tiles.FastTile;
import com.bestdaemon.returntosirandora.tiles.SlowTile;
import com.bestdaemon.returntosirandora.tiles.SolidTile;
import com.bestdaemon.returntosirandora.tiles.TileBlock;


// TODO: Spatial Hash
public class World {
    private static final int TILE_SIZE = 64;

    private TiledMap map;
    private Array<TileBlock> blocks = new Array<>();
    

    public World(FileHandle file) {
        map = new TmxMapLoader().load(file.path());
        createTiles();

        
      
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
                    blocks.add(new SolidTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                }   

                switch (blockType) {
                    case "solid" -> blocks.add(new SolidTile(x, y, x, y));
                    case "bolid" -> blocks.add(new SolidTile(x, y, x, y, false));
                    case "fast" -> blocks.add(new FastTile());
                    case "slow" -> blocks.add(new SlowTile());
                    case "bush" -> blocks.add(new BushTile());
                
                    
                }
            }
        }

    }

    public Array<TileBlock> getTiles() {
        return blocks;
    }

    public TiledMap getMap() {
        return map;
    }

    public void dispose() {
        map.dispose();
    }
}

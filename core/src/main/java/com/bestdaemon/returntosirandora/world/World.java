package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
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



public class World {
    private static final int TILE_SIZE = 64;

    private TiledMap map;
    private final Array<TileBlock> tiles = new Array<>();
    

    public World(FileHandle mapPath) {
        TmxMapLoader.Parameters params = new TmxMapLoader.Parameters();

        params.generateMipMaps = false;
        params.textureMinFilter = Texture.TextureFilter.Nearest;
        params.textureMagFilter = Texture.TextureFilter.Nearest;

        if (mapPath.exists()){
            map = new TmxMapLoader().load(mapPath.path(), params);
            createTiles();
        }

        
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

            
                switch (blockType) {
                    case "solid" -> tiles.add(new SolidTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                    case "bolid" -> tiles.add(new SolidTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE, false));
                    case "fast" -> tiles.add(new FastTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                    case "slow" -> tiles.add(new SlowTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                    case "bush" -> tiles.add(new BushTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                
                    
                }
            }
        }

    }

    public Array<TileBlock> getTiles() {
        return tiles;
    }

    public TiledMap getMap() {
        return map;
    }

    public void dispose() {
        if (map != null) map.dispose();
    }
}

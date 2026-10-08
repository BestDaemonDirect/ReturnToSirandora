package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.objects.PointMapObject;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;


import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.returntosirandora.world.tiles.BushTile;
import com.bestdaemon.returntosirandora.world.tiles.FastTile;
import com.bestdaemon.returntosirandora.world.tiles.SlowTile;
import com.bestdaemon.returntosirandora.world.tiles.SolidTile;
import com.bestdaemon.returntosirandora.world.tiles.TileBlock;
import com.bestdaemon.utils.UPath;



public class World {
    public static final int TILE_SIZE = 64;

    public final WorldDescription description;

    private TiledMap map;
    private final Array<TileBlock> tiles = new Array<>();

    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();



    public World(WorldDescription description) {
        this.description = description;



        // Create TileMap
        TmxMapLoader.Parameters params = new TmxMapLoader.Parameters();

        params.textureMinFilter = Texture.TextureFilter.Nearest;
        params.textureMagFilter = Texture.TextureFilter.Nearest;

        FileHandle mapPath = UPath.maps(description.getTmxPath());

        if (mapPath.exists()){
            map = new TmxMapLoader().load(mapPath.path(), params);
            createTiles();
            createSpawns();
        }


        
    }

    // Get Tiles
    private void createTiles() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("tiles");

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
                    case "fast" -> tiles.add(new FastTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                    case "slow" -> tiles.add(new SlowTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));
                    case "bush" -> tiles.add(new BushTile(x * TILE_SIZE, y * TILE_SIZE, TILE_SIZE, TILE_SIZE));

                }
            }
        }

    }


    // Get points
    public void createSpawns(){
        MapLayer layer = map.getLayers().get("spawn-points");

        MapObjects objects = layer.getObjects();

        for (MapObject object : objects){
            if (object instanceof PointMapObject pointObject) {
                int typeTeam = object.getProperties().get("role", -1, Integer.class);

                switch (typeTeam){
                    case 0 -> survivalSpawns.add(pointObject.getPoint());
                    case 1 -> killerSpawns.add(pointObject.getPoint());
                    case 2 -> protectorSpawns.add(pointObject.getPoint());
                }
            }

        }
    }


    public Array<Vector2> getSurvivalSpawns(){
        return survivalSpawns;
    }

    public Array<Vector2> getProtectorSpawns(){
        return protectorSpawns;
    }

    public Array<Vector2> getKillerSpawns(){
        return killerSpawns;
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

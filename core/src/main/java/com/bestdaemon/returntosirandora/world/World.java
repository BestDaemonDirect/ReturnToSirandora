package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.PointMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;


import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ObjectSet;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;

import com.bestdaemon.returntosirandora.world.entities.tiles.FastTile;
import com.bestdaemon.returntosirandora.world.entities.tiles.SlowTile;
import com.bestdaemon.returntosirandora.world.entities.tiles.SolidTile;
import com.bestdaemon.returntosirandora.world.entities.tiles.TileBlock;
import com.bestdaemon.utils.UAssets;
import com.bestdaemon.utils.ULogs;
import com.bestdaemon.utils.UPath;



public class World {
    public static final float TILE_SIZE = 64f;

    // Map and atlas
    private TextureAtlas tileAtlas;

    private TiledMap map;


    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();

    // Objects
    private final Array<SolidTile> collisions = new Array<>();

    private final ObjectMap<String, TileBlock> tileDict = new ObjectMap<>();

    private final SpatialHash<TileBlock> staticHash = new SpatialHash<>();



    public World(WorldDescription description) {

        this.tileAtlas = UAssets.get(ContentPaths.TILE_SHEET_ATLAS, TextureAtlas.class);

        // Create TileMap
        TmxMapLoader.Parameters params = new TmxMapLoader.Parameters();

        params.textureMinFilter = Texture.TextureFilter.Nearest;
        params.textureMagFilter = Texture.TextureFilter.Nearest;

        FileHandle mapPath = UPath.maps(description.getTmxPath());

        if (mapPath.exists()){
            map = new TmxMapLoader().load(mapPath.path(), params);
            createTiles();
            createSpawns();
            creatCollisions();
        }

    }

    // Get points
    public void createSpawns(){
        MapLayer layer = map.getLayers().get("spawn-points");

        if (layer == null) return;

        for (MapObject object : layer.getObjects()){
            if (object instanceof PointMapObject pointObject) {
                int role = object.getProperties().get("role", -1, Integer.class);;

                // Defined role spawn
                switch (role){
                    case 0 -> survivalSpawns.add(pointObject.getPoint());
                    case 1 -> killerSpawns.add(pointObject.getPoint());
                    case 2 -> protectorSpawns.add(pointObject.getPoint());
                    default -> ULogs.warning(
                            pointObject.getProperties().get("id", Integer.class) + " Role is empty"
                    );
                }
            }
        }
    }

    // Get collisions
    private void creatCollisions(){
        MapLayer layer = map.getLayers().get("collisions");
        if (layer == null) return;

        for (MapObject object : layer.getObjects()){
            if (object instanceof RectangleMapObject rectangleObject){
                collisions.add(
                        new SolidTile(rectangleObject.getRectangle())
                );
            }
        }

    }

    // Get Tiles
    private void createTiles() {

        TiledMapTileLayer layer = (TiledMapTileLayer) map.getLayers().get("tiles");

        if (layer == null) return;

        for (int x = 0; x < layer.getWidth(); x++) {
            for (int y = 0; y < layer.getHeight(); y++) {
                TiledMapTileLayer.Cell cell = layer.getCell(x, y);

                if (cell == null)
                    continue;

                TiledMapTile tile = cell.getTile();

                if (tile == null)
                    continue;

                // Make Tile
                MapProperties properties = tile.getProperties();

                int zIndex = properties.get("zIndex", 0 ,Integer.class);

                float width = properties.get("rectWidth", TILE_SIZE, Float.class);
                float height = properties.get("rectHeight", TILE_SIZE, Float.class);

                float offsetX = properties.get("offsetX", 0f, Float.class);
                float offsetY = properties.get("offsetY", 0f, Float.class);

                float renderWidth = properties.get("renderWidth", TILE_SIZE, Float.class);
                float renderHeight = properties.get("renderHeight", TILE_SIZE, Float.class);

                String regionName = properties.get("region", String.class);
                String blockType = properties.get("blockType", "null", String.class);

                TextureRegion region = tileAtlas.findRegion(regionName);
            
                TileBlock tileBlock = switch (blockType) {
                    case "none" -> new TileBlock(x * TILE_SIZE, y * TILE_SIZE, width, height);
                    case "fast" -> new FastTile(x * TILE_SIZE, y * TILE_SIZE, width, height);
                    case "slow" -> new SlowTile(x * TILE_SIZE, y * TILE_SIZE, width, height);

                    default -> null;
                };

                if (tileBlock != null) {
                    tileBlock.setContent(region, renderWidth, renderHeight, offsetX, offsetY, zIndex);
                    staticHash.putEntity(tileBlock);
                    tileDict.put(tileBlock.getGroup(), tileBlock);

                }

            }
        }
    }




    // Spawn points
    public Array<Vector2> getSurvivalSpawns(){
        return survivalSpawns;
    }

    public Array<Vector2> getProtectorSpawns(){
        return protectorSpawns;
    }

    public Array<Vector2> getKillerSpawns(){
        return killerSpawns;
    }


    // World objects
    public ObjectMap<String, TileBlock> getTileDict(){
        return tileDict;
    }

    public Array<SolidTile> getCollisions(){
        return collisions;
    }

    public int getStaticHashId(float x, float y){
        return staticHash.getId(x, y);
    }


    public Array<TileBlock> getNearbyStatic(float x, float y, int radius) {
        return staticHash.getEntities(x, y, radius);
    }


    // This is map
    public TiledMap getMap() {
        return map;
    }

    // Disposing
    public void dispose() {
        if (map != null) map.dispose();
    }
}

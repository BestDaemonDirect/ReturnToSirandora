package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.PointMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.TmxMapLoader;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;


import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;

import com.bestdaemon.returntosirandora.world.entities.tiles.FastTile;
import com.bestdaemon.returntosirandora.world.entities.tiles.SlowTile;
import com.bestdaemon.returntosirandora.world.entities.tiles.TileBlock;

import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;



public class World {
    public static final float TILE_SIZE = 64f;

    // Map and atlas
    private TextureAtlas tileAtlas;

    private TiledMap map;


    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();

    // Characters
    private final Array<Character> characters = new Array<>();

    // Objects
    private final Array<Rectangle> rects = new Array<>();

    private final ObjectMap<String, TileBlock> tileDict = new ObjectMap<>();

    private final SpatialHash<TileBlock> staticHash = new SpatialHash<>();

    // Size
    public int mapWidth = 1000;
    public int mapHeight = 1000;


    public World(WorldDescription description) {

        tileAtlas = GameAssets.instance.getAtlas("tile-sheet");

        // Create TileMap
        TmxMapLoader.Parameters params = new TmxMapLoader.Parameters();

        params.textureMinFilter = Texture.TextureFilter.Nearest;
        params.textureMagFilter = Texture.TextureFilter.Nearest;

        FileHandle mapPath = Path.maps(description.getTmxPath());

        if (mapPath.exists()){
            map = new TmxMapLoader().load(mapPath.path(), params);
            MapProperties mapProper = map.getProperties();

            mapWidth = mapProper.get("width", Integer.class) * mapProper.get("tilewidth", Integer.class);
            mapHeight = mapProper.get("height", Integer.class) * mapProper.get("tileheight", Integer.class);

            createTiles();
            createSpawns();
            creatCollisions();
        } else {
            Logs.error("World", mapPath + " does not exists");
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
                    default -> Logs.warning(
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

                rects.add(rectangleObject.getRectangle());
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


    // Characters
    public void setCharacters(Array<Character> characters){
        this.characters.clear();
        this.characters.addAll(characters);
    }

    public Array<Character> getCharacters(){
        return characters;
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


    public Array<Rectangle> getRects(){
        return rects;
    }

    // Spatial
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

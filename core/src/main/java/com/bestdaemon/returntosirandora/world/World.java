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
import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.PixscapeAPI;


public class World {
    public static final float TILE_SIZE = 64f;

    // Map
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
    private int mapWidth = 1000;
    private int mapHeight = 1000;


    public World(WorldDescription description, PixscapeAPI api) {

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
            createSpawnpoints(api);
            creatCollisions();
        } else {
            Logs.error("World", mapPath + " does not exists");
        }

    }

    /// New spawn points
    private void createSpawnpoints(PixscapeAPI api){
        for (EntityRef point : api.entities().findAllByLayerName("spawns")){
            int role = point.properties().getInt("role", -1);

            switch (role){
                case 0 -> survivalSpawns.add(point.transform().xy());
                case 1 -> killerSpawns.add(point.transform().xy());
                case 2 -> protectorSpawns.add(point.transform().xy());
                default -> Logs.warning("role is not defined: " + point.stableId());
            }
        }
    }



    /// Get collisions
    private void creatCollisions(){
        MapLayer layer = map.getLayers().get("collisions");
        if (layer == null) return;

        for (MapObject object : layer.getObjects()){
            if (object instanceof RectangleMapObject rectangleObject){

                rects.add(rectangleObject.getRectangle());
            }
        }
    }

    /// Get Tiles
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

                float width = properties.get("rectWidth", TILE_SIZE, Float.class);
                float height = properties.get("rectHeight", TILE_SIZE, Float.class);

                float offsetX = properties.get("offsetX", 0f, Float.class);
                float offsetY = properties.get("offsetY", 0f, Float.class);

                float renderWidth = properties.get("renderWidth", TILE_SIZE, Float.class);
                float renderHeight = properties.get("renderHeight", TILE_SIZE, Float.class);

                String blockType = properties.get("blockType", "null", String.class);

                TileBlock tileBlock = switch (blockType) {
                    case "none" -> new TileBlock(x * TILE_SIZE, y * TILE_SIZE, width, height);
                    case "fast" -> new FastTile(x * TILE_SIZE, y * TILE_SIZE, width, height);
                    case "slow" -> new SlowTile(x * TILE_SIZE, y * TILE_SIZE, width, height);

                    default -> null;
                };

                if (tileBlock != null) {
                    tileBlock.setContent(renderWidth, renderHeight, offsetX, offsetY);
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

    public Array<Character> characters(){
        return characters;
    }

    public int mapWidth(){return mapWidth;}
    public int mapHeight(){return mapHeight;}


    // Spawn points
    public Array<Vector2> survivalSpawns(){
        return survivalSpawns;
    }
    public Array<Vector2> protectorSpawns(){
        return protectorSpawns;
    }
    public Array<Vector2> killerSpawns(){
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
}

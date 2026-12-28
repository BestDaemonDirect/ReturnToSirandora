package com.bestdaemon.returntosirandora.descriptions;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.utils.JsonUtils;

public class WorldDescription extends Description {
    private String mapId;
    private String musicId;
    private String sceneId;

    private int activeLayer;

    private final float minX, minY;
    private final float maxX, maxY;
    private final float cameraZoom;


    public WorldDescription() {
        super(true);

        activeLayer = 0;
        minX = minY = 0;
        maxX = maxY = 1000;

        cameraZoom = 0.3f;

    }

    public WorldDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        mapId = jsonMeta.getStr("mapId");
        musicId = jsonMeta.getStr("musicId");
        sceneId = jsonMeta.getStr("sceneId");

        if (mapId == null){
            isNull = true;
        }

        cameraZoom = jsonMeta.getFloat("cameraZoom", 0.3f);
        activeLayer = jsonMeta.getInt("activeLayer", 0);

        minX = jsonMeta.getFloat("minX", 0);
        maxX = jsonMeta.getFloat("maxX", 1000);

        minY = jsonMeta.getFloat("minY", 0);
        maxY = jsonMeta.getFloat("maxY", 1000);

    }

    public float minX(){return minX;}
    public float maxX(){return maxX;}

    public float minY(){return minY;}
    public float maxY(){return maxY;}

    public int activeLayer(){
        return activeLayer;
    }

    public float cameraZoom(){
        return cameraZoom;
    }

    public String sceneId(){
        return sceneId;
    }

    public String musicId(){
        return musicId;
    }

    public String getId() {
        return mapId;
    }

    public String toString(){
        return String.format("<%s:%s>", getClass().getSimpleName(), mapId);
    }
}

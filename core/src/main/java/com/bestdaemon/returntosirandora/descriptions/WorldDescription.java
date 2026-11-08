package com.bestdaemon.returntosirandora.descriptions;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.utils.JsonUtils;

public class WorldDescription extends Description {
    private String mapId;

    private String tmxPath = "none";
    private String worldThemeId = ContentPaths.NOT_BETTER_ID;

    private float minX, minY;
    private float maxX, maxY;
    private float tileSize;
    private float cameraZoom;


    public WorldDescription() {
        super(true);

        minX = minY = 0;
        maxX = maxY = 1000;

        tileSize = 16f;
        cameraZoom = 0.3f;

    }

    public WorldDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        mapId = jsonMeta.getStr("mapId");

        if (mapId == null){
            isNull = true;
        }

        tileSize = jsonMeta.getFloat("tileSize", 16f);
        cameraZoom = jsonMeta.getFloat("cameraZoom", 0.3f);

        minX = jsonMeta.getFloat("minX", 0);
        maxX = jsonMeta.getFloat("maxX", 1000);

        minY = jsonMeta.getFloat("minY", 0);
        maxY = jsonMeta.getFloat("maxY", 1000);

        tmxPath = jsonMeta.getStr("tmx", "none");
        worldThemeId = jsonMeta.getStr("worldTheme", ContentPaths.NOT_BETTER_ID);

    }

    public float minX(){return minX;}
    public float maxX(){return maxX;}

    public float minY(){return minY;}
    public float maxY(){return maxY;}

    public float tileSize(){return tileSize;}
    public float cameraZoom(){return cameraZoom;}

    public String getId() {
        return mapId;
    }

    public String tmxPath() {
        return tmxPath;
    }

    public String worldTheme() {
        return worldThemeId;
    }

}

package com.bestdaemon.returntosirandora.descriptions;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.content.ContentPaths;
import com.bestdaemon.utils.JsonUtils;

public class WorldDescription extends Description {
    private String mapId;

    private String tmxPath = ContentPaths.STRING_NULL_TMX;
    private String worldThemeId = ContentPaths.NOT_BETTER_ID;


    public WorldDescription() {
        super(true);
    }

    public WorldDescription(FileHandle jsonMetaPath) {
        super(false);
        
        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        this.mapId = jsonMeta.getStr("mapId");
        if (this.mapId == null){
            isNull = true;
        }

        this.tmxPath = jsonMeta.getStr("path.tmx", ContentPaths.STRING_NULL_TMX);
        this.worldThemeId = jsonMeta.getStr("path.worldTheme", ContentPaths.NOT_BETTER_ID);

    }


    public String getId() {
        return mapId;
    }

    public String getTmxPath() {
        return tmxPath;
    }

    public String getWorldThemeId() {
        return worldThemeId;
    }

}

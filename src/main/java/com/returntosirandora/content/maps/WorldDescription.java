package com.returntosirandora.content.maps;

import com.badlogic.gdx.files.FileHandle;
import com.returntosirandora.Johnson;

public class WorldDescription {
    private boolean isNull = false;
    private String mapId;

    private String tmxPath;
    private String worldThemePath;

    public WorldDescription() {
        this.isNull = true;
    }

    public WorldDescription(String stubId) {
        this.mapId = stubId;
    }

    public WorldDescription(FileHandle jsonMetaPath) {
        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.mapId = jsonMeta.get("mapId", String.class, "null");
        this.tmxPath = jsonMeta.get("path.tmx", String.class);
        this.worldThemePath = jsonMeta.get("path.worldTheme", String.class);
    }

    public boolean isNull() {
        return isNull;
    }

    public String getId() {
        return mapId;
    }

    public String getTmxPath() {
        return tmxPath;
    }

    public String getWorldThemePath() {
        return worldThemePath;
    }
}

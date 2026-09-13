package com.bestdaemon.returntosirandora.content.maps;

import java.util.HashMap;

import com.bestdaemon.returntosirandora.utils.ULogs;
import com.bestdaemon.returntosirandora.utils.UPath;

public class Maps {
    public static MapDescription FALLEN_GARDEN;
    public static MapDescription CASTLE;

    // Main
    private static final HashMap<String, MapDescription> WORLDS = new HashMap<>();
    private static final MapDescription NULL_WORLD = new MapDescription();

    public static void init() {
        FALLEN_GARDEN = register(new MapDescription(UPath.meta("maps/fallen-garden.json")));
        CASTLE = register(new MapDescription(UPath.meta("maps/castle.json")));
    }

    private static MapDescription register(MapDescription world) {
        if (!world.isNull() || world.getId().equals("null")) {
            WORLDS.put(world.getId(), world);
        } else {
            ULogs.warning("World is null");
        }

        return world;
    }

    public static MapDescription get(String mapId) {
        return WORLDS.getOrDefault(mapId, NULL_WORLD);
    }
}

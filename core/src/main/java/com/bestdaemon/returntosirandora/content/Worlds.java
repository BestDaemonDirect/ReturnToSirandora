package com.bestdaemon.returntosirandora.content;

import java.util.HashMap;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.utils.JarUtils;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class Worlds {

    public static final WorldDescription NULL_WORLD = new WorldDescription();

    private static final HashMap<String, WorldDescription> WORLDS = new HashMap<>();

    public static void init() {
        FileHandle directory = Path.meta("maps");

        for (FileHandle file : JarUtils.list(directory)) {
            if (file.isDirectory() || !file.extension().equalsIgnoreCase("json")) {
                continue;
            }

            register(file);
        }

        Logs.info("Worlds", "Loaded " + WORLDS.size() + " worlds.");
    }

    private static void register(FileHandle file) {
        WorldDescription world = new WorldDescription(file);

        if (world.isNull()){
            Logs.warning("Worlds", "Id is Null: " + file.path());
            return;
        }

        if (WORLDS.containsKey(world.getId())){
            Logs.warning("Worlds", world + " already exists.");
            return;
        }


        WORLDS.put(world.getId(), world);
    }

    public static boolean isLoaded() {
        return !WORLDS.isEmpty();
    }

    public static WorldDescription get(String mapId) {
        return WORLDS.getOrDefault(mapId, NULL_WORLD);
    }
}

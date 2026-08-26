package com.returntosirandora;

import java.io.Reader;
import java.io.Writer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import java.util.HashMap;

import com.badlogic.gdx.files.FileHandle;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import com.returntosirandora.core.protocol.SettingsInterface;

/*

Johnson methods


1. get(String key, Class<T> type) - give value
2. get(String key, Class<T> type, T defaultValue) - give value if null returns default
3. getSet(String key, Class<T> type, T defaultValue) - set and get value


# For external [APPDATA]
Johnson settings = new Johnson("config/settings.json") # We can use [get, get, set, getSet] and also saveData

# For internal [JAR, EXE, APK]
Johnson gdxSettings = new Johnson(paths.getConfig("characters/killers/fred.json")) 


*/
public class Johnson implements SettingsInterface {

    private Path filePath;

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private HashMap<String, Object> gsonDict;

    // Internal
    public Johnson(FileHandle filePath) {
        try (Reader reader = filePath.reader()) {
            gsonDict = gson.fromJson(reader, new TypeToken<HashMap<String, Object>>() {
            }.getType());

            if (gsonDict == null) {
                gsonDict = new HashMap<>();
            }

        } catch (IOException e) {
            e.printStackTrace();
            gsonDict = new HashMap<>();
        }
    }

    // External
    public Johnson(String filePath) {
        this.filePath = Path.of(filePath);

        try (Reader reader = Files.newBufferedReader(this.filePath)) {
            gsonDict = gson.fromJson(reader, new TypeToken<HashMap<String, Object>>() {
            }.getType());

            if (gsonDict == null) {
                gsonDict = new HashMap<>();
            }

        } catch (IOException e) {
            e.printStackTrace();
            gsonDict = new HashMap<>();
        }
    }

    @Override
    public void saveData() {
        try {
            Path parent = filePath.getParent();

            if (parent != null) {
                Files.createDirectories(parent);
            }

            try (Writer writer = Files.newBufferedWriter(filePath)) {
                gson.toJson(gsonDict, writer);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public <T> T getSet(String key, Class<T> type, T defaultValue) {
        T value = get(key, type);

        if (value == null) {
            set(key, defaultValue);
            return defaultValue;
        }

        return value;
    }

    @Override
    public <T> T get(String key, Class<T> type) {
        Object value = gsonDict.get(key);

        if (value == null) {
            return null;
        }

        return gson.fromJson(gson.toJson(value), type);
    }

    @Override
    public <T> T get(String key, Class<T> type, T defaultValue) {
        T value = get(key, type);

        return value != null ? value : defaultValue;
    }

    @Override
    public void set(String key, Object value) {
        gsonDict.put(key, value);
    }

}

package com.bestdaemon.returntosirandora.utils;

import java.io.Reader;
import java.util.HashMap;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter.OutputType;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class Johnson {
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    private HashMap<String, Object> gsonDict;

    private static Json getJson() {
        Json json = new Json();
        json.setOutputType(OutputType.json);

        return json;
    }

    public static void toJson(Object object, Class<?> type, FileHandle file) {
        Json json = getJson();

        String contents;

        if (type != null) {
            contents = json.prettyPrint(json.toJson(object, type), 40);
        } else {
            contents = json.prettyPrint(json.toJson(object), 40);
        }

        file.parent().mkdirs();
        file.writeString(contents, false, "UTF-8");

    }

    public static <T> T fromJson(Class<T> type, FileHandle file) {
        Json json_ = getJson();

        return json_.fromJson(type, file.readString("UTF-8"));
    }



    public Johnson(FileHandle file){
        try (Reader reader = file.reader()) {
            gsonDict = gson.fromJson(reader, new TypeToken<HashMap<String, Object>>() {
            }.getType());

            if (gsonDict == null) {
                gsonDict = new HashMap<>();
            }

        } catch (Exception e) {
            e.printStackTrace();
            gsonDict = new HashMap<>();
        }
    }

    public int getInt(String name){
        return get(name, Integer.class);
    }

    public int getInt(String name, int defaultValue){
        return get(name, Integer.class, defaultValue);
    }

    public float getFloat(String name){
        return get(name, Float.class);
    }

    public float getFloat(String name, float defaultValue){
        return get(name, Float.class, defaultValue);
    }

    public boolean getBool(String name){
        return get(name, Boolean.class);
    }

    public boolean getBool(String name, boolean defaultValue){
        return get(name, Boolean.class, defaultValue);
    }

    public String getStr(String name){
        return get(name, String.class);
    }

    public String getStr(String name, String defaultValue){
        return get(name, String.class, defaultValue);
    }

    public <T> T get(String name, Class<T> type) {
        Object value = gsonDict.get(name);

        if (value == null) {
            return null;
        }

        return gson.fromJson(gson.toJson(value), type);
    }

    public <T> T get(String name, Class<T> type, T defaultValue) {
        T value = get(name, type);

        return value != null ? value : defaultValue;
    }

    

}

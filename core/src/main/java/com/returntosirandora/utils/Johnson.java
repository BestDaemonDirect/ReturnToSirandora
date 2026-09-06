package com.returntosirandora.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

public class Johnson {
    private JsonValue json;

    private static Json getJson() {
        Json json = new Json();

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

    // Internal
    public Johnson(FileHandle filePath) {
        json = new JsonReader().parse(filePath);
    }

    public int getInt(String name) {
        return getInt(name, 0);
    }

    public int getInt(String name, int defaultValue) {
        return json.getInt(name, defaultValue);
    }

    public float getFloat(String name) {
        return getFloat(name, 0);
    }

    public float getFloat(String name, float defaultValue) {
        return json.getFloat(name, defaultValue);
    }

    public String getStr(String name) {
        return getStr(name, null);
    }

    public String getStr(String name, String defaultValue) {
        return json.getString(name, defaultValue);
    }

    public boolean getBool(String name) {
        return getBool(name, false);
    }

    public boolean getBool(String name, boolean defaultValue) {
        return json.getBoolean(name, defaultValue);
    }

    public <T extends Enum<T>> T getEnum(String name, Class<T> enumType) {
        return Enum.valueOf(enumType, json.getString(name));
    }

    public <T extends Enum<T>> T getEnum(String name, Class<T> enumType, T defaultValue) {
        if (!json.has(name)) {
            return defaultValue;
        }

        return Enum.valueOf(enumType, json.getString(name));
    }

}

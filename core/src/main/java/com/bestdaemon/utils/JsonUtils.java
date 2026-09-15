package com.bestdaemon.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;

public class JsonUtils {
    private final JsonValue root;

    public JsonUtils(FileHandle file){
        root = new JsonReader().parse(file);
    }

    public JsonValue getValue(String name) {
        return root.get(name);
    }

    public String getStr(String name) {
        return getStr(name, null);
    }

    public String getStr(String name, String defaultValue) {
        JsonValue value = getValue(name);
        return value == null ? defaultValue : value.asString();
    }

    public int getInt(String name) {
        return getInt(name, 0);
    }

    public int getInt(String name, int defaultValue) {
        JsonValue value = getValue(name);
        return value == null ? defaultValue : value.asInt();
    }

    public float getFloat(String name) {
        return getFloat(name, 0f);
    }

    public float getFloat(String name, float defaultValue) {
        JsonValue value = getValue(name);
        return value == null ? defaultValue : value.asFloat();
    }

    public boolean getBool(String name) {
        return getBool(name, false);
    }

    public boolean getBool(String name, boolean defaultValue) {
        JsonValue value = getValue(name);
        return value == null ? defaultValue : value.asBoolean();
    }
}

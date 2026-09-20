package com.bestdaemon.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.JsonWriter.OutputType;

public class JsonUtils {
    private static final String CHARSET = "UTF-8";
    private final JsonValue root;

    // Safe and Load
    private static Json getJson() {
        Json json = new Json();
        json.setOutputType(OutputType.json);

        return json;
    }

    public static void toJson(Object object, Class<?> type, FileHandle file) {
        Json json = getJson();

        String contents = json.prettyPrint(json.toJson(object, type), 40);
        
        file.parent().mkdirs();
        file.writeString(contents, false, CHARSET);

    }

    public static <T> T fromJson(Class<T> type, FileHandle file) {
        Json json = getJson();

        return json.fromJson(type, file.readString(CHARSET));
    }


    // Check meta or something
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

    public <T extends Enum<T>> T getEnum(String name, Class<T> enumType) {
        return getEnum(name, enumType, null);
    }

    public <T extends Enum<T>> T getEnum(String name, Class<T> enumType, T defaultValue) {
        JsonValue value = getValue(name);
        if (value == null || value.isNull()) {
            return defaultValue;
        }
        
        try {
            return getJson().readValue(enumType, value);
        } catch (Exception e) {
            return defaultValue; 
        }
    }
}

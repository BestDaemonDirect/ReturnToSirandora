package com.bestdaemon.utils;


import com.badlogic.gdx.utils.ObjectMap;

public class Utils {
    public static <T extends Enum<T>> T getEnum(String name, Class<T> enumClass, T defaultValue){
        if (name == null){
            return defaultValue;
        }

        try {
            return Enum.valueOf(enumClass, name);
        } catch (IllegalArgumentException exc){
            return defaultValue;
        }
    }



    public static Object getObjectFromString(String className, ObjectMap<String, Object> args){
        try {
            Class<?> clazz = Class.forName(className);

            return clazz.getDeclaredConstructor().newInstance(args);

        } catch (ReflectiveOperationException exc) {
            Logs.warning(className + " does not exists!");
            return null;
        }
    }


}

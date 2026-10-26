package com.bestdaemon.utils;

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


    /*
    public static <T> T getObjectFromString(String className, Class<T> tClass){
        try {
            Class<?> clazz = Class.forName(className);

            return clazz.getDeclaredConstructor().newInstance();

        } catch (ClassNotFoundException | NoSuchMethodException | IllegalAccessException exc) {
            return null;
        }
    }*/


}

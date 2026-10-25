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


    // Soon!
    public static void loadClassFromString(){

    }
}

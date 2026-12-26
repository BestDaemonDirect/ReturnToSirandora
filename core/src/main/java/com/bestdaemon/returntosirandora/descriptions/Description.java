package com.bestdaemon.returntosirandora.descriptions;



public class Description {
    protected boolean isNull;

    public Description(){
        isNull = true;
    }

    public Description(boolean isNull){
        this.isNull = isNull;
    }

    public boolean isNull(){
        return isNull;
    }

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
}
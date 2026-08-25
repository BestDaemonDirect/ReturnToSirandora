package com.returntosirandora.utils;

import com.badlogic.gdx.Gdx;

public class ULogs {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";

    public static void info(String message) {
        Gdx.app.log(CYAN + "info" + RESET, GREEN + message + RESET);
    }

    public static void info(String tag, String message) {
        Gdx.app.log(BLUE + tag + RESET, GREEN + message + RESET);
    }

    public static void warning(String message) {
        Gdx.app.log(YELLOW + "warning" + RESET, YELLOW + message + RESET);
    }

    public static void error(String message) {
        Gdx.app.error(RED + "error" + RESET, RED + message + RESET);
    }

}

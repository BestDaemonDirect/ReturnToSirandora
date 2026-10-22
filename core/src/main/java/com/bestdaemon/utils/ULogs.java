package com.bestdaemon.utils;

import com.badlogic.gdx.Gdx;

public class ULogs {
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";

    private ULogs() {
    }

    public static void info(String message) {
        info("info", message);
    }

    public static void info(String tag, String message) {
        Gdx.app.log(BLUE + tag + RESET, GREEN + message + RESET);
    }

    public static void warning(String message) {
        warning("warning", message);
    }

    public static void warning(String tag, String message) {
        Gdx.app.log(YELLOW + tag + RESET, YELLOW + message + RESET);
    }

    public static void error(String message) {
        error("error", message);
    }

    public static void error(String tag, String message) {
        Gdx.app.error(RED + tag + RESET, RED + message + RESET);
    }

}

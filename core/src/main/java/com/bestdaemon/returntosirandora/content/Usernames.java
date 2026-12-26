package com.bestdaemon.returntosirandora.content;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.bestdaemon.utils.JsonUtils;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class Usernames {
    private static int LIMIT_LENGTH;

    private static final Array<String> USERNAMES = new Array<>();
    private static final Array<String> AVAILABLE = new Array<>();

    public static void init(){
        FileHandle file = Path.meta("usernames.json");

        if (!file.exists() || file.isDirectory()){
            Logs.warning("Usernames", "usernames.json not found.");
            return;
        }

        JsonUtils jsonMeta = new JsonUtils(file);
        JsonValue usernames = jsonMeta.getValue("usernames");
        LIMIT_LENGTH = jsonMeta.getInt("length", 25);

        if (usernames == null || !usernames.isArray()) {
            Logs.warning("Usernames", "Invalid usernames.json format.");
            return;
        }

        USERNAMES.clear();

        for (JsonValue value : usernames) {
            if (!value.isString()) continue;

            String username = value.asString();

            if (!username.isBlank() && isNotBigger(username)) {
                USERNAMES.add(value.asString());
            }
        }

        reset();

        Logs.info("Usernames", "Loaded " + USERNAMES.size + " usernames.");
    }

    public static float limitLength(){
        return LIMIT_LENGTH;
    }

    public static boolean hasInUsernames(String username){
        return USERNAMES.contains(username, false);
    }

    public static boolean isNotBigger(String username){
        return username.length() <= LIMIT_LENGTH;
    }

    public static String generateUsername() {
        if (AVAILABLE.isEmpty()) {
            return "Player" + MathUtils.random(1000, 9999);
        }

        int index = MathUtils.random(AVAILABLE.size - 1);

        return AVAILABLE.removeIndex(index);
    }

    public static void reset() {
        AVAILABLE.clear();
        AVAILABLE.addAll(USERNAMES);
    }
}

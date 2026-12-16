package com.bestdaemon.returntosirandora.content;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.bestdaemon.utils.JsonUtils;
import com.bestdaemon.utils.Logs;
import com.bestdaemon.utils.Path;

public class Usernames {

    private static final Array<String> USERNAMES = new Array<>();
    private static final Array<String> AVAILABLE = new Array<>();
    private static final Array<String> USED = new Array<>();

    public static void init(){
        FileHandle file = Path.meta("usernames.json");

        if (!file.exists() || file.isDirectory()){
            Logs.warning("Usernames", "usernames.json not found.");
            return;
        }

        JsonUtils jsonMeta = new JsonUtils(file);
        JsonValue usernames = jsonMeta.getValue("usernames");

        if (usernames == null || !usernames.isArray()) {
            Logs.warning("Usernames", "Invalid usernames.json format.");
            return;
        }

        USERNAMES.clear();

        for (JsonValue value : usernames) {
            if (value.isString() && !value.asString().isBlank()) {
                USERNAMES.add(value.asString());
            }
        }

        clear();

        Logs.info("Usernames", "Loaded " + USERNAMES.size + " usernames.");
    }


    public static boolean hasInUsernames(String username){
        return USERNAMES.contains(username, true);
    }

    public static String generateUsername() {
        if (AVAILABLE.isEmpty()) {
            return "Player" + MathUtils.random(1000, 9999);
        }

        int index = MathUtils.random(AVAILABLE.size - 1);

        String username = AVAILABLE.removeIndex(index);
        USED.add(username);

        return username;
    }

    public static void clear() {
        AVAILABLE.clear();
        AVAILABLE.addAll(USERNAMES);
        USED.clear();
    }
}

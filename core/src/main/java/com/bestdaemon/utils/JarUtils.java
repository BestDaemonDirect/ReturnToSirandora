package com.bestdaemon.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Array;
import java.io.File;
import java.util.Collections;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;

public class JarUtils {
    public static Array<FileHandle> list(FileHandle dir) {
        if (dir.isDirectory()) {
            return new Array<>(dir.list());
        }


        Array<FileHandle> result = new Array<>();
        String prefix = dir.path() + "/";
        try {
            File source = new File(JarUtils.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            try (JarFile jar = new JarFile(source)) {
                for (JarEntry entry : Collections.list(jar.entries())) {
                    String name = entry.getName();
                    if (!entry.isDirectory() && name.startsWith(prefix)
                            && name.indexOf('/', prefix.length()) < 0) {
                        result.add(Gdx.files.internal(name));
                    }
                }
            }
        } catch (Exception e) {
            Logs.warning("JarUtils", "Cannot list " + prefix + ": " + e);
        }
        return result;
    }
}
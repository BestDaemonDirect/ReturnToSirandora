package com.bestdaemon.utils;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import games.pixscape.runtime.engine.PixscapeEngine;
import games.pixscape.runtime.service.AtlasRuntimeService;

public class PixscapeUtils {

    // Thanks to Laurent!!!
    public static void applyNearestFiltering(PixscapeEngine engine) {
        AtlasRuntimeService service = engine.getAtlasRuntimeService();
        String tag = engine.getCurrentSceneAtlasTag();
        TextureAtlas atlas = service.getAtlas(tag);

        for (Texture texture : AtlasRuntimeService.getPageTextures(atlas)) {
            texture.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
        }

        AtlasRuntimeService.TextureArrayBundle bundle = service.bundle(tag);
        bundle.textureArray.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
    }
}

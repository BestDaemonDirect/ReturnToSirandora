package com.returntosirandora.core.protocol;

import com.badlogic.gdx.assets.AssetManager;
import com.returntosirandora.Johnson;

public interface ApplicationInterface {
    public RouterInterface getRouter();

    public AssetManager getAssets();

    public Johnson getSettings();

}

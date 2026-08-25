package com.returntosirandora.core.protocol;

import com.badlogic.gdx.assets.AssetManager;

public interface ApplicationInterface {
    public RouterInterface getRouter();

    public AssetManager getAssets();

    public SettingsInterface getSettings();

    public void exit();

    public void clear(float r, float g, float b);
}

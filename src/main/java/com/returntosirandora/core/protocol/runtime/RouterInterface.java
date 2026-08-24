package com.returntosirandora.core.protocol.runtime;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface RouterInterface {
    public void redirectingTo(String sceneName);

    public void redirectingTo(String sceneName, Map<String, String> dictInformation);

    public String getName();

    public List<String> getAllScenes();

    public Map<String, String> getSceneData();
}

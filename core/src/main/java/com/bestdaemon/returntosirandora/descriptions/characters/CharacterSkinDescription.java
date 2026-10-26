package com.bestdaemon.returntosirandora.descriptions.characters;


import com.bestdaemon.returntosirandora.descriptions.Description;

public class CharacterSkinDescription extends Description {

    private final String skinName;
    private final String skinAtlasPath;
    private final int skinCost;



    public CharacterSkinDescription(String name, String atlasPath, int cost){
        super(false);


        skinName = name;
        skinAtlasPath = atlasPath;
        skinCost = cost;
    }


    public String getName() {
        return skinName;
    }

    public int getCost() {
        return skinCost;
    }


    public String getAtlasPath() {
        return skinAtlasPath;
    }

    @Override
    public String toString() {
        return "<" + skinName + " " + skinCost + ">";
    }

}

package com.bestdaemon.returntosirandora.descriptions.characters;


import com.bestdaemon.returntosirandora.game.RTSDescription;

public class CharacterSkinDescription extends RTSDescription {
    public enum SkinCategory {
        NONE,
        COMMON,
        RARE,
        EPIC;
    }
    

    private final String skinName;
    private final String skinAtlasPath;
    private final int skinCost;


    private final SkinCategory skinCategory = SkinCategory.NONE;


    public CharacterSkinDescription(String name, String atlasPath, int cost){
        super(false);

        this.skinName = name;
        this.skinAtlasPath = atlasPath;
        this.skinCost = cost;
    }


    public String getSkinName() {
        return skinName;
    }

    public int getSkinCost() {
        return skinCost;
    }

    public SkinCategory getCategory() {
        return skinCategory;
    }

    public String getAtlasPath() {
        return skinAtlasPath;
    }

    @Override
    public String toString() {
        return "<" + skinName + " " + skinCost + ">";
    }

}

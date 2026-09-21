package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.game.interfaces.Description;
import com.bestdaemon.utils.JsonUtils;

public class CharacterSkinDescription extends Description{
    public enum SkinCategory {
        NONE,
        COMMON,
        RARE,
        EPIC;
    }
    


    private String chrId;
    private String skinId;

    private String chrSkinName = "NULL SKIN";
    private int chrSkinCost;

    private String chrAtlasPath;
    private SkinCategory chrSkinCategory = SkinCategory.COMMON;

    public CharacterSkinDescription() {
        super(true);
    }

    public CharacterSkinDescription(String stubChrId, String skinId) {
        super(false);

        this.chrId = stubChrId;
        this.skinId = skinId;

        this.chrSkinName = "UNNAMED: " + stubChrId;
    }

    public CharacterSkinDescription(FileHandle jsonMetaPath, String skinId) {
        super(false);

        JsonUtils jsonMeta = new JsonUtils(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");

        this.skinId = skinId;

        if (this.skinId == null){
            this.isNull = true;
        }

        this.chrSkinName = jsonMeta.getStr("name", "Unnamed");
        this.chrSkinCost = jsonMeta.getInt("cost", 0);
        this.chrAtlasPath = jsonMeta.getStr("path.atlas");
        this.chrSkinCategory = jsonMeta.getEnum("category", SkinCategory.class, SkinCategory.NONE);

    }


    public String getChrId() {
        return chrId;
    }

    public String getId() {
        return skinId;
    }

    public String getSkinName() {
        return chrSkinName;
    }

    public int getSkinCost() {
        return chrSkinCost;
    }

    public SkinCategory getCategory() {
        return chrSkinCategory;
    }

    public String getAtlasPath() {
        return chrAtlasPath;
    }

    @Override
    public String toString() {
        return "<" + chrSkinName + " - " + skinId + ">";
    }

}

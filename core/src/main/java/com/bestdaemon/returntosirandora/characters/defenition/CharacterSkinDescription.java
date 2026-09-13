package com.bestdaemon.returntosirandora.characters.defenition;

import com.badlogic.gdx.files.FileHandle;
import com.bestdaemon.returntosirandora.characters.enums.SkinCategory;
import com.bestdaemon.returntosirandora.utils.Johnson;

public class CharacterSkinDescription {
    private static int count = 0;
    private final int chrSkinId;
    private boolean isNull = false;

    private String chrId;

    private String chrSkinName;
    private int chrSkinCost;

    private String chrAtlasPath;
    private SkinCategory chrSkinCategory;

    public CharacterSkinDescription() {
        this.isNull = true;
        this.chrSkinId = -1;
        this.chrSkinName = "NULL SKIN";
        this.chrSkinCost = 0;
        this.chrSkinCategory = SkinCategory.COMMON;
    }

    public CharacterSkinDescription(String stubChrId) {
        this.chrSkinId = count++;

        this.chrId = stubChrId;

        this.chrSkinName = "UNNAMED: " + stubChrId;
        this.chrSkinCost = 0;
        this.chrSkinCategory = SkinCategory.COMMON;
    }

    public CharacterSkinDescription(FileHandle jsonMetaPath) {
        this.chrSkinId = count++;

        Johnson jsonMeta = new Johnson(jsonMetaPath);

        this.chrId = jsonMeta.getStr("ref.chrId");

        this.chrSkinName = jsonMeta.getStr("name", "NOT NULL SKIN");
        this.chrSkinCost = jsonMeta.getInt("cost", 0);
        this.chrAtlasPath = jsonMeta.getStr("path.atlas");
        this.chrSkinCategory = jsonMeta.get("category", SkinCategory.class, SkinCategory.COMMON);

    }

    public boolean isNull() {
        return isNull;
    }

    public String getChrId() {
        return chrId;
    }

    public int getId() {
        return chrSkinId;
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
        return "<" + chrSkinName + " - " + chrSkinId + ">";
    }

}

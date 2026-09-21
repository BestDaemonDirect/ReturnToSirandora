package com.bestdaemon.returntosirandora.content.titles;

public class Title {
    public static enum TitleType {
        CHARACTER,
        RARE
    }

    private static int count = 0;
    private int titleId;

    private String chrId;
    private String titleName;
    private TitleType titleType;

    public Title(String titleName, TitleType titleType) {
        this.titleId = count++;

        this.titleName = titleName;
        this.titleType = titleType;
    }

    public Title(String titleName, String chrId) {
        this.titleId = count++;

        this.titleName = titleName;
        this.titleType = TitleType.CHARACTER;

        this.chrId = chrId;
    }

    public int getTitleId() {
        return titleId;
    }

    public String getChrId() {
        return chrId;
    }

    public String getTitleName() {
        return titleName;
    }

    public TitleType getTitleType() {
        return titleType;
    }

    @Override
    public String toString() {
        return "<" + titleName + " - " + titleId + ">";
    }
}

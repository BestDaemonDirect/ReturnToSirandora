package com.bestdaemon.returntosirandora.content.titles;

import com.bestdaemon.returntosirandora.game.RTSDescription;

public class Title extends RTSDescription {
    public enum TitleType {
        CHARACTER,
        RARE
    }

    private String titleId;
    private String chrId;

    private String titleName = "Null Title";
    private TitleType titleType = TitleType.RARE;

    public Title(){
        super(true);
    }

    public Title(String titleId, String titleName, TitleType titleType) {
        super(false);

        this.titleId = titleId;

        this.titleName = titleName;
        this.titleType = titleType;
    }

    public Title(String titleName, String chrId) {
        super(false);

        this.titleId = chrId;

        this.titleName = titleName;
        this.titleType = TitleType.CHARACTER;

        this.chrId = chrId;
    }

    public String getTitleId() {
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

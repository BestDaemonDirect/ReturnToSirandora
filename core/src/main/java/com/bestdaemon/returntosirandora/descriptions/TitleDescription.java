package com.bestdaemon.returntosirandora.descriptions;

import com.bestdaemon.returntosirandora.game.RTSDescription;

public class TitleDescription extends RTSDescription {
    public enum TitleType {
        CHARACTER,
        RARE
    }

    private String titleId;
    private String chrId;

    private String titleName = "Null TitleDescription";
    private TitleType titleType = TitleType.RARE;

    public TitleDescription(){
        super(true);
    }

    public TitleDescription(String titleId, String titleName, TitleType titleType) {
        super(false);

        this.titleId = titleId;

        this.titleName = titleName;
        this.titleType = titleType;
    }

    public TitleDescription(String titleName, String chrId) {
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

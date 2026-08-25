package com.returntosirandora.content.icons;

public class Icon {
    private String iconKey;
    private static int count = 0;
    private final int iconId;

    public Icon() {
        this.iconId = -1;

    }

    public Icon(String iconKey) {
        this.iconId = count++;
        this.iconKey = iconKey;
    }

    public int getId() {
        return iconId;
    }

    public String getKey() {
        return iconKey;
    }

    public String toString() {
        return "<" + iconKey + " - " + iconId + ">";
    }

}

package com.returntosirandora.content.icons;

import java.util.HashMap;

public class Icons {

    public static Icon ICON_DEFAULT;

    // Characters
    public static Icon ICON_FRED;
    public static Icon ICON_XOR;
    public static Icon ICON_TREVOR;
    public static Icon ICON_NULLEAN;
    public static Icon ICON_PROJECTILE;
    public static Icon ICON_GILBERT;
    public static Icon ICON_RAYAN;
    public static Icon ICON_PERLIN;
    public static Icon ICON_ULTH;
    public static Icon ICON_REDIS;
    public static Icon ICON_ALGOL;
    public static Icon ICON_DREADMATRIX;

    public static Icon ICON_WILL;
    public static Icon ICON_REMI;
    public static Icon ICON_LUMI;
    public static Icon ICON_MAVEN;
    public static Icon ICON_GRADLE;
    public static Icon ICON_GROK;
    public static Icon ICON_SUMMON;
    public static Icon ICON_JULIAN;
    public static Icon ICON_DJIKSTRA;
    public static Icon ICON_OMNIREST;

    public static Icon ICON_HANK;
    public static Icon ICON_DEIMOS;
    public static Icon ICON_ROSEMARY;
    public static Icon ICON_SYLVESTR;
    public static Icon ICON_GOCHAWADEN;

    // Main
    private static final HashMap<Integer, Icon> ICONS = new HashMap<>();
    private static final Icon NULL_ICON = new Icon();

    public static void init() {
        ICON_DEFAULT = register(new Icon("default-icon"));

        ICON_FRED = register(new Icon("fred-icon"));
        ICON_XOR = register(new Icon("xor-icon"));
        ICON_TREVOR = register(new Icon("trevor-icon"));
        ICON_NULLEAN = register(new Icon("nullean-icon"));
        ICON_PROJECTILE = register(new Icon("projectile-icon"));
        ICON_GILBERT = register(new Icon("gilbert-icon"));
        ICON_RAYAN = register(new Icon("rayan-icon"));
        ICON_PERLIN = register(new Icon("perlin-icon"));
        ICON_ULTH = register(new Icon("ulth-icon"));
        ICON_REDIS = register(new Icon("redis-icon"));
        ICON_ALGOL = register(new Icon("algol-icon"));
        ICON_DREADMATRIX = register(new Icon("dreadmatrix-icon"));

        ICON_WILL = register(new Icon("will-icon"));
        ICON_REMI = register(new Icon("remi-icon"));
        ICON_LUMI = register(new Icon("lumi-icon"));
        ICON_MAVEN = register(new Icon("maven-icon"));
        ICON_GRADLE = register(new Icon("gradle-icon"));
        ICON_GROK = register(new Icon("grok-icon"));
        ICON_SUMMON = register(new Icon("summon-icon"));
        ICON_JULIAN = register(new Icon("julian-icon"));
        ICON_DJIKSTRA = register(new Icon("dijkstra-icon"));
        ICON_OMNIREST = register(new Icon("omnirest-icon"));

        ICON_HANK = register(new Icon("hank-icon"));
        ICON_DEIMOS = register(new Icon("deimos-icon"));
        ICON_ROSEMARY = register(new Icon("rosemary-icon"));
        ICON_SYLVESTR = register(new Icon("sylvestr-icon"));
        ICON_GOCHAWADEN = register(new Icon("gochawaden-icon"));
    }

    private static Icon register(Icon icon) {
        ICONS.put(icon.getId(), icon);
        return icon;
    }

    public static Icon get(int id) {
        return ICONS.getOrDefault(id, NULL_ICON);
    }

}

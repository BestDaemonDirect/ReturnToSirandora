package com.bestdaemon.returntosirandora.content.titles;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.content.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.content.titles.Title.TitleType;
import com.bestdaemon.utils.ULogs;

public class Titles {

    // Rare titles
    public static Title TITLE_TRUE_DAEMON;
    public static Title TITLE_DEAMON_RICHY;
    public static Title TITLE_DEAMON_THE_BEST;

    // Brawler titles
    public static Title TITLE_FRED_0;
    public static Title TITLE_XOR_0;
    public static Title TITLE_TREVOR_0;
    public static Title TITLE_NULLEAN_0;
    public static Title TITLE_PROJECTILE_0;
    public static Title TITLE_GILBERT_0;
    public static Title TITLE_RAYAN_0;
    public static Title TITLE_PERLIN_0;
    public static Title TITLE_ULTH_0;
    public static Title TITLE_REDIS_0;
    public static Title TITLE_ALGOL_0;
    public static Title TITLE_DREADMATRIX_0;

    public static Title TITLE_WILL_0;
    public static Title TITLE_REMI_0;
    public static Title TITLE_LUMI_0;
    public static Title TITLE_MAVEN_0;
    public static Title TITLE_GRADLE_0;
    public static Title TITLE_GROK_0;
    public static Title TITLE_SUMMON_0;
    public static Title TITLE_JULIAN_0;
    public static Title TITLE_DJIKSTRA_0;
    public static Title TITLE_OMNIREST_0;

    public static Title TITLE_HANK_0;
    public static Title TITLE_DEIMOS_0;
    public static Title TITLE_ROSEMARY_0;
    public static Title TITLE_SYLVESTR_0;
    public static Title TITLE_GOCHAWADEN_0;

    // Main
    private static final Title NULL_TITLE = new Title("THIS IS NULL)))", TitleType.RARE);
    private static final HashMap<Integer, Title> TITLES = new HashMap<>();

    public static void init() {
        // Rare
        TITLE_TRUE_DAEMON = register(new Title("Look and admire — this is...", TitleType.RARE));
        TITLE_DEAMON_THE_BEST = register(new Title("Nerf him!!!", TitleType.RARE));
        TITLE_DEAMON_RICHY = register(new Title("Pay to win", TitleType.RARE));

        // Characters
        TITLE_FRED_0 = register(new Title("Bloodlust", "fred"));
        TITLE_DREADMATRIX_0 = register(new Title("Fallen Angel", "dreadmatrix"));

        TITLE_WILL_0 = register(new Title("Like a wind", "will"));
        TITLE_REMI_0 = register(new Title("Take that!", "remi"));
        TITLE_SUMMON_0 = register(new Title("Lost advantages", "summon"));

        TITLE_HANK_0 = register(new Title("Harmony and tranquility", "hank"));
    }

    public static Title register(Title title) {
        if (title.getTitleType() == TitleType.CHARACTER) {
            CharacterDescription character = Characters.get(title.getChrId());
            if (!character.isNull()) {
                character.setTitle(title);
            } else {
                ULogs.warning(title + " character is null! check init");
            }
        }

        TITLES.put(title.getTitleId(), title);
        return title;
    }

    public static Title get(int id) {
        return TITLES.getOrDefault(id, NULL_TITLE);
    }

    public static Array<Title> all(){
        return new Array<>(TITLES.values().toArray(new Title[0]));
    }

    public static Array<Title> allRare(){
        Array<Title> titles = new Array<>();

        for (Title title : TITLES.values()){
            if (title.getTitleType() == TitleType.RARE){
                titles.add(title);
            }
        }

        return titles;
    }

    public static Array<Title> allChr(){
        Array<Title> titles = new Array<>();

        for (Title title : TITLES.values()){
            if (title.getTitleType() == TitleType.CHARACTER){
                titles.add(title);
            }
        }

        return titles;
    }

    public static Title byChr(String chrId){
        for (Title title : TITLES.values()){
            if (title.getChrId().equals(chrId)){
                return title;
            }
        }

        return NULL_TITLE;
    }
}

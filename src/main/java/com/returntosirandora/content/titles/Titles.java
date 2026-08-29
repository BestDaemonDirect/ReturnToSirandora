package com.returntosirandora.content.titles;

import java.util.HashMap;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.content.titles.Title.TitleType;
import com.returntosirandora.utils.ULogs;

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
        TITLE_XOR_0 = register(new Title("Bow down before me.", "xor"));
        TITLE_TREVOR_0 = register(new Title("Rotten Grave Beast", "trevor"));
        TITLE_NULLEAN_0 = register(new Title("The Era of Violence", "nullean"));
        TITLE_PROJECTILE_0 = register(new Title("I see you", "projectile"));
        TITLE_GILBERT_0 = register(new Title("...", "gilbert"));
        TITLE_RAYAN_0 = register(new Title("False Hero", "rayan"));
        TITLE_PERLIN_0 = register(new Title("White and Black", "perlin"));
        TITLE_ULTH_0 = register(new Title("Veteran", "ulth"));
        TITLE_REDIS_0 = register(new Title("Talanted Killer", "redis"));
        TITLE_ALGOL_0 = register(new Title("The Great", "algol"));
        TITLE_DREADMATRIX_0 = register(new Title("Fallen Angel", "dreadmatrix"));

        TITLE_WILL_0 = register(new Title("Like a wind", "will"));

        TITLE_HANK_0 = register(new Title("Master", "hank"));
        TITLE_DEIMOS_0 = register(new Title("Cyborg", "deimos"));
        TITLE_ROSEMARY_0 = register(new Title("Star", "rosemary"));
        TITLE_SYLVESTR_0 = register(new Title("The Era of Redemption", "sylvestr"));
        TITLE_GOCHAWADEN_0 = register(new Title("Boxer", "gochawaden"));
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
}

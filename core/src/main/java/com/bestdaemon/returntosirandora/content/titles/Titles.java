package com.bestdaemon.returntosirandora.content.titles;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.content.titles.Title.TitleType;
import com.bestdaemon.utils.ULogs;

public class Titles {

    // Rare titles
    public static Title TITLE_TRUE_DAEMON;
    public static Title TITLE_DAEMON_RICHY;
    public static Title TITLE_DAEMON_THE_BEST;
    public static Title TITLE_DAEMON_THE_WORST;


    // Main
    private static final Title NULL_TITLE = new Title();
    private static final HashMap<String, Title> TITLES = new HashMap<>();

    public static void init() {
        // Rare
        TITLE_TRUE_DAEMON = register(new Title("true-daemon", "Look and admire - this is...", TitleType.RARE));
        TITLE_DAEMON_THE_BEST = register(new Title("daemon-the-best", "Nerf him!!!", TitleType.RARE));
        TITLE_DAEMON_THE_WORST = register(new Title("daemon-the-worst", "Buff him ayo!!!", TitleType.RARE));
        TITLE_DAEMON_RICHY = register(new Title("daemon-richy", "Pay to win", TitleType.RARE));

        // Characters
        for (CharacterDescription character : Characters.all()) {
            String titleName = character.getTitle();

            if (titleName == null || titleName.isBlank()) {
                ULogs.warning(character + " title is null! Check meta.");
                continue;
            }

            register(new Title(titleName, character.getId()));
        }
    }

    private static Title register(Title title) {
        if (TITLES.containsKey(title.getTitleId())){
            ULogs.warning(title + " already exists");
            return title;
        }

        TITLES.put(title.getTitleId(), title);
        return title;
    }

    public static Title get(String titleId) {
        return TITLES.getOrDefault(titleId, NULL_TITLE);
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

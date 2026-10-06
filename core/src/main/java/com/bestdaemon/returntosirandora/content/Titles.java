package com.bestdaemon.returntosirandora.content;

import java.util.HashMap;

import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.descriptions.TitleDescription;
import com.bestdaemon.returntosirandora.descriptions.TitleDescription.TitleType;
import com.bestdaemon.utils.ULogs;

public class Titles {

    // Rare titles
    public static TitleDescription titleDescriptionTrueDaemon;
    public static TitleDescription titleDescriptionDaemonRichy;
    public static TitleDescription titleDescriptionDaemonTheBest;
    public static TitleDescription titleDescriptionDaemonTheWorst;


    // Main
    private static final TitleDescription NULL_TITLE_DESCRIPTION = new TitleDescription();
    private static final HashMap<String, TitleDescription> TITLES = new HashMap<>();

    public static void init() {
        // Rare
        titleDescriptionTrueDaemon = register(new TitleDescription("true-daemon", "Look and admire - this is...", TitleType.RARE));
        titleDescriptionDaemonTheBest = register(new TitleDescription("daemon-the-best", "Nerf him!!!", TitleType.RARE));
        titleDescriptionDaemonTheWorst = register(new TitleDescription("daemon-the-worst", "Buff him ayo!!!", TitleType.RARE));
        titleDescriptionDaemonRichy = register(new TitleDescription("daemon-richy", "Pay to win", TitleType.RARE));

        // Characters
        for (CharacterDescription character : Characters.all()) {
            String titleName = character.getTitle();

            if (titleName == null || titleName.isBlank()) {
                ULogs.warning(character + " title is null! Check meta.");
                continue;
            }

            register(new TitleDescription(titleName, character.getId()));
        }
    }

    private static TitleDescription register(TitleDescription titleDescription) {
        if (TITLES.containsKey(titleDescription.getTitleId())){
            ULogs.warning(titleDescription + " already exists");
            return titleDescription;
        }

        TITLES.put(titleDescription.getTitleId(), titleDescription);
        return titleDescription;
    }

    public static TitleDescription get(String titleId) {
        return TITLES.getOrDefault(titleId, NULL_TITLE_DESCRIPTION);
    }

    public static Array<TitleDescription> all(){
        return new Array<>(TITLES.values().toArray(new TitleDescription[0]));
    }

    public static Array<TitleDescription> allRare(){
        Array<TitleDescription> titles = new Array<>();

        for (TitleDescription titleDescription : TITLES.values()){
            if (titleDescription.getTitleType() == TitleType.RARE){
                titles.add(titleDescription);
            }
        }

        return titles;
    }

    public static Array<TitleDescription> allChr(){
        Array<TitleDescription> titles = new Array<>();

        for (TitleDescription titleDescription : TITLES.values()){
            if (titleDescription.getTitleType() == TitleType.CHARACTER){
                titles.add(titleDescription);
            }
        }

        return titles;
    }

    public static TitleDescription byChr(String chrId){
        for (TitleDescription titleDescription : TITLES.values()){
            if (titleDescription.getChrId().equals(chrId)){
                return titleDescription;
            }
        }

        return NULL_TITLE_DESCRIPTION;
    }
}

package com.bestdaemon.returntosirandora.game.config;

import com.badlogic.gdx.utils.ObjectMap;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;

public class PlayerProfile extends Savable<PlayerProfile>{
    public static PlayerProfile instance = new PlayerProfile();

    public static class CharacterData{
        public int level_points = 0;
        public boolean isUnlocked = false;
    }


    public int rts_coins = 0;
    public String username = "MainPlayer";

    public String currentChrId;
    public String killerId;
    public String survivalId;
    public String protectorId;

    private final ObjectMap<String, CharacterData> characters = new ObjectMap<>();

    private PlayerProfile(){
        for (CharacterDescription description : Characters.all()){
            CharacterData data = new CharacterData();

            if (description.getRarity() == CharacterDescription.CharacterRarity.DEFAULT){
                if (description.isKiller())
                    killerId = description.getId();

                else if (description.isSurvival()){
                    currentChrId = description.getId();
                    survivalId = description.getId();
                }

                else if (description.isProtector())
                    protectorId = description.getId();


                data.isUnlocked = true;
            }


            characters.put(description.getId(), data);
        }
    }


    public CharacterData getChrData(String chrId){
        return characters.get(chrId);
    }

    @Override
    protected Class<PlayerProfile> getType() {
        return PlayerProfile.class;
    }

    @Override
    protected String getPath() {
        return "save/player.json";
    }

    @Override
    protected void loadData(PlayerProfile data) {
        rts_coins = data.rts_coins;
        username = data.username;

        currentChrId = data.currentChrId;
        killerId = data.killerId;
        survivalId = data.survivalId;
        protectorId = data.protectorId;

        characters.clear();

        for (CharacterDescription description : Characters.all()) {
            String id = description.getId();

            CharacterData characterData = data.characters.get(id);

            if (characterData == null) {
                characterData = new CharacterData();

                if (description.getRarity() == CharacterDescription.CharacterRarity.DEFAULT) {
                    characterData.isUnlocked = true;
                }
            }

            characters.put(id, characterData);
        }
    }
}

package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.utils.Array;
import games.pixscape.runtime.engine.PixscapeEngine;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;




public class MatchSession{
    public enum SessionState{
        EMPTY,
        PREPARED,
        ACTIVE
    }

    private static long SESSION_COUNTER = 0;

    private long sessionId = 0;
    private long currentId = -1;

    private final PixscapeEngine engine;

    private final MatchMeta sessionContext = new MatchMeta();
    private SessionState sessionState = SessionState.EMPTY;

    private Match match;


    public MatchSession(PixscapeEngine engine){
        this.engine = engine;
    }



    public boolean initSession(){
        // Session already initialized for this ID
        if (sessionId == currentId) {
            return false;
        }

        if (sessionState != SessionState.EMPTY) {
            return false;
        }

        currentId = sessionId;

       sessionContext.worldDescription = Worlds.get("castle");
       sessionContext.playerDescription = Characters.get(PlayerProfile.instance.currentChrId);
       sessionContext.gameTime = 120f;

       if (sessionContext.playerDescription.isKiller()){
           addNpc(CharacterDescription.CharacterRole.SURVIVAL, 4);
           addNpc(CharacterDescription.CharacterRole.PROTECTOR, 1);

       } else if (sessionContext.playerDescription.isSurvival()){
           addNpc(CharacterDescription.CharacterRole.KILLER, 1);
           addNpc(CharacterDescription.CharacterRole.SURVIVAL, 3);
           addNpc(CharacterDescription.CharacterRole.PROTECTOR, 1);

       } else if (sessionContext.playerDescription.isProtector()){
           addNpc(CharacterDescription.CharacterRole.KILLER, 1);
           addNpc(CharacterDescription.CharacterRole.SURVIVAL, 4);
       }

        sessionState = SessionState.PREPARED;

       return true;
    }


    public void createAndStart(){
        if (sessionState != SessionState.PREPARED || match != null){
            return;
        }

        match = new Match(engine.api(), sessionContext);
        sessionState = SessionState.ACTIVE;
    }



    private void addNpc(CharacterDescription.CharacterRole role, int amount){
        Array<CharacterDescription> candidates = Characters.byRole(role);

        // Don't spawn the player's character as an NPC
        candidates.removeValue(sessionContext.playerDescription, true);

        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            sessionContext.npsDescriptions.add(candidates.get(i));
        }
    }



    public void update(float deltaTime){
        if (match != null && sessionState == SessionState.ACTIVE){
            match.update(deltaTime);
        }
    }


    public void clearSession(){
        if (sessionState == SessionState.EMPTY){
            return;
        }

        if (match != null){
            match.dispose();
            match = null;
        }

        sessionContext.gameTime = 0;
        sessionContext.worldDescription = null;
        sessionContext.playerDescription = null;
        sessionContext.npsDescriptions.clear();

        sessionState = SessionState.EMPTY;
        sessionId = ++SESSION_COUNTER;

    }


    public long sessionId(){
        return sessionId;
    }

    public Match getMatch(){
        return match;
    }

    public MatchMeta getMeta(){
        return sessionContext;
    }



}

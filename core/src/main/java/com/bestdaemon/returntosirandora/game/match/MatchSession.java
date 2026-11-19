package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.screens.ScreenManager;
import games.pixscape.runtime.engine.PixscapeEngine;

public class MatchSession implements Match.MatchListener{
    public enum SessionState{
        EMPTY,
        PREPARED,
        ACTIVE,
        FINISHED
    }

    private static final float GC_DELAY = 5f;
    private float timerGC = 0;


    private final PixscapeEngine engine;
    private final ScreenManager screenManager;

    private final MatchMeta sessionContext = new MatchMeta();
    private SessionState sessionState = SessionState.EMPTY;

    private Match match;


    public MatchSession(PixscapeEngine engine, ScreenManager screenManager){
        this.engine = engine;
        this.screenManager = screenManager;
    }


    @Override
    public void onFinished() {
        sessionState = SessionState.FINISHED;
    }

    /**
     * Creates a Content Session object if the session has been cleared,
     * while the class itself remains in the game's global context but is not being updated.
     */
    public void initSession(){
       if (sessionState != SessionState.EMPTY){
           return;
       }

       // Preparing
        sessionContext.worldDescription = Worlds.CASTLE;
       sessionContext.playerDescription = Characters.LOU;
       sessionContext.gameTime = 300f;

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

    }


    /**
     *  Creates and starts Match object
     */
    public void createAndStart(){
        if (sessionState != SessionState.PREPARED || match != null){
            return;
        }

        match = new Match(engine.api(), sessionContext);
        match.setListener(this);

        sessionState = SessionState.ACTIVE;
    }



    private void addNpc(CharacterDescription.CharacterRole role, int amount){
        Array<CharacterDescription> candidates = new Array<>(Characters.byRole(role));
        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            sessionContext.npsDescriptions.add(candidates.get(i));
        }
    }


    /**
     * Working while sessionState is Active
     */
    public void update(float deltaTime){
        if (match != null && sessionState == SessionState.ACTIVE){
            match.update(deltaTime);
        }

        if (sessionState == SessionState.FINISHED){
            timerGC += deltaTime;

            if (timerGC >= GC_DELAY){
                screenManager.showMenu();
                clearSession();
            }
        }
    }


    /**
     *  Clear all data from session, after calling game session is empty
     * */
    private void clearSession(){
        if (sessionState == SessionState.EMPTY){
            return;
        }

        if (match != null){
            match.setListener(null);
            match.dispose();
            match = null;
        }

        sessionContext.gameTime = 0;
        sessionContext.worldDescription = null;
        sessionContext.playerDescription = null;
        sessionContext.npsDescriptions.clear();

        timerGC = 0;
        sessionState = SessionState.EMPTY;

    }


    /// May returns Match object or null
    public Match getMatch(){
        return match;
    }

    /// Returns MatchMeta object
    public MatchMeta getMeta(){
        return sessionContext;
    }

    /// Returns SessionState enum
    public SessionState getState(){
        return sessionState;
    }


}

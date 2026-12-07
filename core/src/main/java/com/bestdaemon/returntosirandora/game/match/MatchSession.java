package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Timer;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;
import com.bestdaemon.returntosirandora.screens.ScreenManager;
import games.pixscape.runtime.engine.PixscapeEngine;

public class MatchSession extends Match.MatchListener{
    public enum SessionState{
        EMPTY,
        PREPARED,
        ACTIVE,
        FINISHED
    }

    private static final float GC_DELAY = 5f;
    private static long SESSION_COUNT = 1;

    private long sessionId;
    private Timer.Task finishTask;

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
        if (sessionState != SessionState.ACTIVE) {
            return;
        }

        sessionState = SessionState.FINISHED;

        finishTask = Timer.schedule(new Timer.Task() {
            @Override
            public void run() {
                screenManager.showMenu();
                clearSession();
            }
        }, GC_DELAY);

    }

    /**
     * Creates a Content Session object if the session has been cleared,
     * while the class itself remains in the game's global context but is not being updated.
     */
    public void initSession(){
       if (sessionState != SessionState.EMPTY){
           return;
       }

        //int random = MathUtils.random(2);

        //String characterId = switch (random) {
        //    case 0 -> PlayerProfile.instance.killerId;
        //    case 1 -> PlayerProfile.instance.survivalId;
        //    default -> PlayerProfile.instance.protectorId;
        //};

        //sessionContext.playerDescription = Characters.get(characterId);

       sessionContext.worldDescription = Worlds.get("castle");
       sessionContext.playerDescription = Characters.get("hank");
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
        sessionId = MatchSession.SESSION_COUNT++;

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
        Array<CharacterDescription> candidates = Characters.byRole(role);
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
    }


    /**
     *  Clear all data from session, after calling game session is empty
     * */
    private void clearSession(){
        if (sessionState == SessionState.EMPTY){
            return;
        }

        if (finishTask != null) {
            finishTask.cancel();
            finishTask = null;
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

        sessionState = SessionState.EMPTY;

    }


    /// Returns session id
    public long sessionId(){
        return sessionId;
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

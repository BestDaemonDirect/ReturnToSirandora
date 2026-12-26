package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.AICharacter;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;
import com.bestdaemon.returntosirandora.interfaces.Listenable;
import com.bestdaemon.returntosirandora.world.World;

public class MatchPlayers implements Listenable<MatchPlayers.MatchMakingListener> {
    public interface MatchMakingListener {
        void onCreated(Array<MatchPlayer> players);
        void onPlayerDead(MatchPlayer player, MatchFlags f);
        void onSurvivorDead(MatchPlayer survivor, MatchFlags f);
        void onProtectorDead(MatchPlayer protector, MatchFlags f);
        void onBecomeGhost(MatchPlayer ghost, MatchFlags f);
        void onAllSurvivorsDead(Array<MatchPlayer> killers, MatchFlags f);
        void onTwoPlayerStanding(MatchPlayer survivor, MatchPlayer protector, Array<MatchPlayer> killers, MatchFlags f);
        void onLastPlayerStanding(MatchPlayer lastPlayer, Array<MatchPlayer> killers, MatchFlags f);

        class Adapter implements MatchMakingListener{
            @Override public void onCreated(Array<MatchPlayer> players) {}
            @Override public void onPlayerDead(MatchPlayer player, MatchFlags f) {}
            @Override public void onSurvivorDead(MatchPlayer survivor, MatchFlags f){}
            @Override public void onProtectorDead(MatchPlayer protector, MatchFlags f){}
            @Override public void onBecomeGhost(MatchPlayer ghost, MatchFlags f){}
            @Override public void onAllSurvivorsDead(Array<MatchPlayer> killers, MatchFlags f){}
            @Override public void onTwoPlayerStanding(MatchPlayer survivor, MatchPlayer protector,
                                                      Array<MatchPlayer> killers, MatchFlags f) {}
            @Override public void onLastPlayerStanding(MatchPlayer lastPlayer, Array<MatchPlayer> killers, MatchFlags f) {}
        }
    }

    public static class MatchPlayer{
        private final String name;

        private boolean isGhost;
        public Character character;


        private MatchPlayer(Character character){
            this(character, Usernames.generateUsername());
        }

        private MatchPlayer(Character character, String name){
            this.name = name;

            this.character = character;
        }


        private void becomeGhost() {
            isGhost = true;

            boolean isMain = character.isMain();
            World world = (World) character.world();
            CharacterDescription description = character.description();

            character.dispose();
            character = isMain
                    ? new Character(description, world, true)
                    : new AICharacter(description, world);

            character.setGhost(true);
            character.getHealthSystem().setInvincible(true);

            character.view().setColor(0.45f, 0.45f, 1f, 0.35f);

        }

        private void spawn(Array<Vector2> playerSp) {
            if (playerSp.isEmpty()) {
                return;
            }
            
            Vector2 point = playerSp.removeIndex(MathUtils.random(playerSp.size - 1));

            character.setPosition(point);
        }

        public boolean isGhost(){return isGhost;}
        public String name(){return name;}

    }

    public static class MatchFlags{
        private boolean isCreated;
        private boolean isLastStanding;
        private boolean isTwoStanding;
        private boolean isAllDead;

        private MatchFlags(){}

        public boolean isCreated(){return isCreated;}
        public boolean isLastStanding(){return isLastStanding;}
        public boolean isTwoStanding(){return isTwoStanding;}
        public boolean isAllDead(){return isAllDead;}
    }


    ///
    private final World world;
    private final MatchFlags matchFlags;
    private static final float TIME_TO_DESTROY = 5f;

    ///
    private final ObjectMap<MatchPlayer, Float> deathTimers = new ObjectMap<>();

    private final Array<MatchPlayer> killers = new Array<>();
    private final Array<MatchPlayer> allPlayers = new Array<>();

    private final Array<MatchPlayer> tempSurvivals = new Array<>();
    private final Array<MatchPlayer> tempProtectors = new Array<>();
    private final Array<Vector2> ghostSp;

    // Listeners
    private final Array<MatchMakingListener> listeners = new Array<>();


    public MatchPlayers(MatchMeta matchMeta, World world){
        this.world = world;
        this.matchFlags = new MatchFlags();

        Array<Vector2> surSp = world.survivalSpawns();
        Array<Vector2> kilSp = world.killerSpawns();
        Array<Vector2> proSp = world.protectorSpawns();
        ghostSp = world.ghostSpawns();

        for (CharacterDescription description : matchMeta.npsDescriptions){
            Character character = new AICharacter(description, world);
            MatchPlayer matchNpc = new MatchPlayer(character);

            allPlayers.add(matchNpc);
            world.addCharacter(character);


            /// Add killer to match
            if (description.isKiller()){
                matchNpc.spawn(kilSp);
                killers.add(matchNpc);

            } else if (description.isSurvival()){
                matchNpc.spawn(surSp);

            } else if (description.isProtector()){
                matchNpc.spawn(proSp);
            }
        }

        // Spawn player
        Character player = new Character(matchMeta.playerDescription, world, true);
        MatchPlayer matchPlayer = new MatchPlayer(player, PlayerProfile.instance.username);

        /// Add killer to match
        if (player.description().isKiller()){
            matchPlayer.spawn(kilSp);
            killers.add(matchPlayer);

        } else if (player.description().isSurvival()){
            matchPlayer.spawn(surSp);

        } else if (player.description().isProtector()){
            matchPlayer.spawn(proSp);
        }

        allPlayers.addAll(matchPlayer);
        world.addCharacter(player);
    }


    void makeAllInvincible(){
        for (MatchPlayer player : allPlayers){
            player.character.getHealthSystem().setInvincible(true);
        }
    }



    private void handleDeathPlayer(MatchPlayer player, float deltaTime) {
        if (!deathTimers.containsKey(player)) {
            deathTimers.put(player, 0f);

            for (MatchMakingListener listener : listeners) {
                listener.onPlayerDead(player, matchFlags);

                if (player.character.description().isSurvival()){
                    listener.onSurvivorDead(player, matchFlags);
                } else if (player.character.description().isProtector()){
                    listener.onProtectorDead(player, matchFlags);
                }
            }
        }

        float time = deathTimers.get(player) + deltaTime;
        deathTimers.put(player, time);

        if (time >= TIME_TO_DESTROY) {
            deathTimers.remove(player);
            world.removeCharacter(player.character);

            player.becomeGhost();
            player.spawn(ghostSp);

            for (MatchMakingListener listener : listeners){
                listener.onBecomeGhost(player, matchFlags);
            }
        }
    }


    public void update(float deltaTime){
        // 1. Call onCreated
        if (!matchFlags.isCreated){
            matchFlags.isCreated = true;
            for (MatchMakingListener listener : listeners){
                listener.onCreated(allPlayers);
            }
        }


        // 2. Match working
        tempSurvivals.clear();
        tempProtectors.clear();


        // 3. Players
        for (int i = allPlayers.size - 1; i >= 0; i--) {
            MatchPlayer player = allPlayers.get(i);

            player.character.update(deltaTime);

            if (player.isGhost){
                continue;
            }

            if (player.character.getHealthSystem().isDead()) {
                handleDeathPlayer(player, deltaTime);
                continue;
            }

            // Temp
            if (player.character.description().isSurvival()) {
                tempSurvivals.add(player);

            } else if (player.character.description().isProtector()) {
                tempProtectors.add(player);
            }
        }


        // Lms and Two players
        int alive = tempProtectors.size + tempSurvivals.size;

        if (tempSurvivals.size == 1 && tempProtectors.size == 1){
            if (!matchFlags.isTwoStanding){
                matchFlags.isTwoStanding = true;

                MatchPlayer survival = tempSurvivals.first();
                MatchPlayer protector = tempProtectors.first();

                for (MatchMakingListener listener : listeners){
                    listener.onTwoPlayerStanding(survival, protector, killers, matchFlags);
                }
            }

        }
        else if (alive == 1){
            if (!matchFlags.isLastStanding){
                matchFlags.isLastStanding = true;

                MatchPlayer lastPlayer;

                if (tempSurvivals.size == 1) {
                    lastPlayer = tempSurvivals.first();
                } else {
                    lastPlayer = tempProtectors.first();
                }

                for (MatchMakingListener listener : listeners){
                    listener.onLastPlayerStanding(lastPlayer, killers, matchFlags);
                }
            }
        } else if (alive == 0){
            if (!matchFlags.isAllDead){
                matchFlags.isAllDead = true;

                for (MatchMakingListener listener : listeners){
                    listener.onAllSurvivorsDead(killers, matchFlags);
                }
            }
        }

    }


    public MatchPlayer getMatchPlayer(int index){
        if (0 > index || index > allPlayers.size){
            return null;
        }
        return allPlayers.get(index);
    }

    public MatchPlayer getMatchMainPlayer(){
        return getMatchPlayer(5);
    }

    public Character getCharacter(int index){
        MatchPlayer player = getMatchPlayer(index);
        return player != null ? player.character : null;
    }

    public Character getPlayer() {
        MatchPlayer player = getMatchMainPlayer();
        return player != null ? player.character : null;
    }


    public Character getKiller() {
        for (MatchPlayer killer : killers) {
            if (killer != null && killer.character != null) {
                return killer.character;
            }
        }
        return null;
    }



    @Override
    public void addListener(MatchMakingListener listener){
        listeners.add(listener);
    }

    @Override
    public void removeListener(MatchMakingListener listener){
        listeners.removeValue(listener, true);
    }
}

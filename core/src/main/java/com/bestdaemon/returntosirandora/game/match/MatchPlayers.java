package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ObjectMap;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.AICharacter;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.interfaces.Listenable;
import com.bestdaemon.returntosirandora.world.World;

public class MatchPlayers implements Listenable<MatchPlayers.MatchMakingListener> {
    public interface MatchMakingListener {
        void onCreated(Array<MatchPlayer> players);
        void onPlayerDead(MatchPlayer player);
        void onSurvivorDead(MatchPlayer survivor);
        void onProtectorDead(MatchPlayer protector);
        void onBecomeGhost(MatchPlayer ghost);
        void onAllSurvivorsDead(Array<MatchPlayer> killers);
        void onTwoPlayerStanding(MatchPlayer survivor, MatchPlayer protector, Array<MatchPlayer> killers);
        void onLastPlayerStanding(MatchPlayer lastPlayer, Array<MatchPlayer> killers);

        class Adapter implements MatchMakingListener{
            @Override public void onCreated(Array<MatchPlayer> players) {}
            @Override public void onPlayerDead(MatchPlayer player) {}
            @Override public void onSurvivorDead(MatchPlayer survivor){}
            @Override public void onProtectorDead(MatchPlayer protector){}
            @Override public void onBecomeGhost(MatchPlayer ghost){}
            @Override public void onAllSurvivorsDead(Array<MatchPlayer> killers){}
            @Override public void onTwoPlayerStanding(MatchPlayer survivor, MatchPlayer protector, Array<MatchPlayer> killers) {}
            @Override public void onLastPlayerStanding(MatchPlayer lastPlayer, Array<MatchPlayer> killers) {}
        }
    }

    public static class MatchPlayer{
        private final String name;
        private final World world;
        private final CharacterDescription description;

        private final boolean isMain;
        private boolean isGhost;

        public Character character;


        private MatchPlayer(Character character){
            this.name = Usernames.generateUsername();

            this.character = character;
            this.description = character.description();

            this.isMain = character.isMain();
            this.world = (World) character.world();
        }

        private MatchPlayer(Character character, String name){
            this.name = name;

            this.character = character;
            this.description = character.description();

            this.isMain = character.isMain();
            this.world = (World) character.world();
        }


        private void becomeGhost() {
            isGhost = true;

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

            int index = MathUtils.random(playerSp.size - 1);

            Vector2 point = playerSp.removeIndex(index);

            character.setPosition(point);
        }


        public String name(){return name;}

    }


    ///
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

    private boolean isCreated;
    private boolean isLastStanding;
    private boolean isTwoStanding;
    private boolean isAllDead;


    public MatchPlayers(MatchMeta matchMeta, World world){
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
        MatchPlayer matchPlayer = new MatchPlayer(player, "MainPlayer");

        /// Add killer to match
        if (player.isKiller()){
            matchPlayer.spawn(kilSp);
            killers.add(matchPlayer);

        } else if (player.isSurvival()){
            matchPlayer.spawn(surSp);

        } else if (player.isProtector()){
            matchPlayer.spawn(proSp);
        }

        allPlayers.addAll(matchPlayer);
        world.addCharacter(player);
    }





    private void handleDeathPlayer(MatchPlayer player, float deltaTime) {
        if (!deathTimers.containsKey(player)) {
            deathTimers.put(player, 0f);

            for (MatchMakingListener listener : listeners) {
                listener.onPlayerDead(player);

                if (player.character.isSurvival()){
                    listener.onSurvivorDead(player);
                } else if (player.character.isProtector()){
                    listener.onProtectorDead(player);
                }
            }
        }

        float time = deathTimers.get(player) + deltaTime;
        deathTimers.put(player, time);

        if (time >= TIME_TO_DESTROY) {
            deathTimers.remove(player);

            player.becomeGhost();
            player.spawn(ghostSp);

            for (MatchMakingListener listener : listeners){
                listener.onBecomeGhost(player);
            }
        }
    }


    public void update(float deltaTime){
        // 1. Call onCreated
        if (!isCreated){
            isCreated = true;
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
            if (player.character.isSurvival()) {
                tempSurvivals.add(player);

            } else if (player.character.isProtector()) {
                tempProtectors.add(player);
            }
        }


        // Lms and Two players
        int alive = tempProtectors.size + tempSurvivals.size;

        if (tempSurvivals.size == 1 && tempProtectors.size == 1){
            if (!isTwoStanding){
                isTwoStanding = true;

                MatchPlayer survival = tempSurvivals.first();
                MatchPlayer protector = tempProtectors.first();

                for (MatchMakingListener listener : listeners){
                    listener.onTwoPlayerStanding(survival, protector, killers);
                }
            }

        }
        else if (alive == 1){
            if (!isLastStanding){
                isLastStanding = true;

                MatchPlayer lastPlayer;

                if (tempSurvivals.size == 1) {
                    lastPlayer = tempSurvivals.first();
                } else {
                    lastPlayer = tempProtectors.first();
                }

                for (MatchMakingListener listener : listeners){
                    listener.onLastPlayerStanding(lastPlayer, killers);
                }
            }
        } else if (alive == 0){
            if (!isAllDead){
                isAllDead = true;

                for (MatchMakingListener listener : listeners){
                    listener.onAllSurvivorsDead(killers);
                }
            }
        }

    }

    public Character getCharacter(int index){
        if (0 > index || index > allPlayers.size){
            return null;
        }

        MatchPlayer player = allPlayers.get(index);

        return player != null ? player.character : null;
    }


    public Character getPlayer() {
        return getCharacter(5);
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

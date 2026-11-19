package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.NpsCharacter;
import com.bestdaemon.returntosirandora.content.Characters;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.interfaces.Listenable;
import com.bestdaemon.returntosirandora.world.World;


public class MatchPlayers implements Listenable<MatchPlayers.MatchMakingListener> {
    // Main
    private final Character player;
    private Character killer;

    // Arrays
    private final Array<Character> characters = new Array<>();
    private final Array<Character> all = new Array<>();

    private final Array<Character> tempSurvivals = new Array<>();
    private final Array<Character> tempProtectors = new Array<>();

    private final World world;

    private final Array<Vector2> killerSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> protectorSpawns = new Array<>();

    // Listeners
    private final Array<MatchMakingListener> listeners = new Array<>();

    private boolean isCreated = false;
    private boolean isLastStanding = false;
    private boolean isTwoStanding = false;

    public static class MatchMakingListener {
        public void onCreated(Character player, Array<Character> characters){}

        public void onProcess(Array<Character> players, float deltaTime){}

        public void onPlayerDead(){}
        public void onProtectorDead(){}
        public void onSurvivalDead(){}
        public void onAllPlayersDead(){}

        public void onTwoPlayerStanding(Character survival, Character protector, Character killer){}
        public void onLastPlayerStanding(Character lastPlayer, Character killer){}
    }



    @Override
    public void addListener(MatchMakingListener listener){
        listeners.add(listener);
    }

    @Override
    public void removeListener(MatchMakingListener listener){
        listeners.removeValue(listener, true);
    }


    public MatchPlayers(MatchMeta matchMeta, World world){

        this.world = world;
        this.player = new Character(matchMeta.playerDescription, world, true);

        killerSpawns.addAll(world.killerSpawns());
        survivalSpawns.addAll(world.survivalSpawns());
        protectorSpawns.addAll(world.protectorSpawns());

        setToPlayers(matchMeta);

    }




    private void setToPlayers(MatchMeta matchMeta){
        // Spawn characters
        for (CharacterDescription description : matchMeta.npsDescriptions){

            Character character = new NpsCharacter(description, world);
            characters.add(character);

            if (description.isKiller()){
                spawn(character, killerSpawns);
                killer = character;

            } else if (description.isSurvival()){
                spawn(character, survivalSpawns);
            } else if (description.isProtector()){
                spawn(character, protectorSpawns);
            }
        }

        // Spawn player
        if (player.isKiller()){
            spawn(player, killerSpawns);
            killer = player;
        } else if (player.isSurvival()){
            spawn(player, survivalSpawns);
        } else if (player.isProtector()){
            spawn(player, protectorSpawns);
        }


        if (killer == null){
            killer = new NpsCharacter(Characters.NULL_CHARACTER, world);
        }

        // Register all characters in the World
        all.addAll(characters);
        all.addAll(player);

        world.setCharacters(all);

    }


    private void spawn(Character character, Array<Vector2> playerSp) {
        if (playerSp.isEmpty()) {
            return;
        }

        int index = MathUtils.random(playerSp.size - 1);

        Vector2 point = playerSp.removeIndex(index);

        character.setPosition(point);
    }


    public void update(float deltaTime){
        if (!isCreated){
            isCreated = true;
            for (MatchMakingListener listener : listeners){
                listener.onCreated(player, characters);
            }
        }



        // Match works
        for (MatchMakingListener listener : listeners){
            listener.onProcess(all, deltaTime );
        }

        tempSurvivals.clear();
        tempProtectors.clear();

        for (Character character : all){
            character.update(deltaTime);

            if (character.isSurvival() && !character.getHealthSystem().isLost()){
                tempSurvivals.add(character);

            } else if (character.isProtector() && !character.getHealthSystem().isLost()){
                tempProtectors.add(character);
            }
        }

        int alive = tempProtectors.size + tempSurvivals.size;

        if (tempSurvivals.size == 1 && tempProtectors.size == 1){
            if (!isTwoStanding){
                isTwoStanding = true;

                Character survival = tempSurvivals.first();
                Character protector = tempProtectors.first();

                for (MatchMakingListener listener : listeners){
                    listener.onTwoPlayerStanding(survival, protector, killer);
                }
            }

        }
        else if (alive == 1){
            if (!isLastStanding){
                isLastStanding = true;

                Character lastPlayer;

                if (tempSurvivals.size == 1) {
                    lastPlayer = tempSurvivals.first();
                } else {
                    lastPlayer = tempProtectors.first();
                }

                for (MatchMakingListener listener : listeners){
                    listener.onLastPlayerStanding(lastPlayer, killer);
                }
            }

        }
    }


    public boolean isLastStanding(){
        return isLastStanding;
    }

    public boolean isTwoStanding(){
        return isTwoStanding;
    }

    public Character getPlayer() {
        return player;
    }

    public Character getKiller(){
        return killer;
    }

    public Array<Character> getAll(){
        return all;
    }

    public Array<Character> getCharacters() {
        return characters;
    }



    
}

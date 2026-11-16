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


    public MatchPlayers(CharacterDescription playerDescription, World world) {
        this.world = world;


        player = new Character(playerDescription, world, true);

        killerSpawns.addAll(world.killerSpawns());
        survivalSpawns.addAll(world.survivalSpawns());
        protectorSpawns.addAll(world.protectorSpawns());

        createSelection();

    }


    private void createSelection() {
        if (player.isKiller()){
            killer = player;
            spawn(player, killerSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, survivalSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, protectorSpawns);
        }

        else if (player.isSurvival()){
            spawn(player, survivalSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 3, survivalSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, killerSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, protectorSpawns);
        } 

        else if (player.isProtector()){
            spawn(player, protectorSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, survivalSpawns);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, killerSpawns);
    
        } else {
            spawn(player, survivalSpawns);
        }

        if (killer == null){
            killer = new NpsCharacter(Characters.NULL_CHARACTER, world);
        }

        // All character
        all.addAll(characters);
        all.add(player);

        world.setCharacters(all);

    }

    private void addRandomPlayers(CharacterDescription.CharacterRole role, int amount, Array<Vector2> playerSp) {
        Array<CharacterDescription> candidates = Characters.byRole(role);
        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);

            Character character = new NpsCharacter(description, world);


            if (character.isKiller()) {
                killer = character;
            }

            spawn(character, playerSp);

            characters.add(character);
        }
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

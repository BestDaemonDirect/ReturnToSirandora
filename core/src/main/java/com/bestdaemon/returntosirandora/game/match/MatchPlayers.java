package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.GameAssets;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.NpsCharacter;
import com.bestdaemon.returntosirandora.content.Characters;

import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.game.listeners.MatchMakingListener;
import com.bestdaemon.returntosirandora.world.World;


public class MatchPlayers {
    // Main
    private final Character player;
    private Character killer;

    // Arrays
    private final Array<Character> characters = new Array<>();
    private final Array<Character> all = new Array<>();

    private final Array<Character> tempSurvivals = new Array<>();
    private final Array<Character> tempProtectors = new Array<>();

    private final World world;

    private final Array<Vector2> availableKillerSP = new Array<>();
    private final Array<Vector2> availableSurvivalSP = new Array<>();
    private final Array<Vector2> availableProtectorSP = new Array<>();

    // Listeners
    private final Array<MatchMakingListener> listeners = new Array<>();

    private boolean isCreated = false;
    private boolean isLastStanding = false;
    private boolean isTwoStanding = false;

    // Texture atlas
    private final TextureAtlas spriteSheet;

    public void addListener(MatchMakingListener listener){
        listeners.add(listener);
    }

    public void removeListener(MatchMakingListener listener){
        listeners.removeValue(listener, true);
    }


    public MatchPlayers(CharacterDescription playerDescription, World world) {
        this.world = world;

        spriteSheet = GameAssets.instance.getAtlas("none");

        player = new Character(playerDescription, world, spriteSheet);
        player.setMain(true);

        availableKillerSP.addAll(world.getKillerSpawns());
        availableSurvivalSP.addAll(world.getSurvivalSpawns());
        availableProtectorSP.addAll(world.getProtectorSpawns());

        createSelection();

    }



    private void createSelection() {
        if (player.isKiller()){
            killer = player;
            spawn(player, availableKillerSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, availableProtectorSP);
        }

        else if (player.isSurvival()){
            spawn(player, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 3, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, availableKillerSP);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, availableProtectorSP);
        } 

        else if (player.isProtector()){
            spawn(player, availableProtectorSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, availableKillerSP);
    
        } else {
            spawn(player, availableSurvivalSP);
        }

        // All character
        all.addAll(characters);
        all.add(player);
        world.setCharacters(all);

    }

    private void addRandomPlayers(CharacterDescription.CharacterRole role, int amount, Array<Vector2> playerSp) {

        // Random candidates
        Array<CharacterDescription> candidates = Characters.byRole(role);
        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);

            Character character = new NpsCharacter(description, world, spriteSheet);


            if (character.isKiller()) killer = character; // tell that its killer

            spawn(character, playerSp); // Spawn position

            characters.add(character); // To 2 characters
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

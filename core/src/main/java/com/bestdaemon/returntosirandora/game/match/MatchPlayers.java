package com.bestdaemon.returntosirandora.game.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.character.NpsCharacter;
import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.descriptions.characters.CharacterDescription;
import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.world.World;

public class MatchPlayers {
    // Main
    private final Character player;

    // Arrays
    private final Array<Character> characters = new Array<>();
    private final Array<Character> all = new Array<>();

    private final Array<Character> survivals = new Array<>();
    private final Array<Character> protectors = new Array<>();
    private final Array<Character> killers = new Array<>();


    private final World world;

    private final Array<Vector2> availableKillerSP = new Array<>();
    private final Array<Vector2> availableSurvivalSP = new Array<>();
    private final Array<Vector2> availableProtectorSP = new Array<>();

    public MatchPlayers(CharacterDescription playerDescription, World world) {
        this.world = world;

        player = new Character(playerDescription, world);
        player.setMain(true);

        availableKillerSP.addAll(world.getKillerSpawns());
        availableSurvivalSP.addAll(world.getSurvivalSpawns());
        availableProtectorSP.addAll(world.getProtectorSpawns());

        createSelection();

    }



    private void createSelection() {
        if (player.isKiller()){
            killers.add(player);
            spawn(player, availableKillerSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, availableProtectorSP);
        }

        else if (player.isSurvival()){
            survivals.add(player);
            spawn(player, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 3, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, availableKillerSP);
            addRandomPlayers(CharacterDescription.CharacterRole.PROTECTOR, 1, availableProtectorSP);
        } 

        else if (player.isProtector()){
            protectors.add(player);
            spawn(player, availableProtectorSP);
            addRandomPlayers(CharacterDescription.CharacterRole.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterDescription.CharacterRole.KILLER, 1, availableKillerSP);
    
        } else {
            spawn(player, availableSurvivalSP);
        }

        // All character
        all.addAll(characters);
        all.add(player);

    }

    private void addRandomPlayers(CharacterDescription.CharacterRole role, int amount, Array<Vector2> playerSp) {

        // Random candidates
        Array<CharacterDescription> candidates = Characters.byRole(role);
        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);

            Character character = new NpsCharacter(description, world);

            spawn(character, playerSp); // Spawn position

            characters.add(character); // To 2 characters

            // To Array
            switch (role){
                case SURVIVAL -> survivals.add(character);
                case KILLER ->  killers.add(character);
                case PROTECTOR -> protectors.add(character);
            }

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
        player.update(deltaTime);

        for (Character character : characters){
            character.update(deltaTime);
        }
    }



    

    public Character getPlayer() {
        return player;
    }

    public Array<Character> getAll(){
        return all;
    }

    public Array<Character> getCharacters() {
        return characters;
    }

    public Array<Character> getKillers(){
        return killers;
    }

    public Array<Character> getSurvivals(){
        return survivals;
    }

    public Array<Character> getProtectors(){
        return protectors;
    }
    


    
}

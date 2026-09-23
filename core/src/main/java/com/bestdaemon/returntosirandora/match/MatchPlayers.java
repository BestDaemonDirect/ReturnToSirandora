package com.bestdaemon.returntosirandora.match;


import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Array;
import com.bestdaemon.returntosirandora.characters.content.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.characters.enums.CharacterType;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.content.maps.MapDescription;
import com.bestdaemon.returntosirandora.tiles.TileBlock;

public class MatchPlayers {
  
    private Character killer;
    private final Character player;
    private final Array<Character> characters = new Array<>();
    private final Array<Character> all = new Array<>();
    
    

    private final Array<Vector2> availableKillerSP = new Array<>();
    private final Array<Vector2> availableSurvivalSP = new Array<>();
    private final Array<Vector2> availableProtectorSP = new Array<>();

    public MatchPlayers(String chrId, MapDescription worldDesc) {
        this.player = new Character(Characters.get(chrId));

        availableKillerSP.addAll(worldDesc.getKillerSP());
        availableSurvivalSP.addAll(worldDesc.getSurvivalSP());
        availableProtectorSP.addAll(worldDesc.getProtectorSP());

        createSelection();
        createKiller();

        if (killer == null){
            killer = new Character(Characters.NULL_CHARACTER);
        }
    }

    public void setTiles(Array<TileBlock> blocks){
        player.setTiles(blocks);
    }



    private void createKiller(){
        if (player.isKiller()){
            killer = player;
            return;
        }

        for (Character character : characters){
            if (character.isKiller()){
                killer = character;
                break;
            }

        }
    }

    private void createSelection() {
        if (player.isKiller()){
            spawn(player, availableKillerSP);
            addRandomPlayers(CharacterType.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterType.PROTECTOR, 1, availableProtectorSP);
        }

        else if (player.isSurvival()){
            spawn(player, availableSurvivalSP);
            addRandomPlayers(CharacterType.SURVIVAL, 3, availableSurvivalSP);
            addRandomPlayers(CharacterType.KILLER, 1, availableKillerSP);
            addRandomPlayers(CharacterType.PROTECTOR, 1, availableProtectorSP);
        } 

        else if (player.isProtector()){        
            spawn(player, availableProtectorSP);
            addRandomPlayers(CharacterType.SURVIVAL, 4, availableSurvivalSP);
            addRandomPlayers(CharacterType.KILLER, 1, availableKillerSP);
    
        } else {
            spawn(player, availableSurvivalSP);
        }

        all.addAll(characters);
        all.add(player);

    }

    private void addRandomPlayers(CharacterType type, int amount, Array<Vector2> playerSp) {
        Array<CharacterDescription> candidates = Characters.byType(type);

        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);

            Character character = new Character(description);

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

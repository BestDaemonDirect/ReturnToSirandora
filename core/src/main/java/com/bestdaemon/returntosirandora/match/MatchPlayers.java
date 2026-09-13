package com.bestdaemon.returntosirandora.match;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;


import com.bestdaemon.returntosirandora.blocks.TileBlock;
import com.bestdaemon.returntosirandora.characters.content.Characters;
import com.bestdaemon.returntosirandora.characters.defenition.CharacterDescription;
import com.bestdaemon.returntosirandora.characters.enums.CharacterType;
import com.bestdaemon.returntosirandora.charactersLogic.Character;
import com.bestdaemon.returntosirandora.content.maps.MapDescription;

public class MatchPlayers {
    private String chrId;

    private Character player;
    private Character killer;
    private Array<Character> characters = new Array<>();
    

    private List<List<Float>> availableKillerSP = new ArrayList<>();
    private List<List<Float>> availableSurvivalSP = new ArrayList<>();
    private List<List<Float>> availableProtectorSP = new ArrayList<>();

    public MatchPlayers(String chrId, MapDescription worldDesc) {
        this.chrId = chrId;

        availableKillerSP.addAll(worldDesc.getKillerSP());
        availableSurvivalSP.addAll(worldDesc.getSurvivalSP());
        availableProtectorSP.addAll(worldDesc.getProtectorSP());

        createSelection();
        createKiller();
    }

    public void setWorldBlocks(Array<TileBlock> blocks){
        player.setBlocks(blocks);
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
        CharacterDescription playerDesc = Characters.get(chrId);
        player = new Character(playerDesc);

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
    
        }

    }

    private void addRandomPlayers(CharacterType type, int amount, List<List<Float>> playerSP) {
        Array<CharacterDescription> candidates = new Array<>();

        for (CharacterDescription characterDesc : Characters.getByType(type)) {
            candidates.add(characterDesc);
        }

        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);

            Character character = new Character(description);

            spawn(character, playerSP);

            characters.add(character);

        }
    }

    private void spawn(Character character, List<List<Float>> playerSP) {
        if (playerSP.isEmpty()) {
            return;
        }

        int index = MathUtils.random(playerSP.size() - 1);

        List<Float> point = playerSP.remove(index);

        character.setPosition(point.get(0), point.get(1));
    }




    public Character getPlayer() {
        return player;
    }

    public Character getKiller(){
        return killer;
    }

    public Array<Character> getCharacters() {
        return characters;
    }
    

    public void update(float deltaTime) {
        player.update(deltaTime);

        

        if (Gdx.input.isKeyJustPressed(Input.Keys.K)){
            player.infiniteStamina(10);
        }

    }

    public void render(SpriteBatch batch) {
        for (Character character : characters) {
            character.render(batch);
        }

        player.render(batch);
    }
}

package com.returntosirandora.match;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterType;
import com.returntosirandora.charactersLogic.Character;
import com.returntosirandora.content.maps.WorldDescription;

public class MatchPlayers {
    private String chrId;

    private Character player;
    private Array<Character> characters = new Array<>();

    private List<List<Float>> availableKillerSP = new ArrayList<>();
    private List<List<Float>> availableSurvivalSP = new ArrayList<>();
    private List<List<Float>> availableProtectorSP = new ArrayList<>();

    public MatchPlayers(String chrId, WorldDescription worldDesc) {
        this.chrId = chrId;

        availableKillerSP.addAll(worldDesc.getKillerSP());
        availableSurvivalSP.addAll(worldDesc.getSurvivalSP());
        availableProtectorSP.addAll(worldDesc.getProtectorSP());

        createSelection();

    }

    private void createSelection() {
        CharacterDescription playerDesc = Characters.get(chrId);
        player = new Character(playerDesc);

        switch (playerDesc.getTypeCharacter()) {
            case KILLER:
                spawn(player, availableKillerSP);
                addRandomPlayers(CharacterType.SURVIVAL, 4, availableSurvivalSP);
                addRandomPlayers(CharacterType.PROTECTOR, 1, availableProtectorSP);
                break;

            case SURVIVAL:
                spawn(player, availableSurvivalSP);
                addRandomPlayers(CharacterType.SURVIVAL, 3, availableSurvivalSP);
                addRandomPlayers(CharacterType.KILLER, 1, availableKillerSP);
                addRandomPlayers(CharacterType.PROTECTOR, 1, availableProtectorSP);
                break;

            case PROTECTOR:
                spawn(player, availableProtectorSP);
                addRandomPlayers(CharacterType.SURVIVAL, 4, availableSurvivalSP);
                addRandomPlayers(CharacterType.KILLER, 1, availableKillerSP);
                break;

            case NOT_ANYBODY:
                break;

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

    public Array<Character> getCharacters() {
        return characters;
    }

    public void update(float deltaTime) {
        player.update(deltaTime);

    }

    public void render(SpriteBatch batch) {
        for (Character character : characters) {
            character.render(batch);
        }

        player.render(batch);
    }

    public void dispose() {
        for (Character character : characters) {
            character.dispose();
        }

        player.dispose();
    }
}

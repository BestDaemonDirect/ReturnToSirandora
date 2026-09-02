package com.returntosirandora.match;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterType;
import com.returntosirandora.charactersLogic.Character;

public class MatchPlayers {
    private Array<Character> characters = new Array<>();
    private String chrId;

    private Character player;

    public MatchPlayers(String chrId) {
        this.chrId = chrId;

        createSelection();
    }

    private void createSelection() {
        CharacterDescription playerDesc = Characters.get(chrId);
        player = new Character(playerDesc);

        switch (playerDesc.getTypeCharacter()) {
            case KILLER:

                addRandomPlayers(CharacterType.SURVIVAL, 4);
                addRandomPlayers(CharacterType.PROTECTOR, 1);
                break;

            case SURVIVAL:
                addRandomPlayers(CharacterType.SURVIVAL, 3);
                addRandomPlayers(CharacterType.KILLER, 1);
                addRandomPlayers(CharacterType.PROTECTOR, 1);
                break;

            case PROTECTOR:
                addRandomPlayers(CharacterType.SURVIVAL, 4);
                addRandomPlayers(CharacterType.KILLER, 1);
                break;

            case NOT_ANYBODY:
                addRandomPlayers(CharacterType.SURVIVAL, 4);
                addRandomPlayers(CharacterType.KILLER, 1);
                addRandomPlayers(CharacterType.PROTECTOR, 1);
                break;

        }

    }

    private void addRandomPlayers(CharacterType type, int amount) {
        Array<CharacterDescription> candidates = new Array<>();

        for (CharacterDescription characterDesc : Characters.getByType(type)) {
            candidates.add(characterDesc);
        }

        candidates.shuffle();

        int actualAmount = Math.min(amount, candidates.size);

        for (int i = 0; i < actualAmount; i++) {
            CharacterDescription description = candidates.get(i);
            Character character = new Character(description);
            characters.add(character);

        }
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

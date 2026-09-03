package com.returntosirandora.match;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.returntosirandora.charactersLogic.Character;

/*

Если игрок играет за SURVIVALS или PROTECTOR то играет конечно музыка playAsEscaper в плане чем ближе идем к KILLER тем звук повышается

Также если Игрок остается один на едине с убийцей - играет полногромкая мелодия LMS_THEME

Если мы играем за убийцу то играем CHASE_THEME но и также если остался один игрок то тоже играем LMS_THEME


*/

public class MatchAudio {
    private static final float CHASE_DISTANCE = 3000f;

    private float chaseVolume = 0f;
    private float worldVolume = 0f;

    private Music WORLD_THEME;
    private Music CHASE_THEME;

    private float MASTER_VOLUME;

    // For chase theme
    private Array<Character> characters = new Array<>();
    private Character player;

    public MatchAudio(FileHandle worldMusicPath, FileHandle chaseMusicPath, float masterVolume) {
        MASTER_VOLUME = masterVolume;

        WORLD_THEME = Gdx.audio.newMusic(worldMusicPath);
        CHASE_THEME = Gdx.audio.newMusic(chaseMusicPath);

        WORLD_THEME.setLooping(true);
        CHASE_THEME.setLooping(true);

        WORLD_THEME.setVolume(0f);
        CHASE_THEME.setVolume(0f);

        WORLD_THEME.play();
        CHASE_THEME.play();
    }

    public void setPlayer(Character player) {
        this.player = player;
    }

    public void setCharacters(Array<Character> characters) {
        this.characters.addAll(characters);
    }

    public void update(float deltaTime) {
        if (!player.isKiller()) {
            playAsEscaper(deltaTime);
        } else {
            CHASE_THEME.setVolume(MASTER_VOLUME);
        }
    }

    private void playAsEscaper(float deltaTime) {
        float closestDistance = Float.MAX_VALUE;

        for (Character character : characters) {

            if (!character.isKiller()) {
                continue;
            }

            float distance = player.getPosition().dst(character.getPosition());

            closestDistance = Math.min(closestDistance, distance);
        }

        float targetVolume = 0f;

        if (closestDistance < CHASE_DISTANCE) {
            targetVolume = 1f - closestDistance / CHASE_DISTANCE;
        }

        targetVolume = MathUtils.clamp(targetVolume, 0f, 1f);

        chaseVolume = MathUtils.lerp(chaseVolume, targetVolume, 5f * deltaTime);
        worldVolume = MathUtils.lerp(worldVolume, 1f - targetVolume, 5f * deltaTime);

        WORLD_THEME.setVolume(MathUtils.clamp(worldVolume * MASTER_VOLUME, 0f, 1f));
        CHASE_THEME.setVolume(MathUtils.clamp(chaseVolume * MASTER_VOLUME, 0f, 1f));
    }

    public void dispose() {
        WORLD_THEME.dispose();
        CHASE_THEME.dispose();
    }
}

package com.bestdaemon.returntosirandora.game.audio;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.game.audio.staff.SoundEffect;
import com.bestdaemon.returntosirandora.game.audio.staff.Track;
import com.bestdaemon.returntosirandora.game.match.Match;
import com.bestdaemon.returntosirandora.interfaces.MatchReloadable;
import com.bestdaemon.utils.DistanceUtils;


public class MatchAudioController implements MatchReloadable {
    public enum ThemeState {
        DEFAULT,
        LAST_PERSON,
        SAVE_PERSON
    }

    private static final float SOUND_DISTANCE = 300f;
    private static final float CHASE_DISTANCE = 350f;
    private static final float CHASE_EXIT_DISTANCE = 425f;
    private static final float DEFAULT_FADE = 0.25f;

    private float speedDump = 1f;
    private boolean isDumpMusic;
    private boolean isChasing;

    private CharacterContract player;
    private CharacterContract killer;

    private ThemeState currentTheme = ThemeState.DEFAULT;

    private final Array<SoundEffect> soundEffects = new Array<>();

    private final Track worldTrack;
    private final Track chaseTrack;
    private final Track lastTrack;
    private final Track saveTrack;

    public MatchAudioController(){
        worldTrack = Track.empty();
        chaseTrack = Track.empty();

        lastTrack = Track.empty();
        saveTrack = Track.empty();
    }

    @Override
    public void reload(Match match){
        if (match == null) {
            player = null;
            killer = null;
            return;
        }

        this.player = match.getPlayers().getPlayer();
        this.killer = match.getPlayers().getKiller();

        // Tracks
        String worldThemeId = match.getWorld().description().musicId();

        if (worldThemeId == null){
            worldThemeId = match.getWorld().description().getId();
        }

        worldTrack.setMusic(worldThemeId);
        chaseTrack.setMusic(killer.description().getId() + ":chase");

        lastTrack.setMusic("default:lms");

        if (player.description().isProtector()){
            saveTrack.setMusic(player.description().getId() + ":save");
        }
    }

    public void detach() {
        saveTrack.stop();
        lastTrack.stop();
        chaseTrack.stop();
        worldTrack.stop();

        player = null;
        killer = null;

        currentTheme = ThemeState.DEFAULT;
        isDumpMusic = false;

        soundEffects.clear();
    }


    public void setSpeedDump(float speedDump){
        this.speedDump = speedDump;
    }

    public void setDumpMusic(boolean isDumpMusic){
        this.isDumpMusic = isDumpMusic;
    }

    public boolean isDumpMusic(){
        return isDumpMusic;
    }


    public void setState(ThemeState themeState){
        currentTheme = themeState;
    }

    public Track lastTrack(){
        return lastTrack;
    }

    public void addSound(SoundEffect soundEffect){
        soundEffects.add(soundEffect);
    }


    public void update(float deltaTime){
        if (player == null || killer == null){
            return;
        }

        float distance = player.getPosition().dst(killer.getPosition());

        for (int i = soundEffects.size - 1; i >= 0; i--){
            SoundEffect soundEffect = soundEffects.get(i);

            soundEffect.play();

            if (soundEffect.originType == SoundEffect.SoundOrigin.LOCAL){
                soundEffects.removeIndex(i);
                continue;
            }

            boolean canDelete = soundEffect.update(deltaTime);
            float soundDistance = player.getPosition().dst(soundEffect.source);
            float soundDirx = soundEffect.source.x - player.getPosition().x;


            soundEffect.volume = DistanceUtils.proximity(soundDistance, SOUND_DISTANCE);
            soundEffect.pan = MathUtils.clamp(soundDirx / SOUND_DISTANCE, -1f, 1f);

            soundEffect.updateSound();

            if (canDelete){
                soundEffects.removeIndex(i);
            }
        }


        if (isDumpMusic) {
            lastTrack.fadeOut(deltaTime * speedDump, true);
            saveTrack.fadeOut(deltaTime * speedDump, true);
            chaseTrack.fadeOut(deltaTime * speedDump, true);
            worldTrack.fadeOut(deltaTime * speedDump, true);

        } else if (currentTheme == ThemeState.SAVE_PERSON && player.description().isProtector()){
            saveTrack.play().fadeIn(deltaTime * speedDump);
            lastTrack.fadeOut(deltaTime * speedDump, true);
            chaseTrack.fadeOut(deltaTime * speedDump, true);
            worldTrack.fadeOut(deltaTime * speedDump, true);

        } else if (currentTheme == ThemeState.LAST_PERSON){
            lastTrack.play().fadeIn(deltaTime * speedDump);
            saveTrack.fadeOut(deltaTime * speedDump, true);
            chaseTrack.fadeOut(deltaTime * speedDump, true);
            worldTrack.fadeOut(deltaTime * speedDump, true);

        } else {
            saveTrack.fadeOut(deltaTime * speedDump, true);
            lastTrack.fadeOut(deltaTime * speedDump, true);

            if (player.description().isKiller()){
                chaseTrack.play().fadeIn(deltaTime * speedDump);
                worldTrack.fadeOut(deltaTime * speedDump, true);
                return;
            }

            if (distance <= CHASE_DISTANCE) {
                isChasing = true;
            } else if (distance >= CHASE_EXIT_DISTANCE) {
                isChasing = false;
            }

            if (isChasing) {
                worldTrack.fadeOut(deltaTime * DEFAULT_FADE);
                chaseTrack.play().fadeIn(deltaTime * DEFAULT_FADE);
            } else {
                chaseTrack.fadeOut(deltaTime * DEFAULT_FADE);
                worldTrack.play().fadeIn(deltaTime * DEFAULT_FADE);
            }

        }
    }
}

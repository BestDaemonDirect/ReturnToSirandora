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

    public static final float SOUND_DISTANCE = 575f;
    public static final float CHASE_DISTANCE = 650f;

    private float speedDump = 1f;
    private boolean isDumpMusic;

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
        float targetVolume = DistanceUtils.proximity(distance, CHASE_DISTANCE);
        float alpha = MathUtils.clamp(deltaTime * 3, 0, 1);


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
            worldTrack.play();
            chaseTrack.play();
            saveTrack.fadeOut(deltaTime * speedDump, true);
            lastTrack.fadeOut(deltaTime * speedDump, true);

            if (!player.description().isKiller()){

                chaseTrack.volume = MathUtils.lerp(chaseTrack.volume, targetVolume, alpha);
                worldTrack.volume = MathUtils.lerp(worldTrack.volume, 1f - targetVolume, alpha);

                chaseTrack.setVolume();
                worldTrack.setVolume();
            } else {
                chaseTrack.fadeIn(deltaTime * speedDump);
                worldTrack.setVolume(0f);
            }
        }
    }
}

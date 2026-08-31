package com.returntosirandora.scenes;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.Array;
import com.returntosirandora.GameCamera;
import com.returntosirandora.World;
import com.returntosirandora.blocks.BaseBlock;
import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.charactersLogic.Character;
import com.returntosirandora.ui.RTSLabel;
import com.returntosirandora.utils.UPath;

public class GamePlay extends BaseScene {
    GameCamera camera;
    SpriteBatch batch;

    World world;
    Character player;

    Music WORLD_THEME;

    RTSLabel label;

    @Override
    public void create(String sceneName) {

        // Batch camera
        camera = new GameCamera();
        batch = new SpriteBatch();

        String chrId = router.getSceneData().getOrDefault("chrId", "fred");
        String mapId = router.getSceneData().getOrDefault("mapId", "test");

        player = new Character(Characters.get(chrId));

        Array<BaseBlock> blocks = new Array<>();

        blocks.add(new BaseBlock(100, 100));
        blocks.add(new BaseBlock(200, 100));
        blocks.add(new BaseBlock(300, 100));
        player.setBlocks(blocks);

        world = new World(UPath.maps(mapId + ".tmx"), batch);

        label = new RTSLabel(32);
        mainStage.addActor(label);

        WORLD_THEME = Gdx.audio.newMusic(UPath.music("world-theme/castle.ogg"));
        WORLD_THEME.setLooping(true);
        WORLD_THEME.setVolume(settings.get("music.volume", Float.class));
        // WORLD_THEME.play();

    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
        player.update(deltaTime);
        camera.update(deltaTime, player.getX(), player.getY());

        label.setText((int) player.getStamina());
        label.setColor(!player.isExhausted() ? Color.WHITE : Color.RED);

    }

    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        camera.resize(width, height);

    }

    @Override
    public void render() {

        world.setView(camera.getCamera());
        batch.setProjectionMatrix(camera.getCombined());

        world.render(0);

        batch.begin();

        player.render(batch);

        batch.end();

        world.render(1);

        super.render();
    }

    @Override
    public void end() {
        super.end();
        batch.dispose();
        player.end();

        world.dispose();

        WORLD_THEME.dispose();
    }
}

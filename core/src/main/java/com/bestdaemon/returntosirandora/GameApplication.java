package com.bestdaemon.returntosirandora;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL30;

import com.bestdaemon.returntosirandora.content.Characters;
import com.bestdaemon.returntosirandora.content.Titles;
import com.bestdaemon.returntosirandora.content.Usernames;
import com.bestdaemon.returntosirandora.content.Worlds;
import com.bestdaemon.returntosirandora.game.config.CharacterOptions;
import com.bestdaemon.returntosirandora.game.config.PlayerProfile;
import com.bestdaemon.returntosirandora.screens.ScreenManager;

import com.bestdaemon.returntosirandora.ui.utils.FontManager;
import com.bestdaemon.utils.Path;

import games.pixscape.runtime.engine.PixscapeEngine;

public class GameApplication extends Game {
    public static final String GAME_VERSION = "0.1.0";
    public static boolean SPECIAL_OPTIONS = false;
    public static final float WIN_SCALE = 0.65f;

    private PixscapeEngine engine;
    private ScreenManager screenManager;

    @Override
    public void create() {

        initAllContent();

        CharacterOptions.instance.load();
        PlayerProfile.instance.load();

        engine = new PixscapeEngine().setAssetManager(GameAssets.instance.getAssetManager());

        FileHandle projectJson = Gdx.files.internal(PixscapeEngine.RUNTIME_DIR_NAME + "/project.json");

        engine.loadProject(projectJson.parent().parent());

        screenManager = new ScreenManager(this, engine);
        screenManager.showGame();
        //screenManager.showMenu();

    }


    private void initAllContent(){
        Characters.init();
        Usernames.init();
        Titles.init();
        Worlds.init();

        GameAssets.init();

        // Fonts
        FontManager.instance.getFont(FontManager.SIZE2);
        FontManager.instance.getFont(FontManager.SIZE4);
        FontManager.instance.getFont(FontManager.SIZE8);
        FontManager.instance.getFont(FontManager.SIZE16);
        FontManager.instance.getFont(FontManager.SIZE32);
        FontManager.instance.getFont(FontManager.SIZE64);
        FontManager.instance.getFont(FontManager.SIZE128);

        // Sound
        GameAssets.instance.registerSound("killers-wins", Path.sound("game/killers-wins.wav"));
        GameAssets.instance.registerSound("survivors-wins", Path.sound("game/survivors-wins.wav"));
        GameAssets.instance.registerSound("survival-killed", Path.sound("game/survival-killed.wav"));

        // World
        GameAssets.instance.registerMusic("fallen-garden", Path.music("world/fallen-garden.ogg"));
        GameAssets.instance.registerMusic("castle", Path.music("world/castle.ogg"));

        // Chase
        GameAssets.instance.registerMusic("dreadmatrix:chase", Path.music("chase/dreadmatrix.ogg"));
        GameAssets.instance.registerMusic("fred:chase", Path.music("chase/fred.ogg"));

        // Protector save him\her
        GameAssets.instance.registerMusic("hank:save", Path.music("lps/good-luck.ogg"));

        // Lms
        GameAssets.instance.registerMusic("hank:dreadmatrix", Path.music("chase/hank-dreadmatrix.ogg"));
        GameAssets.instance.registerMusic("remi:lms", Path.music("lps/flower-girl.ogg"));

        GameAssets.instance.registerMusic("default:lms", Path.music("lps/default.ogg"));

        // Spritesheet
        GameAssets.instance.registerAtlas("ui", Path.images("ui.atlas"));

        GameAssets.instance.finishAllWork();

    }





    @Override
    public void resize(int width, int height) {
        super.resize(width, height);
        engine.resize(width, height);
    }

    @Override
    public void render() {
        float deltaTime = Math.min(Gdx.graphics.getDeltaTime(), 1f/60f);

        engine.update(deltaTime);
        screenManager.update(deltaTime);

        Gdx.gl.glClearColor(0.2f, 0.2f, 0.2f, 1f);
        Gdx.gl.glClear(GL30.GL_COLOR_BUFFER_BIT);

        engine.render();
        super.render();

    }

    @Override
    public void dispose() {
        super.dispose();

        screenManager.dispose();

        FontManager.instance.dispose();

        if (engine != null) {
            engine.dispose();
        }

        GameAssets.dispose();

    }





}

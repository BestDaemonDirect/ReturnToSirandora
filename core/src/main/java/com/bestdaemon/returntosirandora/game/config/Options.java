package com.bestdaemon.returntosirandora.game.config;


import com.badlogic.gdx.Input;

public class Options extends Savable<Options> {
    public static Options instance = new Options();

    public int key_ability_1 = Input.Keys.NUM_1;
    public int key_ability_2 = Input.Keys.NUM_2;
    public int key_ability_3 = Input.Keys.NUM_3;
    public int key_ability_4 = Input.Keys.NUM_4;

    public int key_forward = Input.Keys.W;
    public int key_backward = Input.Keys.S;
    public int key_strafe_left = Input.Keys.A;
    public int key_strafe_right = Input.Keys.D;

    public int key_sprint_left = Input.Keys.SHIFT_LEFT;
    public int key_sprint_right = Input.Keys.SHIFT_RIGHT;

    public int key_crouch_left = Input.Keys.CONTROL_LEFT;
    public int key_crouch_right = Input.Keys.CONTROL_RIGHT;

    public int key_escape = Input.Keys.ESCAPE;

    public boolean vsyncEnabled = true;
    public boolean fullscreen = false;

    public int fpsLimit = 120;

    public float musicVolume = 1.0f;
    public float sfxVolume = 0.75f;

    private Options() {}

    @Override
    protected Class<Options> getType() {
        return Options.class;
    }

    @Override
    protected String getPath() {
        return "save/options.json";
    }

    @Override
    protected void loadData(Options data) {
        vsyncEnabled = data.vsyncEnabled;
        fullscreen = data.fullscreen;
        fpsLimit = data.fpsLimit;

        musicVolume = data.musicVolume;
        sfxVolume = data.sfxVolume;

        key_ability_1 = data.key_ability_1;
        key_ability_2 = data.key_ability_2;
        key_ability_3 = data.key_ability_3;
        key_ability_4 = data.key_ability_4;

        key_forward = data.key_forward;
        key_backward = data.key_backward;
        key_strafe_left = data.key_strafe_left;
        key_strafe_right = data.key_strafe_right;

        key_sprint_left = data.key_sprint_left;
        key_sprint_right = data.key_sprint_right;

        key_crouch_left = data.key_crouch_left;
        key_crouch_right = data.key_crouch_right;

        key_escape = data.key_escape;
    }
}

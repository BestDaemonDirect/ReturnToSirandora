package com.bestdaemon.returntosirandora.game.config;

public class CharacterOptions extends Savable<CharacterOptions> {

    public static CharacterOptions instance = new CharacterOptions();

    public float max_speed_limit = 2250f;
    public float min_speed_limit = 50f;

    public float sprint_multiplier = 1.7f;
    public float low_hp_multiplier = 0.45f;

    public float exhausted_regen_multiplier = 0.5f;
    public float exhausted_recovery_threshold = 0.37f;

    public float stamina_regen_timer = 1.2f;


    public int max_abilities = 4;

    private CharacterOptions(){}

    @Override
    protected String getPath() {
        return "properties/characters.json";
    }

    @Override
    protected Class<CharacterOptions> getType() {
        return CharacterOptions.class;
    }

    @Override
    protected void loadData(CharacterOptions data) {
        max_abilities = data.max_abilities;;

        max_speed_limit = data.max_speed_limit;
        min_speed_limit = data.min_speed_limit;

        sprint_multiplier = data.sprint_multiplier;
        low_hp_multiplier = data.low_hp_multiplier;

        exhausted_regen_multiplier = data.exhausted_regen_multiplier;
        exhausted_recovery_threshold = data.exhausted_recovery_threshold;

        stamina_regen_timer = data.stamina_regen_timer;
    }
}

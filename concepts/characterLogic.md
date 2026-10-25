



LmsMusicResolver(player, killer){

    if (!player.isKiller)
        String themePath = player.getLmsThemes().get(player.toString() + ":" + killer.toString()); 
        if (themePath == null)
            return Music(player.getDefautlLmsThemePath())
        else 
            return Music(themePath)

    else
        


}


{
    "anim": [
        {"name": "attack-0", "atlasName": "chrAttack0", "dur": 0.1, "loop": true}
    ],

    "render": {
        "flipx": true, 
        "flipy": false,
        
        "width": 128,
        "height": 128,
        
        "offsetX": 0,
        "offsetY": 0
    }

    "attribute": {
        "hp": 100,
        "speed": 520,
        "stamina": 120,
        "staminaDrain": 15,
        "staminaRegen": 45,
        "chaseDistance": 3000
    },

    "path.spritesheet": "dreadmatrix.atlas",
    "path.icon": "dreadmatrix-icon",

    "path.soundtracks": [
        "chaseTheme": "dreadmatrix.ogg",
        "saveTheme": "not-for-killer.ogg",
        "lmsThemes": {
            "default": "exponent-strategy.ogg",
            "hank-dreadmatrix": "calm-and-dread.ogg"
        }
    ],


    "skins": [
        {"name": "The Great Attractor Matrix", "cost": 1500, "rarity": "COMMON"}
    ],

    "abilities": {
        "ability-1": {
            "name": "No Math",
            "desc": "...",
            "path.icon": "abilityDreadMatrix0",
            "attribute.coolDown": 15,

            "class": [
                {"name": "com.bestdaemon.returntosirandora.ability.abilities.SpeedBoost"},
                {"name": "com.bestdaemon.returntosirandora.ability.abilities.InfiniteStamina"}
            ]
        },
        "ability-2": {
            "name": "NULL",
            "desc": "...",
            "path.icon": "",
            "attribute.coolDown": 999

            "class": []
            
        }
    },

    "titleDescription": "Some titleDescription"
}

Персонаж также должен иметь свои способности из Button Combat 
И также основную атаку исключенно для выживших. 
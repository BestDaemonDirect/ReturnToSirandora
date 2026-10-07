

Character anim notation

Нотация анимации BaseCharacter

"name" - Имя словаря
"atlasName" - Имя региона атласа
"loop" - default is true
"dur" - default is 0.1



{
    "anim": [
        {"name": "attack-0", "atlasName": "chrAttack0", "dur": 0.1, "loop": true}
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
                {"name": "com.bestdaemon.returntosirandora.abilityLogic.abilities.SpeedBoost"},
                {"name": "com.bestdaemon.returntosirandora.abilityLogic.abilities.InfiniteStamina"}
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
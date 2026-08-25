


Character description 
Character logic 
Attack logic

Ability description
Ability logic

Character

# Register characters with JSON
public static final CharacterDescription FRED = new Character.Builder("killers/fred.json").build()

{
    "name": "Fred",

    "description": "Just killer with kitchen knife",

    "title": {"title": "Afraid me", "type": 0},

    "assets": {
        "portrait": "fred-icon",
        "skins": {
            "default": "killers/fred/fred.atlas",
            "0": "killers/fred/skins-0/fred.atlas"
        }
    },

    "attribute": {
        "damage": 100,
        "health": 1400,
        "speed": 250,
        "speedUp": 450,
        "stamina": 120,
    },

    "meta": {
        "chrType": "killer",
        "chrClass": "tank",
        "chrRarity": "common"
    }
}


# First concept of player
Character FRED = new CharacterLogic(FRED_DESCRIPTION, FRED_ABILITY_1, FRED_ABILITY_2, FRED_ATTACK);

# Character animation state atlas
1. Idle
2. Walking
3. Attack
4. Attack walking
5. Ability 1
6. Ability 2
7. Stunned
8. Low health
9. Low health walking
10. Dead

(Also we can inheritante Character class for extra animation state)



If chrType is KILLER we play chase theme all game
Else chrType is SURVIVAL or DEFENDER we has 2 background musics as WORLD_THEME and CHASE_THEME


Client side has UI description about character health, stamina, speed and information about players


# Skin registrator

Я понял важную вещь, придумал некое архитектурное свойство, в плане 
Создаем сначала скины Json и потом привязываем ключ мой эти скины относятся к персонажу 0 (Fred)

И далее регистратор регает их в HashMap<int, List<CharacterSkinDescription>> и дальше уже сам CharacterDescription получает список скинов по своему айди

Что насчет состояние персонажа который описавает какой на нем скин или нету скина так будет просто тупо переменная в config как currentSkin если он null то используем
спрайтлист самого персонажа по умолчания если не null и там хранится айди скина то получаем его и тд

# First concept of player


character player = new Character(Characters.FRED);
player.setPos(0, 0);
player.create();

Игрок отвечает за коллизию с миром, с игроками, их существеннами способностями и прочее

player.setAbility1();
player.setAbility2();
player.setAttack();

# Базовые вещи которые следует для анимации
Итак для персонажей и их скинов будем использовать атласы.
Но все же будет базовые вещи такие как AnimationState

1. IDLE
2. WALK
3. RUN
4. STUNNED
5. LOW_HEALTH
6. LOW_HEALTH WALK
7. DEAD

Также мы можем переопределять персонажей и менять состояния для атак способнестей и прочее.




# World

Class Tiles:
1. NotSolid
2. Solid
3. FastBlock
4. SlowBlock
5. Bush

класс World просто загружает карту и проверяет 6 игроков на коллизии тайлов и каждый вызывает свою логику и меняет повидение при касании

NotSolid действительно нечего не делает Solid стенка которая не дает пойти игроку FastBlock увеличивает скорость персонажа SlowBlock уменьшает скорость персонажа
Bust прячет игрока в кустах.


TODO:

Player world collision (Hitboxes)
Player to player collision 
Player attack
Player abilities


images/atlas/characters/fred/fred.atlas
images/atlas/skins/fred/0/0.atlas















Модификаторы игрока

1. Стан - игрок не может двигатся WASD +++
2. Призрак - игрок игнорирует только припятсвия
3. Бесконечная стамина - игрок не может тратить свою стамину бесконечный бег +++
4. Ускорение - игрок повышает скорость на N процентов
5. Замедление - игрок понижает скорость на N процентов
6. Замедление-стамины - стамина игрока понижается на N процентов


Игнор и Призрак - игнорируют припятсвия блоки атаки коллизий кроме Esolid


# CharacterDescription update

{
    "chrId": "dreadmatrix",

    "name": "Dread Matrix",
    "desc": "Mat4x4",

    "type": "KILLER",
    "class": "AMBUSHER",
    "rarity": "LEGENDARY",

    "path": {
        "atlas": null,
        "portrait": "chrDreadMatrix,
        "chaseTheme": "chase/dreadmatrix.wav",

        "animations": [
            {"key": "chrIdle", "index": 0},
            
        ]

    },

    "attribute": {
        "health": 9999,
        "speed": 300,
        "speedUp": 450,
        "stamina": 250
    }
}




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



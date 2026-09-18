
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
    "anim": [
        {"akey": "chrIdle", "int": 0},
        {"akey": "chrWalk", "int": 1}
    ]
}

desc.getAnim() -> returns Array<ObjectMap>

// Base chrIdle, chrWalk, chrStun, chrRun

for (StringMap anim : ...){
    animations.put(anim.get("int"), new Animation<>(0.1f, anim.get("akey), Animation.PlayMode.LOOP))
}


import random


class Character:
    def __init__(self, x, y):
        self.x, self.y = x, y

    def __repr__(self):
        return f"{self.x} - {self.y}"


CHARACTERS = []

RANDOM_POSITIONS = [
    [100, 100],
    [1500, 500],
    [9, 9],
    [1, 0],
    [0, 1],
    [100, 200]

]

for i in range(6):
    position = random.choice(RANDOM_POSITIONS)
    RANDOM_POSITIONS.remove(position)
    CHARACTERS.append(Character(*position))
    

print(CHARACTERS)
import random


class ChrImitation:
    def __init__(self, name):
        self.name = name

    def __repr__(self):
        return self.name




FRED = ChrImitation("Fred")
DREADMATRIX = ChrImitation("DreadMatrix")

LOU = ChrImitation("Lou")
WILL = ChrImitation("Will")
REMI = ChrImitation("Remi")
SUMMON = ChrImitation("Summon")

HANK = ChrImitation("Hank")


CHARACTERS = []

SURVIVALS = [LOU, WILL, REMI, SUMMON]

KILLERS = [FRED, DREADMATRIX]

PROTECTORS = [HANK]

def addRandomCharacter(types, amount: int):
    for i in range(amount):
        CHARACTERS.append(random.choice(types))



addRandomCharacter(SURVIVALS, 3)
addRandomCharacter(KILLERS, 1)
addRandomCharacter(PROTECTORS, 1)

print(CHARACTERS)
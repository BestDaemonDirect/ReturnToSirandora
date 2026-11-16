


все состояние персонажа для анимаций

chrIdle, chrWalk, chrRun, chrStun
chrIdleLh, chrWalkLh, chrStunLh,
chrDead

chrAttack, chrAttackWalk, chrAttackRun

visual effect:

shield
potion
stun
ghost

custom (attack)


GHOST_EFFECT_I = new GhostEffect(5f);
GHOST_EFFECT_II = new GhostEffect(15f, group="ghost-2");

BETTER_SPEED_I = new SpeedModifier(5f, 2f, true, group="speed-1");

gameData:

{

    "characters": {
        "currentSurvivalId": "lou",
        "currentProtectorId": "hank",
        "currentKillerId": "fred",

        "achievements: [
            {"name": ""}
        ],

        "character": {
            "lou": {
                "unlocked": true,
                "points": 0,
                "currentSkin": null,
                "skinIds": ["1", "2", "3"]
            }, 
            "hank": {
                "unlocked": true,
                "points": 0,
                "currentSkin": null,
                "skinIds": ["1"]
            },
            "fred": {
                "unlocked": true,
                "points": 0,
                "currentSkin": null,
                "skinIds": ["1", "2"]
            }
        }
    }

}





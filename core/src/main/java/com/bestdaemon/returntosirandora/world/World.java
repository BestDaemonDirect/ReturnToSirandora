package com.bestdaemon.returntosirandora.world;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Body;
import com.badlogic.gdx.utils.Array;

import com.bestdaemon.returntosirandora.character.CharacterContract;
import com.bestdaemon.returntosirandora.character.combat.CombatContactListener;
import com.bestdaemon.returntosirandora.character.combat.CombatAttack;
import com.bestdaemon.returntosirandora.descriptions.WorldDescription;
import com.bestdaemon.utils.Logs;

import games.pixscape.runtime.api.EntityRef;
import games.pixscape.runtime.api.PixscapeAPI;


public class World implements WorldContract{

    // Main
    private WorldDescription description;
    private com.badlogic.gdx.physics.box2d.World physic;
    private PixscapeAPI api;

    private final Array<CombatAttack> projectiles = new Array<>();

    // Spawn points
    private final Array<Vector2> protectorSpawns = new Array<>();
    private final Array<Vector2> survivalSpawns = new Array<>();
    private final Array<Vector2> killerSpawns = new Array<>();
    private final Array<Vector2> ghostSpawns = new Array<>();

    // Characters
    private final Array<CharacterContract> characters = new Array<>();

    // Size
    private float ppm; // Pixel per Meter

    public World(WorldDescription description, PixscapeAPI api) {
        this.api = api;
        this.ppm = api.physics().pixelsPerMeter();
        this.physic = api.physics().box2dWorld();
        this.description = description;

        physic.setContactListener(new CombatContactListener(this));

        createSpawnpoints();

    }

    private void createSpawnpoints(){
        for (EntityRef point : api.entities().findAllByLayerName("spawns")){
            int role = point.properties().getInt("role", -1);

            switch (role){
                case 0 -> survivalSpawns.add(point.transform().xy());
                case 1 -> killerSpawns.add(point.transform().xy());
                case 2 -> protectorSpawns.add(point.transform().xy());
                case 3 -> ghostSpawns.add(point.transform().xy());
                default -> Logs.warning("role is not defined: " + point.stableId());
            }
        }
    }


    @Override
    public void addAttack(CombatAttack attack) {
        attack.spawn();
        projectiles.add(attack);
    }

    @Override
    public CharacterContract findCharacter(Body body) {
        for (CharacterContract c : characters) {
            if (c.body() == body) return c;
        }
        return null;
    }

    public void update(float delta) {
        for (int i = projectiles.size - 1; i >= 0; i--) {

            CombatAttack p = projectiles.get(i);
            p.update(delta);

            if (p.isDead()) {
                p.reset();
                projectiles.removeIndex(i);
            }
        }
    }


    // Getter
    @Override public float ppm(){return ppm;}
    @Override public PixscapeAPI api(){return api;}
    @Override public com.badlogic.gdx.physics.box2d.World physics(){return physic;}
    @Override public WorldDescription description(){return description;}


    // Characters
    public void addCharacter(CharacterContract character) {
        characters.add(character);
    }

    public void removeCharacter(CharacterContract character) {
        characters.removeValue(character, true);
    }


    // Spawn points
    public Array<Vector2> ghostSpawns(){
        return new Array<>(ghostSpawns);
    }

    public Array<Vector2> survivalSpawns(){
        return new Array<>(survivalSpawns);
    }
    public Array<Vector2> protectorSpawns(){
        return new Array<>(protectorSpawns);
    }
    public Array<Vector2> killerSpawns(){
        return new Array<>(killerSpawns);
    }
}

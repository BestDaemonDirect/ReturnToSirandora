package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.ui.ImageShader;
import com.bestdaemon.utils.Path;

public class PlayerBar extends Group  {
    Image background;
    Image playerIcon;

    public PlayerBar(Character player, TextureAtlas uiAtlas){

        Drawable backgroundDrawable = new TextureRegionDrawable(uiAtlas.findRegion("UserBackground"));
        background = new Image(backgroundDrawable);

        //ShaderProgram shader = new ShaderProgram(Path.shader("vertex/base.vert"),
          //      Path.shader("fragment/set_color.frag"));


        Drawable iconDrawable = new TextureRegionDrawable(uiAtlas.findRegion(player.description().iconId()));
        playerIcon = new Image(iconDrawable);

        addActor(background);
        addActor(playerIcon);

        setSize(64, 64);
        setScale(3);


    }
}

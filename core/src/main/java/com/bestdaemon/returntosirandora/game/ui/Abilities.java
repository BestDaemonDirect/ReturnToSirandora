package com.bestdaemon.returntosirandora.game.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;

import com.bestdaemon.returntosirandora.character.Character;
import com.bestdaemon.returntosirandora.character.ability.Ability;
import com.bestdaemon.returntosirandora.ui.utils.FontManager;


public class Abilities extends Table {

    protected static final Color colorOver = new Color(0.8f, 0.8f, 0.8f, 1f);
    protected static final Color colorDisabled = new Color(0.4f, 0.4f, 0.4f, 1f);

    protected Character player;
    protected Ability abl1;
    protected Ability abl2;

    Label ablLabel1;
    Label ablLabel2;

    Button ablButton1;
    Button ablButton2;

    Image ablBlocked1;
    Image ablBlocked2;


    public Abilities(Character player, TextureAtlas uiAtlas){
        this.player = player;
        this.abl1 = player.ability1();
        this.abl2 = player.ability2();

        Label.LabelStyle labelStyle = new Label.LabelStyle();

        labelStyle.font = FontManager.instance.getFont(FontManager.SIZE32);

        TextureRegion ablIcon1 = uiAtlas.findRegion(abl1.description().iconKey());
        TextureRegion ablIcon2 = uiAtlas.findRegion(abl2.description().iconKey());

        if (ablIcon1 == null){
            ablIcon1 = uiAtlas.findRegion("abilityUndefined");
        }

        if (ablIcon2 == null){
            ablIcon2 = uiAtlas.findRegion("abilityUndefined");
        }


        TextureRegion ablBorder = uiAtlas.findRegion("abilityBorder");
        TextureRegion ablBlocked = uiAtlas.findRegion("Blocked");

        TextureRegionDrawable ablUp1 = new TextureRegionDrawable(ablIcon1);
        TextureRegionDrawable ablUp2 = new TextureRegionDrawable(ablIcon2);

        Drawable ablOver1 = ablUp1.tint(colorOver);
        Drawable ablOver2 = ablUp2.tint(colorOver);

        Drawable ablDisabled1 = ablUp1.tint(colorDisabled);
        Drawable ablDisabled2 = ablUp2.tint(colorDisabled);

        Button.ButtonStyle ablStyle1 = new Button.ButtonStyle();
        Button.ButtonStyle ablStyle2 = new Button.ButtonStyle();

        ablStyle1.up = ablUp1;
        ablStyle1.over = ablOver1;
        ablStyle1.down = ablUp1;
        ablStyle1.disabled = ablDisabled1;

        ablStyle2.up = ablUp2;
        ablStyle2.over = ablOver2;
        ablStyle2.down = ablUp2;
        ablStyle2.disabled = ablDisabled2;


        ablLabel1 = new Label("", labelStyle);
        ablLabel2 = new Label("", labelStyle);

        Image ablImage1 = new Image(ablBorder);
        Image ablImage2 = new Image(ablBorder);

        ablBlocked1 = new Image(ablBlocked);
        ablBlocked2 = new Image(ablBlocked);

        ablBlocked1.setTouchable(Touchable.disabled);
        ablBlocked2.setTouchable(Touchable.disabled);

        ablBlocked1.setVisible(false);
        ablBlocked2.setVisible(false);

        ablLabel1.setTouchable(Touchable.disabled);
        ablLabel2.setTouchable(Touchable.disabled);
        ablImage1.setTouchable(Touchable.disabled);
        ablImage2.setTouchable(Touchable.disabled);

        ablButton1 = new Button(ablStyle1);
        ablButton2 = new Button(ablStyle2);

        ablButton1.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!ablButton1.isDisabled()){
                    abl1.apply(player);
                }
            }
        });

        ablButton2.addListener(new ClickListener(){
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!ablButton2.isDisabled()){
                    abl2.apply(player);
                }
            }
        });

        Stack iconStack1 = new Stack();
        iconStack1.add(ablButton1);
        iconStack1.add(ablImage1);
        iconStack1.add(ablBlocked1);

        Table abilityRoot1 = new Table();
        abilityRoot1.add(iconStack1).size(128, 128);
        abilityRoot1.row();
        abilityRoot1.add(ablLabel1).padTop(5);


        Stack iconStack2 = new Stack();
        iconStack2.add(ablButton2);
        iconStack2.add(ablImage2);
        iconStack2.add(ablBlocked2);

        Table abilityRoot2 = new Table();
        abilityRoot2.add(iconStack2).size(128, 128);
        abilityRoot2.row();
        abilityRoot2.add(ablLabel2).padTop(5);

        add(abilityRoot1).padRight(20);
        add(abilityRoot2).padLeft(20);

    }

    @Override
    public void act(float delta) {
        super.act(delta);

        float ability1Timer = abl1.coolDownTimer();
        float ability2Timer = abl2.coolDownTimer();

        if (ability1Timer > 0 && abl1.isCoolDown()) {
            ablLabel1.setText(String.format("%.1f", ability1Timer));
        } else {
            ablLabel1.setText("");
        }

        if (ability2Timer > 0 && abl2.isCoolDown()) {
            ablLabel2.setText(String.format("%.1f", ability2Timer));
        } else {
            ablLabel2.setText("");
        }

        boolean disabled1 = !abl1.isWorking() && (abl1.coolDownTimer() > 0 || abl2.isWorking());
        boolean disabled2 = !abl2.isWorking() && (abl2.coolDownTimer() > 0 || abl1.isWorking());

        ablButton1.setDisabled(disabled1);
        ablButton2.setDisabled(disabled2);

        ablBlocked1.setVisible(disabled1);
        ablBlocked2.setVisible(disabled2);

    }

}

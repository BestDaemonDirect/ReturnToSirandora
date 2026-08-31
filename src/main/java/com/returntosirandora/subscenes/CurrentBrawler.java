package com.returntosirandora.subscenes;

import java.util.Map;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Align;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterClass;
import com.returntosirandora.characters.enums.CharacterRarity;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.UPath;

public class CurrentBrawler extends BaseSubScene {

        private BitmapFont font16;
        private BitmapFont font18;
        private BitmapFont font20;
        private BitmapFont font32;

        private Label name;
        private Label description;
        private Label ability1;
        private Label ability2;
        private Label characterType;
        private Label characterRarity;
        private Image characterClass;
        private Image portrait;

        private Label health;
        private Label speed;
        private Label sprintSpeed;
        private Label stamina;

        private Drawable portraitTexture;

        private CharacterDescription character = Characters.getNull();

        @Override
        public void show(Map<String, String> subSceneInfo) {
                super.show(subSceneInfo);
                String chrId = subSceneInfo.get("chrId");
                character = Characters.get(chrId);

                portraitTexture = menu.drawables.getDrawable(UPath.images("portrait/" + character.getPortraitPath()));

                name.setText(character.getName());
                description.setText(character.getDescription());

                if (character.getClassCharacter() != CharacterClass.UNDEFINED) {
                        characterClass.setDrawable(menu.drawables.getDrawable(
                                        UPath.images("character_classes/" + character.getClassCharacter().name()
                                                        + ".png")));
                } else {
                        characterClass.setDrawable(null);
                }

                characterType.setText("Type: " + character.getTypeCharacter().getDisplayName());
                characterRarity.setText(character.getRarity().getDisplayName());
                characterRarity.getStyle().fontColor = getRarityColor(character.getRarity());

                health.setText(character.getHealth());
                speed.setText(character.getSpeed());
                sprintSpeed.setText(character.getSpeedUp());
                stamina.setText(character.getStamina());

                if (character.getAbility1() != null) {
                        ability1.setText("." + character.getAbility1().getName());
                } else {
                        ability1.setText(".No ability");
                }

                if (character.getAbility2() != null) {
                        ability2.setText("." + character.getAbility2().getName());
                } else {
                        ability2.setText(".No ability");
                }

                portrait.setDrawable(portraitTexture);

        }

        @Override
        public void create(Stage stage) {

                font16 = TrueTypeFont.getFont(
                                16,
                                Color.WHITE,
                                Color.BLACK);

                font18 = TrueTypeFont.getFont(
                                18,
                                Color.WHITE,
                                Color.BLACK);

                font20 = TrueTypeFont.getFont(
                                20,
                                Color.WHITE,
                                Color.BLACK);

                font32 = TrueTypeFont.getFont(
                                32,
                                Color.WHITE,
                                Color.BLACK);

                stage.addActor(root);

                Table header = new Table();

                name = new Label("", labelStyle(font32, Color.WHITE));

                header.add(name)
                                .left()
                                .expandX();

                root.add(header)
                                .growX()
                                .pad(30, 35, 15, 35)
                                .row();

                Table content = new Table();

                Table left = new Table();

                portrait = new Image();

                left.add(portrait)
                                .size(260, 260)
                                .padBottom(15)
                                .row();

                characterRarity = new Label("", labelStyle(font20, Color.LIGHT_GRAY));

                left.add(characterRarity)
                                .center()
                                .padBottom(15)
                                .row();

                characterType = new Label("", labelStyle(font16, Color.LIGHT_GRAY));

                left.add(characterType)
                                .center()
                                .padBottom(8)
                                .row();

                characterClass = new Image();

                left.add(characterClass)
                                .size(128, 128)
                                .center();

                content.add(left)
                                .width(300)
                                .top();

                Table right = new Table();

                Label descriptionTitle = new Label(
                                "Description",
                                labelStyle(font18, Color.GRAY));

                right.add(descriptionTitle)
                                .left()
                                .padBottom(8)
                                .row();

                description = new Label("", labelStyle(font16, Color.WHITE));

                description.setWrap(true);
                description.setAlignment(Align.left);

                right.add(description)
                                .width(500)
                                .left()
                                .padBottom(25)
                                .row();

                Label statsTitle = new Label("Charactiristics", labelStyle(font18, Color.GRAY));

                right.add(statsTitle)
                                .left()
                                .padBottom(12)
                                .row();

                health = addStat(right, "Health", 0);

                speed = addStat(right, "Speed", 0);

                sprintSpeed = addStat(right, "Sprint speed", 0);

                stamina = addStat(right, "Stamina", 0);

                Label abilityTitle = new Label("Abilities", labelStyle(font18, Color.GRAY));

                right.add(abilityTitle)
                                .left()
                                .padTop(15)
                                .padBottom(10)
                                .row();

                ability1 = new Label("", labelStyle(font16, Color.WHITE));

                ability1.setWrap(true);

                right.add(ability1)
                                .width(500)
                                .left()
                                .padBottom(8)
                                .row();

                ability2 = new Label("", labelStyle(font16, Color.WHITE));

                ability2.setWrap(true);

                right.add(ability2)
                                .width(500)
                                .left()
                                .row();

                content.add(right)
                                .growX()
                                .top()
                                .padLeft(35);

                root.add(content)
                                .grow()
                                .row();

                Table navigation = new Table();

                TextButton brawlers = createButton("Characters", font18);
                brawlers.addListener(new ClickListener() {

                        @Override
                        public void clicked(InputEvent event, float x, float y) {
                                menu.redirect("characters");
                        }
                });

                TextButton main = createButton("Lobby", font18);
                main.addListener(new ClickListener() {

                        @Override
                        public void clicked(InputEvent event, float x, float y) {
                                menu.redirect("main");
                        }
                });

                navigation.add(brawlers)
                                .width(180)
                                .height(55)
                                .left();

                navigation.add()
                                .growX();

                navigation.add(main)
                                .width(180)
                                .height(55)
                                .right();

                root.add(navigation)
                                .growX()
                                .pad(15, 35, 25, 35);
        }

        private LabelStyle labelStyle(BitmapFont font, Color color) {

                LabelStyle style = new LabelStyle();

                style.font = font;
                style.fontColor = color;

                return style;
        }

        private Label addStat(Table table, String name, int value) {

                Label statName = new Label(name, labelStyle(font16, Color.LIGHT_GRAY));

                Label statValue = new Label(String.valueOf(value), labelStyle(font16, Color.WHITE));

                table.add(statName)
                                .left()
                                .width(200);

                table.add(statValue)
                                .right()
                                .width(80);

                table.row()
                                .padBottom(10);

                return statValue;
        }

        private TextButton createButton(String text, BitmapFont font) {

                TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

                style.font = font;

                style.fontColor = Color.WHITE;
                style.overFontColor = Color.WHITE;
                style.downFontColor = Color.LIGHT_GRAY;

                style.up = null;
                style.down = null;
                style.over = null;

                TextButton button = new TextButton(text, style);

                button.pad(10);

                return button;
        }

        private Color getRarityColor(CharacterRarity rarity) {

                switch (rarity) {

                        case COMMON:
                                return Color.LIGHT_GRAY;

                        case RARE:
                                return Color.GREEN;

                        case EPIC:
                                return Color.PURPLE;

                        case LEGENDARY:
                                return Color.ORANGE;

                        default:
                                return Color.WHITE;
                }
        }

}
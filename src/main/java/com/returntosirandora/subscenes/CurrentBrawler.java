package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Label.LabelStyle;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;

import com.returntosirandora.characters.content.Characters;
import com.returntosirandora.characters.defenition.CharacterDescription;
import com.returntosirandora.characters.enums.CharacterRarity;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.SafeLoad;
import com.returntosirandora.utils.UPath;

public class CurrentBrawler extends BaseSubScene {

        private Table root;

        private BitmapFont font16;
        private BitmapFont font18;
        private BitmapFont font20;
        private BitmapFont font32;

        private Texture portraitTexture;

        private CharacterDescription character;

        @Override
        public void create(Stage stage) {

                String chrId = menu.getSubSceneData().get("chrId");

                character = Characters.get(chrId);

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

                portraitTexture = SafeLoad.image(UPath.images("portrait/" + character.getPortraitPath()));

                createUI(stage);
        }

        private void createUI(Stage stage) {

                root = new Table();
                root.setFillParent(true);

                stage.addActor(root);

                Table header = new Table();

                Label name = new Label(
                                character.getName(),
                                labelStyle(font32, Color.WHITE));

                header.add(name)
                                .left()
                                .expandX();

                root.add(header)
                                .growX()
                                .pad(30, 35, 15, 35)
                                .row();

                Table content = new Table();

                Table left = new Table();

                /*
                 * Portrait
                 */

                Image portrait = new Image(portraitTexture);

                left.add(portrait)
                                .size(300, 300)
                                .padBottom(20)
                                .row();

                /*
                 * Rarity
                 */

                Label rarity = new Label(
                                character.getRarity().getDisplayName(),
                                labelStyle(font20, getRarityColor(character.getRarity())));

                left.add(rarity)
                                .center()
                                .padBottom(15)
                                .row();

                Label type = new Label(
                                "Type: " + character.getTypeCharacter().getDisplayName(),
                                labelStyle(font16, Color.LIGHT_GRAY));

                left.add(type)
                                .center()
                                .padBottom(8)
                                .row();

                Label characterClass = new Label(
                                "Class: " + character.getClassCharacter().getDisplayName(),
                                labelStyle(font16, Color.LIGHT_GRAY));

                left.add(characterClass)
                                .center();

                content.add(left)
                                .width(350)
                                .top();

                Table right = new Table();

                Label descriptionTitle = new Label(
                                "DESCRIPTION",
                                labelStyle(font18, Color.GRAY));

                right.add(descriptionTitle)
                                .left()
                                .padBottom(8)
                                .row();

                Label description = new Label(
                                character.getDescription(),
                                labelStyle(font16, Color.WHITE));

                description.setWrap(true);
                description.setAlignment(Align.left);

                right.add(description)
                                .width(500)
                                .left()
                                .padBottom(25)
                                .row();

                Label statsTitle = new Label(
                                "CHARACTERISTICS",
                                labelStyle(font18, Color.GRAY));

                right.add(statsTitle)
                                .left()
                                .padBottom(12)
                                .row();

                addStat(
                                right,
                                "HEALTH",
                                character.getHealth());

                addStat(
                                right,
                                "DAMAGE",
                                character.getDamage());

                addStat(
                                right,
                                "SPEED",
                                character.getSpeed());

                addStat(
                                right,
                                "SPRINT SPEED",
                                character.getSpeedUp());

                addStat(
                                right,
                                "STAMINA",
                                character.getStamina());

                Label abilityTitle = new Label(
                                "ABILITIES",
                                labelStyle(font18, Color.GRAY));

                right.add(abilityTitle)
                                .left()
                                .padTop(15)
                                .padBottom(10)
                                .row();

                if (character.getAbility1() != null) {

                        Label ability1 = new Label(
                                        "1. " +
                                                        character.getAbility1().getName(),
                                        labelStyle(font16, Color.WHITE));

                        ability1.setWrap(true);

                        right.add(ability1)
                                        .width(500)
                                        .left()
                                        .padBottom(8)
                                        .row();
                }

                if (character.getAbility2() != null) {

                        Label ability2 = new Label(
                                        "2. " +
                                                        character.getAbility2().getName(),
                                        labelStyle(font16, Color.WHITE));

                        ability2.setWrap(true);

                        right.add(ability2)
                                        .width(500)
                                        .left()
                                        .row();
                }

                content.add(right)
                                .grow()
                                .top()
                                .padLeft(40);

                root.add(content)
                                .grow()
                                .row();

                Table navigation = new Table();

                TextButton brawlers = createButton(
                                "BRAWLERS",
                                18);

                brawlers.addListener(new ClickListener() {

                        @Override
                        public void clicked(
                                        InputEvent event,
                                        float x,
                                        float y) {
                                menu.redirect("characters");
                        }
                });

                TextButton main = createButton(
                                "MAIN",
                                18);

                main.addListener(new ClickListener() {

                        @Override
                        public void clicked(
                                        InputEvent event,
                                        float x,
                                        float y) {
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

        private LabelStyle labelStyle(
                        BitmapFont font,
                        Color color) {

                LabelStyle style = new LabelStyle();

                style.font = font;
                style.fontColor = color;

                return style;
        }

        private void addStat(
                        Table table,
                        String name,
                        int value) {

                Label statName = new Label(
                                name,
                                labelStyle(
                                                font16,
                                                Color.LIGHT_GRAY));

                Label statValue = new Label(
                                String.valueOf(value),
                                labelStyle(
                                                font16,
                                                Color.WHITE));

                table.add(statName)
                                .left()
                                .width(200);

                table.add(statValue)
                                .right()
                                .width(80);

                table.row()
                                .padBottom(7);
        }

        private TextButton createButton(
                        String text,
                        int fontSize) {

                TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

                style.font = createFont(fontSize);

                style.fontColor = Color.WHITE;
                style.overFontColor = Color.WHITE;
                style.downFontColor = Color.LIGHT_GRAY;

                style.up = null;
                style.down = null;
                style.over = null;

                TextButton button = new TextButton(
                                text,
                                style);

                button.pad(10);

                return button;
        }

        private BitmapFont createFont(int size) {

                return TrueTypeFont.getFont(
                                size,
                                Color.WHITE,
                                Color.BLACK);
        }

        private Color getRarityColor(
                        CharacterRarity rarity) {

                switch (rarity) {

                        case COMMON:
                                return Color.LIGHT_GRAY;

                        case RARE:
                                return Color.BLUE;

                        case EPIC:
                                return Color.PURPLE;

                        case LEGENDARY:
                                return Color.ORANGE;

                        default:
                                return Color.WHITE;
                }
        }

        @Override
        public void dispose() {

                if (root != null) {
                        root.remove();
                        root = null;
                }

                if (portraitTexture != null) {
                        SafeLoad.dispose(portraitTexture);
                        portraitTexture = null;
                }

        }
}
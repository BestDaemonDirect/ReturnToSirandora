package com.returntosirandora.subscenes;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.CheckBox;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.List;
import com.badlogic.gdx.scenes.scene2d.ui.SelectBox;
import com.badlogic.gdx.scenes.scene2d.ui.ScrollPane;
import com.badlogic.gdx.scenes.scene2d.ui.Slider;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.returntosirandora.ui.DrawableManager;
import com.returntosirandora.ui.TrueTypeFont;
import com.returntosirandora.utils.AppFunc;

public class Settings extends BaseSubScene {

        private Table root;

        private final DrawableManager drawableMan = new DrawableManager();

        private BitmapFont font;
        private BitmapFont titleFont;

        @Override
        public void create(Stage stage) {
                font = TrueTypeFont.getFont(
                                18,
                                Color.WHITE,
                                Color.BLACK);

                titleFont = TrueTypeFont.getFont(
                                28,
                                Color.WHITE,
                                Color.BLACK);

                root = new Table();
                root.setFillParent(true);
                root.pad(30);

                Label title = new Label(
                                "SETTINGS",
                                new Label.LabelStyle(
                                                titleFont,
                                                Color.WHITE));

                TextButton back = new TextButton(
                                "BACK",
                                createButtonStyle());

                back.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {
                                menu.redirect("main");
                        }
                });

                Table content = new Table();

                content.add(createVideoSection())
                                .growX()
                                .top()
                                .row();

                content.add(createAudioSection())
                                .growX()
                                .top()
                                .padTop(35)
                                .row();

                root.add(title)
                                .left()
                                .growX()
                                .row();

                root.add(content)
                                .grow()
                                .fill()
                                .top()
                                .padTop(30)
                                .row();

                root.add(back)
                                .width(160)
                                .height(55)
                                .left()
                                .bottom();

                stage.addActor(root);
        }

        // =========================================================
        // VIDEO
        // =========================================================

        private Table createVideoSection() {
                Table table = new Table();

                Label title = new Label(
                                "VIDEO",
                                new Label.LabelStyle(
                                                titleFont,
                                                Color.WHITE));

                CheckBox fullscreen = new CheckBox(
                                "Fullscreen",
                                createCheckBoxStyle());

                CheckBox vsync = new CheckBox(
                                "VSync",
                                createCheckBoxStyle());

                SelectBox<Integer> fps = new SelectBox<>(
                                createSelectBoxStyle());

                fps.setItems(
                                30,
                                60,
                                75,
                                120,
                                144,
                                165,
                                240);

                // -----------------------------------------------------
                // Load settings
                // -----------------------------------------------------

                boolean fullscreenValue = menu.settings.get(
                                "window.fullscreen",
                                Boolean.class);

                boolean vsyncValue = menu.settings.get(
                                "window.vsync",
                                Boolean.class);

                int fpsValue = menu.settings.get(
                                "window.fps",
                                Integer.class);

                fullscreen.setChecked(fullscreenValue);
                vsync.setChecked(vsyncValue);

                // Защита от значения FPS, которого нет в SelectBox
                if (fps.getItems().contains(fpsValue, false)) {
                        fps.setSelected(fpsValue);
                } else {
                        fps.setSelected(60);
                }

                // -----------------------------------------------------
                // Fullscreen
                // -----------------------------------------------------

                fullscreen.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {

                                boolean value = fullscreen.isChecked();

                                menu.settings.set(
                                                "window.fullscreen",
                                                value);

                                if (value) {
                                        AppFunc.fullscreenOn();
                                } else {
                                        AppFunc.fullscreenOff();
                                }
                        }
                });

                // -----------------------------------------------------
                // VSync
                // -----------------------------------------------------

                vsync.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {

                                boolean value = vsync.isChecked();

                                menu.settings.set(
                                                "window.vsync",
                                                value);

                                AppFunc.setVsync(value);
                        }
                });

                // -----------------------------------------------------
                // FPS
                // -----------------------------------------------------

                fps.addListener(new ChangeListener() {
                        @Override
                        public void changed(ChangeEvent event, Actor actor) {

                                Integer value = fps.getSelected();

                                if (value == null) {
                                        return;
                                }

                                menu.settings.set(
                                                "window.fps",
                                                value);

                                AppFunc.setFps(value);
                        }
                });

                // -----------------------------------------------------
                // Layout
                // -----------------------------------------------------

                table.add(title)
                                .left()
                                .growX()
                                .padBottom(20)
                                .row();

                table.add(fullscreen)
                                .left()
                                .padBottom(15)
                                .row();

                table.add(vsync)
                                .left()
                                .padBottom(15)
                                .row();

                Table fpsRow = new Table();

                fpsRow.add(
                                new Label(
                                                "FPS",
                                                new Label.LabelStyle(
                                                                font,
                                                                Color.WHITE)))
                                .left()
                                .growX();

                fpsRow.add(fps)
                                .width(130)
                                .height(45)
                                .right();

                table.add(fpsRow)
                                .growX()
                                .row();

                return table;
        }

        // =========================================================
        // AUDIO
        // =========================================================

        private Table createAudioSection() {
                Table table = new Table();

                Label title = new Label(
                                "AUDIO",
                                new Label.LabelStyle(
                                                titleFont,
                                                Color.WHITE));

                Slider music = createVolumeSlider(
                                "music.volume");

                Slider sound = createVolumeSlider(
                                "sound.volume");

                table.add(title)
                                .left()
                                .growX()
                                .padBottom(20)
                                .row();

                table.add(
                                createSliderRow(
                                                "Music",
                                                music))
                                .growX()
                                .padBottom(15)
                                .row();

                table.add(
                                createSliderRow(
                                                "Sound",
                                                sound))
                                .growX()
                                .row();

                return table;
        }

        private Slider createVolumeSlider(String key) {

                Slider slider = new Slider(
                                0f,
                                1f,
                                0.01f,
                                false,
                                createSliderStyle());

                float value = menu.settings.get(
                                key,
                                Float.class);

                slider.setValue(value);

                slider.addListener(new ChangeListener() {
                        @Override
                        public void changed(
                                        ChangeEvent event,
                                        Actor actor) {

                                float volume = slider.getValue();

                                // Сохраняем значение
                                menu.settings.set(
                                                key,
                                                volume);

                                // Реально применяем музыку
                                if (key.equals("music.volume")) {

                                        if (menu.MUSIC_MENU != null) {
                                                menu.MUSIC_MENU.setVolume(volume);
                                        }
                                }

                                /*
                                 * Здесь можно аналогично добавить звуки,
                                 * когда появится объект Sound или SoundManager.
                                 */
                        }
                });

                return slider;
        }

        // =========================================================
        // SLIDER ROW
        // =========================================================

        private Table createSliderRow(
                        String name,
                        Slider slider) {

                Table row = new Table();

                Label label = new Label(
                                name,
                                new Label.LabelStyle(
                                                font,
                                                Color.WHITE));

                row.add(label)
                                .width(120)
                                .left();

                row.add(slider)
                                .width(300)
                                .height(25)
                                .growX();

                return row;
        }

        // =========================================================
        // SLIDER STYLE
        // =========================================================

        private Slider.SliderStyle createSliderStyle() {

                Slider.SliderStyle style = new Slider.SliderStyle();

                style.background = drawableMan.getDrawable(
                                1,
                                8,
                                new Color(
                                                0.15f,
                                                0.15f,
                                                0.18f,
                                                1f));

                style.knob = drawableMan.getDrawable(
                                18,
                                18,
                                new Color(
                                                0.85f,
                                                0.85f,
                                                0.9f,
                                                1f));

                return style;
        }

        // =========================================================
        // CHECKBOX STYLE
        // =========================================================

        private CheckBox.CheckBoxStyle createCheckBoxStyle() {

                CheckBox.CheckBoxStyle style = new CheckBox.CheckBoxStyle();

                style.font = font;

                style.checkboxOff = drawableMan.getDrawable(
                                22,
                                22,
                                new Color(
                                                0.15f,
                                                0.15f,
                                                0.18f,
                                                1f));

                style.checkboxOn = drawableMan.getDrawable(
                                22,
                                22,
                                new Color(
                                                0.3f,
                                                0.65f,
                                                1f,
                                                1f));

                return style;
        }

        // =========================================================
        // SELECT BOX STYLE
        // =========================================================

        private SelectBox.SelectBoxStyle createSelectBoxStyle() {

                SelectBox.SelectBoxStyle style = new SelectBox.SelectBoxStyle();

                style.font = font;

                // Обычное состояние
                style.background = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.15f,
                                                0.15f,
                                                0.18f,
                                                1f));

                // Наведение
                style.backgroundOver = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.2f,
                                                0.2f,
                                                0.24f,
                                                1f));

                // =====================================================
                // ВАЖНО:
                // SelectBox использует listStyle внутри popup.
                // Без него будет:
                //
                // Cannot read field "selection"
                // because "listStyle" is null
                // =====================================================

                List.ListStyle listStyle = new List.ListStyle();

                listStyle.font = font;

                listStyle.fontColorUnselected = Color.WHITE;

                listStyle.fontColorSelected = Color.WHITE;

                listStyle.selection = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.3f,
                                                0.65f,
                                                1f,
                                                1f));

                style.listStyle = listStyle;

                // =====================================================
                // ScrollPane style для popup
                // =====================================================

                ScrollPane.ScrollPaneStyle scrollStyle = new ScrollPane.ScrollPaneStyle();

                scrollStyle.background = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.12f,
                                                0.12f,
                                                0.15f,
                                                1f));

                style.scrollStyle = scrollStyle;

                return style;
        }

        // =========================================================
        // BUTTON STYLE
        // =========================================================

        private TextButton.TextButtonStyle createButtonStyle() {

                TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();

                style.font = font;

                style.up = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.15f,
                                                0.15f,
                                                0.18f,
                                                1f));

                style.over = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.2f,
                                                0.2f,
                                                0.24f,
                                                1f));

                style.down = drawableMan.getDrawable(
                                1,
                                1,
                                new Color(
                                                0.1f,
                                                0.1f,
                                                0.12f,
                                                1f));

                return style;
        }

        // =========================================================
        // DISPOSE
        // =========================================================

        @Override
        public void dispose() {

                if (root != null) {
                        root.remove();
                }

                drawableMan.dispose();
        }
}
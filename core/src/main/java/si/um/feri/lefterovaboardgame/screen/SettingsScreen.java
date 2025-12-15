package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.GameManager;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.ThemeManager;

public class SettingsScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;
    private Skin skin;
    private Texture introBackground;
    private Image bgImage;
    private ThemeManager themeManager;
    private GameManager gameManager;

    // Settings UI elements
    private SelectBox<String> themeSelectBox;
    private SelectBox<String> gameSpeedSelectBox;
    private TextButton saveButton;
    private TextButton backButton;

    // Available settings
    private String[] themes = {"Light", "Dark"};
    private String[] gameSpeeds = {"Slow", "Normal", "Fast"};

    public SettingsScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
        this.themeManager = ThemeManager.getInstance();
        this.gameManager = GameManager.getInstance();
    }

    @Override
    public void show() {
        stage = new Stage(new StretchViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        themeManager.loadTheme();

        loadBackgroundImage();

        skin = assets.getSkin();
        if (skin == null) {
            try {
                skin = new Skin(Gdx.files.internal("skin/skin-composer-ui.json"));
            } catch (Exception e) {
                skin = createBasicSkin();
            }
        }

        // dobi gi momentalni settings od GameManager (pred toj besva u Preferences)
        String currentTheme = gameManager.getTheme();
        String currentSpeed = gameManager.getGameSpeed();

        Table mainTable = new Table();
        mainTable.setFillParent(true);
        mainTable.setColor(1, 1, 1, 0.8f);
        stage.addActor(mainTable);

        // Title
        Label title = new Label("SETTINGS", skin);
        title.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.GOLD : new Color(0.8f, 0.5f, 0f, 1f));
        title.setFontScale(1.5f);
        title.setAlignment(Align.center);

        // Theme setting
        Table themeTable = new Table();
        themeTable.defaults().pad(5);

        Label themeLabel = new Label("Theme:", skin);
        themeLabel.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.CYAN : new Color(0f, 0.5f, 0.7f, 1f));
        themeLabel.setFontScale(0.9f);

        themeSelectBox = new SelectBox<>(skin);
        themeSelectBox.setItems(themes);
        themeSelectBox.setSelected(currentTheme);

        Label themeDescription = new Label("Light: Light background\nDark: Dark background", skin);
        themeDescription.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        themeDescription.setFontScale(0.7f);

        themeTable.add(themeLabel).left();
        themeTable.add(themeSelectBox).width(200).padLeft(20).row();
        themeTable.add().colspan(2); // Empty cell
        themeTable.add(themeDescription).colspan(2).padTop(5).left();

        // Game speed setting
        Table speedTable = new Table();
        speedTable.defaults().pad(5);

        Label speedLabel = new Label("Game Speed:", skin);
        speedLabel.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.CYAN : new Color(0f, 0.5f, 0.7f, 1f));
        speedLabel.setFontScale(0.9f);

        gameSpeedSelectBox = new SelectBox<>(skin);
        gameSpeedSelectBox.setItems(gameSpeeds);
        gameSpeedSelectBox.setSelected(currentSpeed);

        Label speedDescription = new Label("Slow: Dice rolls slowly\nNormal: Regular speed\nFast: Dice rolls quickly", skin);
        speedDescription.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.LIGHT_GRAY : Color.DARK_GRAY);
        speedDescription.setFontScale(0.7f);

        speedTable.add(speedLabel).left();
        speedTable.add(gameSpeedSelectBox).width(200).padLeft(20).row();
        speedTable.add().colspan(2);
        speedTable.add(speedDescription).colspan(2).padTop(5).left();

        // Save button
        saveButton = new TextButton("SAVE SETTINGS", skin);
        saveButton.setColor(themeManager.getCurrentTheme().equals("Dark") ? new Color(0.2f, 0.6f, 0.2f, 1) : Color.GREEN);
        saveButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                saveSettings();  // od GameManager
                applyThemeChanges();
                showSaveConfirmation();
            }
        });

        // Back button
        backButton = new TextButton("BACK TO MENU", skin);
        backButton.setColor(themeManager.getCurrentTheme().equals("Dark") ? new Color(0.6f, 0.2f, 0.2f, 1) : Color.RED);
        backButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });

        // Layout
        mainTable.top().padTop(30);
        mainTable.add(title).colspan(2).padBottom(30).row();
        mainTable.add(themeTable).colspan(2).padBottom(20).row();
        mainTable.add(speedTable).colspan(2).padBottom(30).row();

        Table buttonTable = new Table();
        buttonTable.add(backButton).width(180).height(50).padRight(20);
        buttonTable.add(saveButton).width(180).height(50);

        mainTable.add(buttonTable).colspan(2).padTop(20);
    }

    private void loadBackgroundImage() {
        if (introBackground != null) {
            introBackground.dispose();
            introBackground = null;
        }

        if (bgImage != null) {
            bgImage.remove();
            bgImage = null;
        }

        try {
            String bgImageName = "images/intro.jpg"; // Default
            if (themeManager.getCurrentTheme().equals("Dark")) {
                if (Gdx.files.internal("images/intro_dark.jpg").exists()) {
                    bgImageName = "images/intro_dark.jpg";
                }
            }

            introBackground = new Texture(Gdx.files.internal(bgImageName));
            bgImage = new Image(introBackground);
            bgImage.setFillParent(true);

            bgImage.setColor(Color.WHITE);

            stage.getRoot().addActorAt(0, bgImage);
        } catch (Exception e) {
            Gdx.app.error("SettingsScreen", "Could not load background image: " + e.getMessage());
        }
    }

    private void saveSettings() {
        // sacuvamo u  GameManager (prethodno u Preferences)
        gameManager.setTheme(themeSelectBox.getSelected());
        gameManager.setGameSpeed(gameSpeedSelectBox.getSelected());

        Gdx.app.log("Settings", "Saved via GameManager: Theme=" + themeSelectBox.getSelected() +
            ", Speed=" + gameSpeedSelectBox.getSelected());
    }

    private void applyThemeChanges() {
        // Updejtiraj ga theme manager ss sacuvanu temu
        String selectedTheme = themeSelectBox.getSelected();
        themeManager.setTheme(selectedTheme);

        loadBackgroundImage();

        updateUIColors();

        Gdx.app.log("SettingsScreen", "Applied theme: " + selectedTheme);
    }

    private void updateUIColors() {
        for (com.badlogic.gdx.scenes.scene2d.Actor actor : stage.getActors()) {
            if (actor instanceof Table) {
                Table table = (Table) actor;
                for (com.badlogic.gdx.scenes.scene2d.Actor child : table.getChildren()) {
                    if (child instanceof Label) {
                        Label label = (Label) child;
                        String labelText = label.getText().toString();
                        if (labelText.equals("SETTINGS")) {
                            label.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.GOLD : new Color(0.8f, 0.5f, 0f, 1f));
                        } else if (labelText.startsWith("Theme:")) {
                            label.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.CYAN : new Color(0f, 0.5f, 0.7f, 1f));
                        } else if (labelText.startsWith("Game Speed:")) {
                            label.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.CYAN : new Color(0f, 0.5f, 0.7f, 1f));
                        } else if (labelText.contains("Light: Light background")) {
                            label.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.LIGHT_GRAY : Color.DARK_GRAY);
                        } else if (labelText.contains("Slow: Dice rolls slowly")) {
                            label.setColor(themeManager.getCurrentTheme().equals("Dark") ? Color.LIGHT_GRAY : Color.DARK_GRAY);
                        }
                    } else if (child instanceof TextButton) {
                        TextButton button = (TextButton) child;
                        String buttonText = button.getText().toString();
                        if (buttonText.equals("SAVE SETTINGS")) {
                            button.setColor(themeManager.getCurrentTheme().equals("Dark") ? new Color(0.2f, 0.6f, 0.2f, 1) : Color.GREEN);
                        } else if (buttonText.equals("BACK TO MENU")) {
                            button.setColor(themeManager.getCurrentTheme().equals("Dark") ? new Color(0.6f, 0.2f, 0.2f, 1) : Color.RED);
                        }
                    }
                }
            }
        }
    }

    private void showSaveConfirmation() {
        Dialog dialog = new Dialog("Settings Saved", skin, "dialog");
        dialog.text("Settings have been saved!\nTheme changes applied immediately.");

        TextButton okButton = new TextButton("OK", skin);
        okButton.setColor(themeManager.getCurrentTheme().equals("Dark") ?
            new Color(0.2f, 0.6f, 0.2f, 1) : Color.GREEN);

        dialog.button(okButton);
        dialog.show(stage);
        dialog.setPosition(400, 240, Align.center);

        Table contentTable = dialog.getContentTable();
        if (contentTable != null && contentTable.getCells().size > 0) {
            Cell cell = contentTable.getCells().first();
            if (cell.getActor() instanceof Label) {
                Label textLabel = (Label) cell.getActor();
                textLabel.setAlignment(Align.center);
            }
        }
    }

    private Skin createBasicSkin() {
        Skin basicSkin = new Skin();

        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = assets.getGameFont();
        labelStyle.fontColor = themeManager.getCurrentTheme().equals("Dark") ? Color.WHITE : Color.BLACK;
        basicSkin.add("default", labelStyle);

        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = assets.getGameFont();
        buttonStyle.fontColor = themeManager.getCurrentTheme().equals("Dark") ? Color.WHITE : Color.BLACK;
        buttonStyle.up = basicSkin.newDrawable("white",
            themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.3f, 0.3f, 0.4f, 0.8f) :
                new Color(0.8f, 0.8f, 0.9f, 0.8f));
        buttonStyle.down = basicSkin.newDrawable("white",
            themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.2f, 0.2f, 0.3f, 0.8f) :
                new Color(0.7f, 0.7f, 0.8f, 0.8f));
        basicSkin.add("default", buttonStyle);

        SelectBox.SelectBoxStyle selectBoxStyle = new SelectBox.SelectBoxStyle();
        selectBoxStyle.font = assets.getGameFont();
        selectBoxStyle.fontColor = themeManager.getCurrentTheme().equals("Dark") ? Color.WHITE : Color.BLACK;
        selectBoxStyle.background = basicSkin.newDrawable("white",
            themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.2f, 0.2f, 0.3f, 0.8f) :
                new Color(0.8f, 0.8f, 0.9f, 0.8f));
        selectBoxStyle.scrollStyle = new ScrollPane.ScrollPaneStyle();
        selectBoxStyle.listStyle = new List.ListStyle();
        selectBoxStyle.listStyle.font = assets.getGameFont();
        selectBoxStyle.listStyle.fontColorSelected = Color.YELLOW;
        selectBoxStyle.listStyle.fontColorUnselected = themeManager.getCurrentTheme().equals("Dark") ? Color.WHITE : Color.BLACK;
        selectBoxStyle.listStyle.selection = basicSkin.newDrawable("white",
            themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.3f, 0.3f, 0.5f, 0.8f) :
                new Color(0.6f, 0.6f, 0.8f, 0.8f));
        basicSkin.add("default", selectBoxStyle);

        // Dialog style
        Window.WindowStyle windowStyle = new Window.WindowStyle();
        windowStyle.titleFont = assets.getGameFont();
        windowStyle.titleFontColor = Color.YELLOW;
        windowStyle.background = basicSkin.newDrawable("white",
            themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.1f, 0.1f, 0.2f, 0.95f) :
                new Color(0.9f, 0.9f, 1.0f, 0.95f));
        basicSkin.add("dialog", windowStyle);

        return basicSkin;
    }

    @Override
    public void render(float delta) {
        if (themeManager.getCurrentTheme().equals("Dark")) {
            ScreenUtils.clear(0.05f, 0.05f, 0.1f, 1);
        } else {
            ScreenUtils.clear(0.85f, 0.85f, 0.9f, 1);
        }

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        if (introBackground != null) {
            introBackground.dispose();
        }
        if (skin != null && skin != assets.getSkin()) {
            skin.dispose();
        }
    }
}

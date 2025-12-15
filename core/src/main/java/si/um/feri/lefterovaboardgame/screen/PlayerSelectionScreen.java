package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.RegionNames;
import si.um.feri.lefterovaboardgame.ThemeManager;

public class PlayerSelectionScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;
    private Texture introBackground;
    private Skin skin;

    private TextField nameField;
    private int selectedPawn = -1; // 0: red, 1: blue, 2: green, 3: yellow
    private Image[] pawnImages = new Image[4];
    private String playerName = "";

    public PlayerSelectionScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new StretchViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);
/*
        try {
            introBackground = new Texture(Gdx.files.internal("images/intro.jpg"));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);
            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("PlayerSelectionScreen", "Could not load intro.jpg");
        }*/

        try {
            ThemeManager themeManager = ThemeManager.getInstance();
            String bgImageName = themeManager.getCurrentTheme().equals("Dark") ?
                "images/intro_dark.jpg" : "images/intro.jpg";

            introBackground = new Texture(Gdx.files.internal(bgImageName));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);

            //tint vrz osnovu na theme
            if (themeManager.getCurrentTheme().equals("Dark")) {
                bg.setColor(0.8f, 0.8f, 0.9f, 0.9f);
            } else {
                bg.setColor(1, 1, 1, 0.8f);
            }

            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("ScreenName", "Could not load background image");
        }


        skin = assets.getSkin();
        if (skin == null) {
            try {
                skin = new Skin(Gdx.files.internal("skin/skin-composer-ui.json"));
            } catch (Exception e) {
                skin = new Skin();
                Label.LabelStyle labelStyle = new Label.LabelStyle();
                labelStyle.font = assets.getGameFont();
                labelStyle.fontColor = Color.WHITE;
                skin.add("default", labelStyle);

                TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
                buttonStyle.font = assets.getGameFont();
                buttonStyle.fontColor = Color.WHITE;
                skin.add("default", buttonStyle);

                TextField.TextFieldStyle textFieldStyle = new TextField.TextFieldStyle();
                textFieldStyle.font = assets.getGameFont();
                textFieldStyle.fontColor = Color.WHITE;
                textFieldStyle.cursor = skin.newDrawable("white", Color.YELLOW);
                textFieldStyle.background = skin.newDrawable("white", new Color(0.2f, 0.2f, 0.3f, 0.8f));
                skin.add("default", textFieldStyle);
            }
        }

        Table mainTable = new Table();
        mainTable.setFillParent(true);
        mainTable.setColor(1, 1, 1, 0.8f); // Semi-transparent
        stage.addActor(mainTable);

        // Title
        Label title = new Label("PLAYER SETUP", skin);
        title.setColor(Color.GOLD);
        title.setFontScale(1.3f);
        title.setAlignment(Align.center);


        Label nameLabel = new Label("Enter Your Name:", skin);
        nameLabel.setColor(Color.BLACK);

        nameField = new TextField("", skin);
        nameField.setMessageText("Player Name"); //tekst unutra u poleto za unesuvanje
        nameField.setAlignment(Align.center);
        nameField.setMaxLength(15);


        Label pawnLabel = new Label("Choose Your Pawn:", skin);
        pawnLabel.setColor(Color.GOLD);


        Table pawnsTable = new Table();
        pawnsTable.defaults().size(100, 100).pad(10);

        // Red pawn
        if (assets.getGameAtlas().findRegion(RegionNames.RED) != null) {
            pawnImages[0] = new Image(assets.getGameAtlas().findRegion(RegionNames.RED));
            pawnImages[0].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectPawn(0);
                }
            });
            pawnsTable.add(pawnImages[0]);
        }

        // Blue pawn
        if (assets.getGameAtlas().findRegion(RegionNames.BLUE) != null) {
            pawnImages[1] = new Image(assets.getGameAtlas().findRegion(RegionNames.BLUE));
            pawnImages[1].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectPawn(1);
                }
            });
            pawnsTable.add(pawnImages[1]);
        }

        // Green pawn
        if (assets.getGameAtlas().findRegion(RegionNames.GREEN) != null) {
            pawnImages[2] = new Image(assets.getGameAtlas().findRegion(RegionNames.GREEN));
            pawnImages[2].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectPawn(2);
                }
            });
            pawnsTable.add(pawnImages[2]);
        }

        // Yellow pawn
        if (assets.getGameAtlas().findRegion(RegionNames.YELLOW) != null) {
            pawnImages[3] = new Image(assets.getGameAtlas().findRegion(RegionNames.YELLOW));
            pawnImages[3].addListener(new ClickListener() {
                @Override
                public void clicked(InputEvent event, float x, float y) {
                    selectPawn(3);
                }
            });
            pawnsTable.add(pawnImages[3]);
        }

        // Selected pawn indicator
        Label selectedLabel = new Label("Selected: None", skin);
        selectedLabel.setColor(Color.YELLOW);
        selectedLabel.setFontScale(0.9f);

        // Start button
        TextButton startButton = new TextButton("START GAME", skin);
        startButton.setColor(Color.GREEN);
        startButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (validateSelection()) {
                    playerName = nameField.getText().trim();
                    if (playerName.isEmpty()) {
                        playerName = "Player";
                    }
                    game.setScreen(new GameScreen(game, assets, playerName, selectedPawn));
                }
            }
        });

        // Back button
        TextButton backButton = new TextButton("BACK", skin);
        backButton.setColor(Color.RED);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });

        // Layout
        mainTable.top().padTop(30);
        mainTable.add(title).colspan(2).padBottom(30).row();

        mainTable.add(nameLabel).padRight(20).left();
        mainTable.add(nameField).width(300).height(50).padBottom(30).row();

        mainTable.add(pawnLabel).colspan(2).padBottom(20).row();
        mainTable.add(pawnsTable).colspan(2).padBottom(20).row();
        mainTable.add(selectedLabel).colspan(2).padBottom(30).row();

        Table buttonTable = new Table();
        buttonTable.add(backButton).width(150).height(50).padRight(20);
        buttonTable.add(startButton).width(150).height(50);

        mainTable.add(buttonTable).colspan(2).padTop(20);

        // Initial pawn selection
        selectPawn(0); // Default e red
    }

    private void selectPawn(int index) {
        selectedPawn = index;

        // Resetiraj gi svi pawns na normalnu goleminu
        for (int i = 0; i < pawnImages.length; i++) {
            if (pawnImages[i] != null) {
                pawnImages[i].clearActions();
                pawnImages[i].setScale(1.0f);
                pawnImages[i].setColor(1, 1, 1, 0.7f); // Dim unselected
            }
        }

        // Highlight selected pawn
        if (pawnImages[index] != null) {
            pawnImages[index].clearActions();
            pawnImages[index].setColor(1, 1, 1, 1.0f); // Full opacity
            pawnImages[index].addAction(Actions.forever(
                Actions.sequence(
                    Actions.scaleTo(1.1f, 1.1f, 0.5f),
                    Actions.scaleTo(1.0f, 1.0f, 0.5f)
                )
            ));
        }

        //updatiraj selektiranu labelu
        String[] pawnNames = {"Red", "Blue", "Green", "Yellow"};
        Label selectedLabel = findSelectedLabel();
        if (selectedLabel != null) {
            selectedLabel.setText("Selected: " + pawnNames[index] + " Pawn");
        }
    }

    private Label findSelectedLabel() {
        for (com.badlogic.gdx.scenes.scene2d.Actor actor : stage.getActors()) {
            if (actor instanceof Table) {
                Table table = (Table) actor;
                for (com.badlogic.gdx.scenes.scene2d.Actor child : table.getChildren()) {
                    if (child instanceof Label) {
                        Label label = (Label) child;
                        if (label.getText().toString().startsWith("Selected:")) {
                            return label;
                        }
                    }
                }
            }
        }
        return null;
    }

    private boolean validateSelection() {
        if (selectedPawn == -1) {
            showError("Please select a pawn!");
            return false;
        }
        return true;
    }

    private void showError(String message) {
        Gdx.app.log("PlayerSelection", "Validation error: " + message);
    }

    @Override
    public void render(float delta) {
        //ScreenUtils.clear(0.1f, 0.12f, 0.14f, 1);
        // Apply theme background color
        Preferences prefs = Gdx.app.getPreferences("lefterova_board_game_settings");
        String theme = prefs.getString("theme", "Light");

        if (theme.equals("Dark")) {
            // Dark mode - dark background
            ScreenUtils.clear(0.05f, 0.05f, 0.1f, 1);
        } else {
            // Light mode - light background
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

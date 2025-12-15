package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.RegionNames;
import si.um.feri.lefterovaboardgame.ThemeManager;
import si.um.feri.lefterovaboardgame.GameManager;


import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class GameScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;
    private Texture introBackground;
    private Skin skin;

    private String playerName;
    private int selectedPawnIndex;
    private String selectedPawnRegion;

    // Game state
    private int playerPosition = 1;
    private int diceResult = 0;
    private boolean diceRolled = false;
    private boolean canMovePawn = false;
    private boolean gameWon = false;
    private Random random = new Random();

    // UI elements
    private Label playerInfoLabel;
    private Label positionLabel;
    private Label instructionsLabel;
    private Image diceImage;
    private Image boardImage;
    private Image playerPawn;
    private TextButton rollButton;
    private TextButton backButton;

    // Board properties
    private float boardX, boardY, boardWidth, boardHeight;
    private float cellWidth, cellHeight;

    // Direct position mapping
    private Map<Integer, Vector2> positionMap = new HashMap<>();

    // Snakes and ladders
    private int[] snakeHeads = {11, 36, 43, 57, 66, 81, 90, 94, 96, 99};
    private int[] snakeTails = {9, 14, 22, 19, 47, 63, 49, 48, 65, 78};
    private int[] ladderBottoms = {4, 8, 28, 39, 44, 52, 64, 69, 71, 84};
    private int[] ladderTops = {26, 51, 46, 60, 80, 68, 85, 93, 92, 98};


    private float gameSpeedMultiplier = 1.0f; // 1.0 = normal, 2.0 = slow, 0.5 = fast
    private String currentTheme = "Light";
    private int frameCount = 0;


    // za u leaderboard za top5 igraci
    private int totalMoves = 0;
    private int snakesEncountered = 0;
    private int laddersEncountered = 0;
    private GameManager gameManager;


    private void loadSettings() {
        // koristimo GameManager namesto direktno Preferences
        currentTheme = gameManager.getTheme();
        String gameSpeed = gameManager.getGameSpeed();

        switch (gameSpeed) {
            case "Slow":
                gameSpeedMultiplier = 2.0f; // 2x posporo
                break;
            case "Fast":
                gameSpeedMultiplier = 0.5f; // 2x pobrzo
                break;
            default: // Normal
                gameSpeedMultiplier = 1.0f;
        }

        Gdx.app.log("GameScreen", "Loaded settings - Theme: " + currentTheme + ", Speed: " + gameSpeed + " (multiplier: " + gameSpeedMultiplier + ")");
    }

    private void applyTheme() {
        Gdx.app.log("GameScreen", "Applying theme: " + currentTheme);
    }

    public GameScreen(LefterovaBoardGame game, Assets assets) {
        this(game, assets, "Player", 0);
    }

    public GameScreen(LefterovaBoardGame game, Assets assets, String playerName, int selectedPawnIndex) {
        this.game = game;
        this.assets = assets;
        this.playerName = playerName;
        this.selectedPawnIndex = selectedPawnIndex;
        this.gameManager = GameManager.getInstance();

        loadSettings();

        switch (selectedPawnIndex) {
            case 0: selectedPawnRegion = RegionNames.RED; break;
            case 1: selectedPawnRegion = RegionNames.BLUE; break;
            case 2: selectedPawnRegion = RegionNames.GREEN; break;
            case 3: selectedPawnRegion = RegionNames.YELLOW; break;
            default: selectedPawnRegion = RegionNames.PLAYER_1; break;
        }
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
            Gdx.app.error("GameScreen", "Could not load intro.jpg");
        }*/

        try {
            ThemeManager themeManager = ThemeManager.getInstance();
            String bgImageName = themeManager.getCurrentTheme().equals("Dark") ?
                "images/intro_dark.jpg" : "images/intro.jpg";

            introBackground = new Texture(Gdx.files.internal(bgImageName));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);


            // tint u zavisnost od theme
            if (themeManager.getCurrentTheme().equals("Dark")) {
                bg.setColor(0.8f, 0.8f, 0.9f, 0.9f); //osvetli ga dark theme malko
            } else {
                bg.setColor(1, 1, 1, 0.8f); //dodaj transparency za light theme
            }

            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("ScreenName", "Could not load background image");
        }

        // dobi ili kreiraj skin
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
            }
        }

        boardWidth = 430;
        boardHeight = 430;
        boardX = 20;
        boardY = (480 - boardHeight) / 2;
        cellWidth = boardWidth / 10;
        cellHeight = boardHeight / 10;

        initializePositionMap();

        // Board image
        if (assets.getGameAtlas().findRegion(RegionNames.BOARD) != null) {
            boardImage = new Image(assets.getGameAtlas().findRegion(RegionNames.BOARD));
            boardImage.setSize(boardWidth, boardHeight);
            boardImage.setPosition(boardX, boardY);
            stage.addActor(boardImage);
        }

        // Player pawn
        if (assets.getGameAtlas().findRegion(selectedPawnRegion) != null) {
            playerPawn = new Image(assets.getGameAtlas().findRegion(selectedPawnRegion));
            playerPawn.setSize(35, 35);
            playerPawn.setOrigin(Align.center);
            updatePawnPosition();

            // drag listener
            playerPawn.addListener(new com.badlogic.gdx.scenes.scene2d.utils.DragListener() {
                private float startX, startY;

                @Override
                public void dragStart(InputEvent event, float x, float y, int pointer) {
                    if (canMovePawn && !gameWon) {
                        startX = playerPawn.getX();
                        startY = playerPawn.getY();
                        Gdx.app.log("GameScreen", "Drag started at: " + startX + "," + startY);
                    }
                }

                @Override
                public void drag(InputEvent event, float x, float y, int pointer) {
                    if (canMovePawn && !gameWon) {
                        //getStageX pridobivamo poziciju na kursor kude ga premestue pawn
                        float newX = event.getStageX() - playerPawn.getWidth() / 2; //delimo ss 2 za centar na pawn da ga prati kursor
                        float newY = event.getStageY() - playerPawn.getHeight() / 2;
                        playerPawn.setPosition(newX, newY);
                    }
                }

                @Override
                public void dragStop(InputEvent event, float x, float y, int pointer) {
                    if (canMovePawn && !gameWon) {
                        //koordinati kude pawn bija dropped
                        float dropX = event.getStageX();
                        float dropY = event.getStageY();

                        Gdx.app.log("GameScreen", "Dropped at stage coords: " + dropX + "," + dropY);

                        // proveri na koe pole bija pawn dropped
                        int droppedPosition = getPositionFromScreenCoords(dropX, dropY);

                        Gdx.app.log("GameScreen", "Dropped position: " + droppedPosition + ", need: " + (playerPosition + diceResult));

                        if (droppedPosition > 0 && droppedPosition <= 100) {
                            // proveri dali potez e validan
                            if (droppedPosition == playerPosition + diceResult) {
                                moveToPosition(droppedPosition);
                                canMovePawn = false;
                                diceRolled = false;
                                instructionsLabel.setText("Click 'Roll Dice' again!");
                            } else {
                                //nevalidan poteg
                                playerPawn.setPosition(startX, startY);
                                instructionsLabel.setText("Invalid! Must move exactly " + diceResult + " spaces. Tried: " + droppedPosition);
                            }
                        } else {
                            // nadvor od tablu
                            playerPawn.setPosition(startX, startY);
                            instructionsLabel.setText("Dropped outside board! Try again.");
                        }
                    }
                }
            });

            stage.addActor(playerPawn);
        }

        //desan panel
        Table rightPanel = new Table();
        rightPanel.setPosition(480, 0);
        rightPanel.setSize(320, 480);
        rightPanel.top();
        rightPanel.defaults().pad(10);
        stage.addActor(rightPanel);

        // Labele
        String[] pawnNames = {"Red", "Blue", "Green", "Yellow"};
        playerInfoLabel = new Label(playerName + " - " + pawnNames[selectedPawnIndex], skin);
        playerInfoLabel.setColor(new Color(0.8f, 0.6f, 0f, 1f));
        playerInfoLabel.setFontScale(0.9f);
        playerInfoLabel.setAlignment(Align.center);

        positionLabel = new Label("Position: 1", skin);
        positionLabel.setColor(new Color(0f, 0.5f, 0.7f, 1f));
        positionLabel.setFontScale(0.85f);
        positionLabel.setAlignment(Align.center);

        instructionsLabel = new Label("Click 'Roll Dice' to start!", skin);
        instructionsLabel.setColor(new Color(0.7f, 0.5f, 0f, 1f));
        instructionsLabel.setFontScale(0.75f);
        instructionsLabel.setWrap(true);
        instructionsLabel.setAlignment(Align.center);

        rightPanel.add(playerInfoLabel).width(280).padTop(30).row();
        rightPanel.add(positionLabel).width(280).padTop(5).row();
        rightPanel.add(instructionsLabel).width(280).padTop(10).row();

        //kocka
        TextureRegion diceRegion = assets.getGameAtlas().findRegion(RegionNames.DICE_1);
        if (diceRegion != null) {
            diceImage = new Image(diceRegion);
            diceImage.setSize(100, 100);
            rightPanel.add(diceImage).size(100, 100).padTop(30).row();
        }

        //roll button
        rollButton = new TextButton("ROLL DICE", skin);
        rollButton.setColor(Color.GREEN);
        rollButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                if (!diceRolled && !gameWon) {
                    rollDice();
                }
            }
        });
        rightPanel.add(rollButton).width(180).height(50).padTop(20).row();

        //back button
        backButton = new TextButton("BACK TO MENU", skin);
        backButton.setColor(Color.RED);
        backButton.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });
        rightPanel.add(backButton).width(180).height(50).padBottom(60).expandY().bottom();
    }

    private void initializePositionMap() {

        int pos = 1;

        // Row 9 (dole): pozicije 1-10, left to right
        for (int col = 0; col < 10; col++) {
            positionMap.put(pos++, new Vector2(9, col));
        }
        // Row 8: pozicije 11-20, right to left
        for (int col = 9; col >= 0; col--) {
            positionMap.put(pos++, new Vector2(8, col));
        }
        // Row 7: pozicije 21-30, left to right
        for (int col = 0; col < 10; col++) {
            positionMap.put(pos++, new Vector2(7, col));
        }
        // Row 6: pozicije 31-40, right to left
        for (int col = 9; col >= 0; col--) {
            positionMap.put(pos++, new Vector2(6, col));
        }
        // Row 5: pozicije 41-50, left to right
        for (int col = 0; col < 10; col++) {
            positionMap.put(pos++, new Vector2(5, col));
        }
        // Row 4: pozicije 51-60, right to left
        for (int col = 9; col >= 0; col--) {
            positionMap.put(pos++, new Vector2(4, col));
        }
        // Row 3: pozicije 61-70, left to right
        for (int col = 0; col < 10; col++) {
            positionMap.put(pos++, new Vector2(3, col));
        }
        // Row 2: pozicije 71-80, right to left
        for (int col = 9; col >= 0; col--) {
            positionMap.put(pos++, new Vector2(2, col));
        }
        // Row 1: pozicije 81-90, left to right
        for (int col = 0; col < 10; col++) {
            positionMap.put(pos++, new Vector2(1, col));
        }
        // Row 0 (top): pozicije 91-100, right to left
        for (int col = 9; col >= 0; col--) {
            positionMap.put(pos++, new Vector2(0, col));
        }

        Gdx.app.log("GameScreen", "=== POSITION MAP DEBUG ===");
        Gdx.app.log("GameScreen", "Position 1: " + positionMap.get(1));
        Gdx.app.log("GameScreen", "Position 10: " + positionMap.get(10));
        Gdx.app.log("GameScreen", "Position 11: " + positionMap.get(11));
        Gdx.app.log("GameScreen", "Position 20: " + positionMap.get(20));
        Gdx.app.log("GameScreen", "Position 21: " + positionMap.get(21));
        Gdx.app.log("GameScreen", "Position 30: " + positionMap.get(30));
        Gdx.app.log("GameScreen", "Position 42: " + positionMap.get(42));
        Gdx.app.log("GameScreen", "Position 100: " + positionMap.get(100));
    }

    private void rollDice() {
        if (diceRolled || gameWon) return;

        diceRolled = true;
        rollButton.setDisabled(true);
        instructionsLabel.setText("Rolling...");

        if (assets.getDiceRollSound() != null) {
            assets.getDiceRollSound().play();
        }

        float delayDuration = 0.1f * gameSpeedMultiplier;
        Gdx.app.log("GameScreen", "Dice rolling with speed multiplier: " + gameSpeedMultiplier + ", delay: " + delayDuration);

        diceImage.addAction(Actions.sequence(
            Actions.repeat(8, Actions.sequence(
                Actions.run(() -> showDiceFace(random.nextInt(6) + 1)), //pokazue random kocke od 1-6
                Actions.delay(delayDuration)
            )),
            Actions.run(() -> {
                diceResult = random.nextInt(6) + 1; //bira finalan rezultat za dice sto ke se prikaze
                showDiceFace(diceResult);

                if (playerPosition + diceResult > 100) {
                    instructionsLabel.setText("Need exactly " + (100 - playerPosition) + " to win!");
                    diceRolled = false;
                    rollButton.setDisabled(false);
                } else {
                    instructionsLabel.setText("Drag pawn " + diceResult + " spaces forward!");
                    canMovePawn = true;
                    rollButton.setDisabled(false);
                }
            })
        ));
    }

    private void showDiceFace(int face) {
        String regionName;
        switch (face) {
            case 1: regionName = RegionNames.DICE_1; break;
            case 2: regionName = RegionNames.DICE_2; break;
            case 3: regionName = RegionNames.DICE_3; break;
            case 4: regionName = RegionNames.DICE_4; break;
            case 5: regionName = RegionNames.DICE_5; break;
            case 6: regionName = RegionNames.DICE_6; break;
            default: regionName = RegionNames.DICE; break;
        }

        if (assets.getGameAtlas().findRegion(regionName) != null) {
            diceImage.setDrawable(new Image(assets.getGameAtlas().findRegion(regionName)).getDrawable());
        }
    }

    private void moveToPosition(int newPosition) {
        playerPosition = newPosition;
        totalMoves++; // Count this move

        //proveri gi zmie
        for (int i = 0; i < snakeHeads.length; i++) {
            if (playerPosition == snakeHeads[i]) {
                playerPosition = snakeTails[i];
                instructionsLabel.setText("Snake! Down to " + playerPosition);
                snakesEncountered++;
                if (assets.getSnakeSound() != null) {
                    assets.getSnakeSound().play();
                }
                break;
            }
        }

        //proveri gi slube
        for (int i = 0; i < ladderBottoms.length; i++) {
            if (playerPosition == ladderBottoms[i]) {
                playerPosition = ladderTops[i];
                instructionsLabel.setText("Ladder! Up to " + playerPosition);
                laddersEncountered++;
                if (assets.getLadderSound() != null) {
                    assets.getLadderSound().play();
                }
                break;
            }
        }

        positionLabel.setText("Position: " + playerPosition);
        updatePawnPosition();

        if (playerPosition == 100) {
            gameWon = true;
            instructionsLabel.setText("CONGRATULATIONS! YOU WON!");
            positionLabel.setText("Position: 100 - WINNER!");

            // Sacuvaj gu pobedu u GameManager
            String[] pawnNames = {"Red", "Blue", "Green", "Yellow"};
            String pawnColor = pawnNames[selectedPawnIndex];
            gameManager.saveWin(playerName, pawnColor, totalMoves,
                snakesEncountered, laddersEncountered);

            if (assets.getWinSound() != null) {
                assets.getWinSound().play();
            }
            rollButton.setDisabled(true);
        } else {
            if (assets.getMoveSound() != null) {
                assets.getMoveSound().play();
            }
        }
    }

    private void updatePawnPosition() {
        Vector2 gridPos = positionMap.get(playerPosition);
        if (gridPos == null) {
            Gdx.app.error("GameScreen", "No grid position for " + playerPosition);
            return;
        }

        int row = (int)gridPos.x;
        int col = (int)gridPos.y;


        float pawnX = boardX + (col * cellWidth) + (cellWidth / 2) - (playerPawn.getWidth() / 2);
        float pawnY = boardY + ((9 - row) * cellHeight) + (cellHeight / 2) - (playerPawn.getHeight() / 2) + 5;

        Gdx.app.log("GameScreen", "Position " + playerPosition + " -> row=" + row + ", col=" + col + " -> screen(" + pawnX + "," + pawnY + ")");

        playerPawn.setPosition(pawnX, pawnY);
    }

    private int getPositionFromScreenCoords(float screenX, float screenY) {
        //konvertiraj gi screen coordinates u board position
        float relX = screenX - boardX;
        float relY = screenY - boardY;

        Gdx.app.log("GameScreen", "Checking coords - screenX: " + screenX + ", screenY: " + screenY);
        Gdx.app.log("GameScreen", "Relative to board - relX: " + relX + ", relY: " + relY);

        if (relX < 0 || relX > boardWidth || relY < 0 || relY > boardHeight) {
            Gdx.app.log("GameScreen", "Outside board bounds");
            return -1; //nadvor od tablu
        }

        int col = (int)(relX / cellWidth);
        int row = 9 - (int)(relY / cellHeight);

        Gdx.app.log("GameScreen", "Grid position - row: " + row + ", col: " + col);

        //najdi koja pozicija odgovara na ovuj row/col
        for (Map.Entry<Integer, Vector2> entry : positionMap.entrySet()) {
            Vector2 pos = entry.getValue();
            if ((int)pos.x == row && (int)pos.y == col) {
                Gdx.app.log("GameScreen", "Found position: " + entry.getKey());
                return entry.getKey();
            }
        }

        Gdx.app.log("GameScreen", "No position found for row=" + row + ", col=" + col);
        return -1;
    }


    private void applyThemeToUI() {
        ThemeManager themeManager = ThemeManager.getInstance();

        if (playerInfoLabel != null) {
            playerInfoLabel.setColor(themeManager.getCurrentTheme().equals("Dark") ?
                Color.YELLOW : new Color(0.8f, 0.6f, 0f, 1f));
        }

        if (positionLabel != null) {
            positionLabel.setColor(themeManager.getCurrentTheme().equals("Dark") ?
                Color.CYAN : new Color(0f, 0.5f, 0.7f, 1f));
        }

        if (instructionsLabel != null) {
            instructionsLabel.setColor(themeManager.getCurrentTheme().equals("Dark") ?
                Color.LIGHT_GRAY : new Color(0.7f, 0.5f, 0f, 1f));
        }

        //apdejtira boe na buttons
        if (rollButton != null) {
            rollButton.setColor(themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.2f, 0.6f, 0.2f, 1) : Color.GREEN);
        }

        if (backButton != null) {
            backButton.setColor(themeManager.getCurrentTheme().equals("Dark") ?
                new Color(0.6f, 0.2f, 0.2f, 1) : Color.RED);
        }

        //apdejtira ga background image tint
        if (introBackground != null && stage != null) {
            for (com.badlogic.gdx.scenes.scene2d.Actor actor : stage.getActors()) {
                if (actor instanceof Image) {
                    Image img = (Image) actor;
                    //proveri dali toj e background image
                    if (img.getDrawable() != null && img.getDrawable().toString().contains("intro.jpg")) {
                        if (themeManager.getCurrentTheme().equals("Dark")) {
                            img.setColor(0.4f, 0.4f, 0.5f, 0.8f); // Dark tint
                        } else {
                            img.setColor(1, 1, 1, 0.8f); // Normal tint
                        }
                    }
                }
            }
        }
    }

    @Override
    public void render(float delta) {
        ThemeManager themeManager = ThemeManager.getInstance();
        themeManager.loadTheme(); //reload na sliku u slucaj da se smenila theme

        // namesti gu theme background
        ScreenUtils.clear(themeManager.getBackgroundColor());

        if (frameCount % 60 == 0) { //svaka sekunda
            applyThemeToUI();
        }
        frameCount++;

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

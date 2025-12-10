package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.ThemeManager;

public class LeaderboardScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;
    private Skin skin;
    private Texture introBackground;

    public LeaderboardScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        try {
            introBackground = new Texture(Gdx.files.internal("images/intro.jpg"));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);
            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("LeaderboardScreen", "Could not load intro.jpg");
        }

        //za prikazuvanje na dark theme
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
                skin.add("default", labelStyle);

                TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
                buttonStyle.font = assets.getGameFont();
                skin.add("default", buttonStyle);
            }
        }

        // Main container table - transparent overlay vrz sliku za pozadinu
        Table mainTable = new Table();
        mainTable.setFillParent(true);
        // Add semi-transparent dark overlay to make text more readable
        mainTable.setColor(1, 1, 1, 0.7f);
        stage.addActor(mainTable);

        //Title
        Label.LabelStyle titleStyle = new Label.LabelStyle();
        titleStyle.font = assets.getGameFont();
        titleStyle.fontColor = Color.GOLD;

        Label title = new Label("LEADERBOARD", titleStyle);
        title.setFontScale(1.5f);
        title.setAlignment(Align.center);

        //kontejner za leaderboard ss scroll
        Table leaderboardContainer = createLeaderboardTable();

        //scroll
        ScrollPane scrollPane = new ScrollPane(leaderboardContainer, skin);
        scrollPane.setFadeScrollBars(false);
        scrollPane.setScrollingDisabled(true, false); //samo vertikalan scroll

        // Back button
        TextButton backButton = new TextButton("BACK", skin);
        backButton.addListener(new com.badlogic.gdx.scenes.scene2d.utils.ClickListener() {
            @Override
            public void clicked(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });

        // Layout
        mainTable.top().padTop(20);
        mainTable.add(title).padBottom(20).row();

        //polutransparentna pozadina
        Table scrollContainer = new Table();
        scrollContainer.setBackground(createSemiTransparentBackground());
        scrollContainer.add(scrollPane).fill().expand().pad(10);

        mainTable.add(scrollContainer).fill().expand().pad(10).maxHeight(300).row();
        mainTable.add(backButton).padTop(10).padBottom(20).width(200).height(45);
    }

    private Table createLeaderboardTable() {
        Table table = new Table();
        table.defaults().pad(8);


        Label.LabelStyle headerStyle = new Label.LabelStyle();
        headerStyle.font = assets.getGameFont();
        headerStyle.fontColor = Color.CYAN;

        Label.LabelStyle dataStyle = new Label.LabelStyle();
        dataStyle.font = assets.getGameFont();
        dataStyle.fontColor = Color.WHITE;

        // Header row
        Table headerTable = new Table();
        headerTable.add(new Label("RANK", headerStyle)).width(80).left().padRight(15);
        headerTable.add(new Label("PLAYER", headerStyle)).width(200).left().padRight(15);
        headerTable.add(new Label("SCORE", headerStyle)).width(120).center().padRight(15);
        headerTable.add(new Label("DATE", headerStyle)).width(120).right();
        headerTable.row();

        // Separator line
        headerTable.add().colspan(4).height(2).fillX().padTop(5).padBottom(10);

        table.add(headerTable).colspan(4).fillX().padBottom(10).row();

        Object[][] data = {
            {1, "Dragon Slayer", 1250, "15.03.2024"},
            {2, "Snake Charmer", 980, "14.03.2024"},
            {3, "Ladder Master", 875, "13.03.2024"},
            {4, "Board Walker", 720, "12.03.2024"},
            {5, "Dice Roller", 650, "11.03.2024"},
            {6, "Pawn Mover", 580, "10.03.2024"},
            {7, "Game Champion", 520, "09.03.2024"},
            {8, "Victory Seeker", 480, "08.03.2024"},
            {9, "Strategy Expert", 420, "07.03.2024"},
            {10, "Board Newbie", 380, "06.03.2024"},
            {11, "Quick Starter", 350, "05.03.2024"},
            {12, "Lucky Player", 320, "04.03.2024"},
            {13, "Board Explorer", 300, "03.03.2024"},
            {14, "Snake Avoider", 280, "02.03.2024"},
            {15, "Ladder Climber", 250, "01.03.2024"},
            {16, "Game Master", 230, "28.02.2024"},
            {17, "Board King", 210, "27.02.2024"},
            {18, "Dice Master", 200, "26.02.2024"},
            {19, "Snake Tamer", 190, "25.02.2024"},
            {20, "Ladder Hero", 180, "24.02.2024"}
        };

        for (int i = 0; i < data.length; i++) {
            Object[] row = data[i];

            Color rankColor;
            if ((int)row[0] == 1) {
                rankColor = Color.GOLD;
            } else if ((int)row[0] == 2) {
                rankColor = Color.LIGHT_GRAY;
            } else if ((int)row[0] == 3) {
                rankColor = new Color(0.8f, 0.5f, 0.2f, 1); // Bronze
            } else {
                rankColor = Color.WHITE;
            }

            Label rankLabel = new Label(row[0].toString(), dataStyle);
            rankLabel.setColor(rankColor);
            rankLabel.setFontScale(0.9f);

            Label nameLabel = new Label(row[1].toString(), dataStyle);
            nameLabel.setFontScale(0.9f);

            Label scoreLabel = new Label(row[2] + " PTS", dataStyle);
            scoreLabel.setColor(Color.YELLOW);
            scoreLabel.setFontScale(0.9f);

            Label dateLabel = new Label(row[3].toString(), dataStyle);
            dateLabel.setColor(Color.LIGHT_GRAY);
            dateLabel.setFontScale(0.85f);

            table.add(rankLabel).width(80).left().padRight(15);
            table.add(nameLabel).width(200).left().padRight(15);
            table.add(scoreLabel).width(120).center().padRight(15);
            table.add(dateLabel).width(120).right();
            table.row();
        }

        return table;
    }

    private com.badlogic.gdx.scenes.scene2d.utils.Drawable createSemiTransparentBackground() {

        com.badlogic.gdx.graphics.Pixmap pixmap = new com.badlogic.gdx.graphics.Pixmap(1, 1, com.badlogic.gdx.graphics.Pixmap.Format.RGBA8888);
        pixmap.setColor(new Color(0.1f, 0.1f, 0.15f, 0.8f)); //polutransparentna dark pozadina
        pixmap.fill();
        com.badlogic.gdx.graphics.Texture texture = new com.badlogic.gdx.graphics.Texture(pixmap);
        pixmap.dispose();
        return new com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable(texture);
    }

    @Override
    public void render(float delta) {
        // nasmeti gu  theme background color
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

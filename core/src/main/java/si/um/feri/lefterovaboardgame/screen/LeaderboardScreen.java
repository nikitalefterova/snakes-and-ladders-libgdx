package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;

public class LeaderboardScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;

    public LeaderboardScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        // Create a simple skin on the fly
        Skin skin = new Skin();

        // Title style
        Label.LabelStyle titleStyle = new Label.LabelStyle();
        titleStyle.font = assets.getGameFont();
        titleStyle.fontColor = Color.YELLOW;

        // Regular label style
        Label.LabelStyle labelStyle = new Label.LabelStyle();
        labelStyle.font = assets.getGameFont();
        labelStyle.fontColor = Color.WHITE;

        // Header style
        Label.LabelStyle headerStyle = new Label.LabelStyle();
        headerStyle.font = assets.getGameFont();
        headerStyle.fontColor = Color.CYAN;

        Table mainTable = new Table();
        mainTable.setFillParent(true);
        stage.addActor(mainTable);

        // Title
        Label title = new Label("LEADERBOARD", titleStyle);
        title.setAlignment(Align.center);

        // Header
        Table headerTable = new Table();
        headerTable.add(new Label("RANK", headerStyle)).width(100).left().pad(10);
        headerTable.add(new Label("PLAYER NAME", headerStyle)).width(250).left().pad(10);
        headerTable.add(new Label("SCORE", headerStyle)).width(150).center().pad(10);
        headerTable.add(new Label("DATE", headerStyle)).width(150).right().pad(10);
        headerTable.row();

        // Add a line separator
        Table separator = new Table();
        separator.setColor(Color.GRAY);
        headerTable.add(separator).colspan(4).height(1).fillX().padTop(5).padBottom(15);

        // Scores
        Table scoresTable = new Table();

        // Sample data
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
            {10, "Board Newbie", 380, "06.03.2024"}
        };

        for (int i = 0; i < data.length; i++) {
            Object[] row = data[i];

            // Rank color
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

            Label rankLabel = new Label(row[0].toString(), labelStyle);
            rankLabel.setColor(rankColor);

            Label nameLabel = new Label(row[1].toString(), labelStyle);
            Label scoreLabel = new Label(row[2] + " pts", labelStyle);
            scoreLabel.setColor(Color.YELLOW);
            Label dateLabel = new Label(row[3].toString(), labelStyle);
            dateLabel.setColor(Color.LIGHT_GRAY);

            scoresTable.add(rankLabel).width(100).pad(8).left();
            scoresTable.add(nameLabel).width(250).pad(8).left();
            scoresTable.add(scoreLabel).width(150).pad(8).center();
            scoresTable.add(dateLabel).width(150).pad(8).right();
            scoresTable.row();
        }

        // Back button
        TextButton.TextButtonStyle buttonStyle = new TextButton.TextButtonStyle();
        buttonStyle.font = assets.getGameFont();
        buttonStyle.fontColor = Color.WHITE;

        TextButton backButton = new TextButton("BACK TO MENU", buttonStyle);
        backButton.setColor(Color.RED);
        backButton.addListener(event -> {
            game.setScreen(new MenuScreen(game, assets));
            return true;
        });

        // Layout
        mainTable.top();
        mainTable.add(title).padTop(30).padBottom(20).row();
        mainTable.add(headerTable).fillX().padBottom(10).row();
        mainTable.add(scoresTable).fill().expand().pad(10).row();
        mainTable.add(backButton).padTop(20).padBottom(30).width(250).height(60);

        skin.dispose();
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1);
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
    }
}

package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;

public class MenuScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;

    private Stage stage;
    private Skin skin;

    public MenuScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        skin = new Skin(Gdx.files.internal("skin/skin-composer-ui.json"));

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        TextButton playBtn = new TextButton("PLAY", skin);
        TextButton leaderboardBtn = new TextButton("LEADERBOARD", skin);
        TextButton quitBtn = new TextButton("QUIT", skin);

        playBtn.addListener(event -> {
            game.setScreen(new GameScreen(game, assets));
            return true;
        });

        leaderboardBtn.addListener(event -> {
            game.setScreen(new LeaderboardScreen(game, assets));
            return true;
        });

        quitBtn.addListener(event -> {
            Gdx.app.exit();
            return true;
        });

        table.defaults().pad(20).width(200).height(60);

        table.add(playBtn).row();
        table.add(leaderboardBtn).row();
        table.add(quitBtn);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1);
        stage.act(delta);
        stage.draw();
    }

    @Override
    public void dispose() {
        stage.dispose();
    }
}

package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;

public class MenuScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;

    private Stage stage;
    private Skin skin;
    private Texture introBackground;

    public MenuScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new StretchViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        try {
            introBackground = new Texture(Gdx.files.internal("images/intro.jpg"));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);
            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("MenuScreen", "Could not load intro.jpg");
        }

        skin = new Skin(Gdx.files.internal("skin/skin-composer-ui.json"));

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        TextButton playBtn = new TextButton("PLAY", skin);
        TextButton leaderboardBtn = new TextButton("LEADERBOARD", skin);
        TextButton quitBtn = new TextButton("QUIT", skin);


        playBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                game.setScreen(new PlayerSelectionScreen(game, assets));
            }
        });

        leaderboardBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                game.setScreen(new LeaderboardScreen(game, assets));
            }
        });

        quitBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                Gdx.app.exit();
            }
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
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        if (skin != null) skin.dispose();
        if (introBackground != null) introBackground.dispose();
    }
}

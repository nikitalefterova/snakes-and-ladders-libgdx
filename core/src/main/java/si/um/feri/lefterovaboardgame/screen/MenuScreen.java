package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.ThemeManager;

public class MenuScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private final ThemeManager themeManager;

    private Stage stage;
    private Skin skin;
    private Texture introBackground;
    private Image bgImage;

    public MenuScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
        this.themeManager = ThemeManager.getInstance();
    }

    @Override
    public void show() {
        stage = new Stage(new StretchViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        themeManager.loadTheme();

        loadBackgroundImage();

        skin = new Skin(Gdx.files.internal("skin/skin-composer-ui.json"));

        Table table = new Table();
        table.setFillParent(true);
        stage.addActor(table);

        TextButton playBtn = new TextButton("PLAY", skin);
        TextButton settingsBtn = new TextButton("SETTINGS", skin);
        TextButton leaderboardBtn = new TextButton("LEADERBOARD", skin);
        TextButton quitBtn = new TextButton("QUIT", skin);

        //theme boe za buttons
        if (themeManager.getCurrentTheme().equals("Dark")) {
            playBtn.setColor(themeManager.getButtonColor());
            settingsBtn.setColor(themeManager.getButtonColor());
            leaderboardBtn.setColor(themeManager.getButtonColor());
            quitBtn.setColor(themeManager.getAccentColor());
        } else {
            playBtn.setColor(Color.LIGHT_GRAY);
            settingsBtn.setColor(Color.LIGHT_GRAY);
            leaderboardBtn.setColor(Color.LIGHT_GRAY);
            quitBtn.setColor(Color.LIGHT_GRAY);
        }

        playBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                game.setScreen(new PlayerSelectionScreen(game, assets));
            }
        });

        settingsBtn.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, com.badlogic.gdx.scenes.scene2d.Actor actor) {
                game.setScreen(new SettingsScreen(game, assets));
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

        table.defaults().pad(15).width(200).height(50);
        table.add(playBtn).row();
        table.add(settingsBtn).row(); //.row koristimo za sledekji button da e u nov red
        table.add(leaderboardBtn).row();
        table.add(quitBtn);
    }

    private void loadBackgroundImage() {
        //izbrishi prethodnu pozadinu ako postoi
        if (introBackground != null) {
            introBackground.dispose();
            introBackground = null;
        }

        if (bgImage != null) {
            bgImage.remove();
            bgImage = null;
        }

        String bgImageName = "images/intro.jpg"; // Default

        try {
            if (themeManager.getCurrentTheme().equals("Dark")) {
                if (Gdx.files.internal("images/intro_dark.jpg").exists()) {
                    bgImageName = "images/intro_dark.jpg";
                }
            }

            introBackground = new Texture(Gdx.files.internal(bgImageName));
            bgImage = new Image(introBackground);
            bgImage.setFillParent(true);

            bgImage.setColor(Color.WHITE);

            stage.addActor(bgImage);
        } catch (Exception e) {
            Gdx.app.error("MenuScreen", "Could not load background image: " + bgImageName);
        }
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
        if (skin != null) skin.dispose();
        if (introBackground != null) introBackground.dispose();
    }
}

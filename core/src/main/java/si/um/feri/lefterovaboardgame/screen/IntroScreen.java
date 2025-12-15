package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.utils.ClickListener;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.StretchViewport;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.RegionNames;
import si.um.feri.lefterovaboardgame.ThemeManager;

public class IntroScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage; //scene2d contejner
    private Texture introBackground;

    public IntroScreen(LefterovaBoardGame game, Assets assets) {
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
        } catch (Exception e) {
            Gdx.app.error("IntroScreen", "Could not load intro.jpg");
        }*/


        if (introBackground != null) {
            Image bg = new Image(introBackground);
            bg.setFillParent(true);
            stage.addActor(bg);
        }

        try {
            ThemeManager themeManager = ThemeManager.getInstance();
            String bgImageName = themeManager.getCurrentTheme().equals("Dark") ?
                "images/intro_dark.jpg" : "images/intro.jpg";

            introBackground = new Texture(Gdx.files.internal(bgImageName));
            Image bg = new Image(introBackground);
            bg.setFillParent(true);

            //dodadi tint zavismo od theme
            if (themeManager.getCurrentTheme().equals("Dark")) {
                bg.setColor(0.8f, 0.8f, 0.9f, 0.9f);
            } else {
                bg.setColor(1, 1, 1, 0.8f);
            }

            stage.addActor(bg);
        } catch (Exception e) {
            Gdx.app.error("ScreenName", "Could not load background image");
        }

        Label.LabelStyle titleStyle = new Label.LabelStyle();
        titleStyle.font = assets.getGameFont();
        titleStyle.fontColor = Color.GOLD;

        Label title = new Label("SNAKES & LADDERS", titleStyle);
        title.setFontScale(1.5f);
        title.setAlignment(Align.center);
        title.setPosition(400, 380, Align.center);

        // Title animation
        title.getColor().a = 0; //alfa komponenta od rgb
        title.addAction(Actions.sequence(
            Actions.parallel(
                Actions.fadeIn(1.5f),
                Actions.scaleTo(1.1f, 1.1f, 1.5f)
            ),
            Actions.forever(Actions.sequence( //pulsira zauvek
                Actions.scaleTo(1.15f, 1.15f, 0.8f),
                Actions.scaleTo(1.05f, 1.05f, 0.8f)
            ))
        ));
        stage.addActor(title);


        Label subtitle = new Label("Climb to victory!", titleStyle);
        subtitle.setFontScale(0.7f);
        subtitle.setColor(Color.CYAN);
        subtitle.setAlignment(Align.center);
        subtitle.setPosition(400, 340, Align.center);
        subtitle.getColor().a = 0;
        subtitle.addAction(Actions.sequence(
            Actions.delay(0.5f),
            Actions.fadeIn(1.0f)
        ));
        stage.addActor(subtitle);

        animateSnake1();
        animateSnake2();
        animateSnake3();

        animateLadder1();
        animateLadder2();

        Label clickLabel = new Label("Click Anywhere", titleStyle);
        clickLabel.setFontScale(0.8f);
        clickLabel.setColor(Color.GREEN);
        clickLabel.setAlignment(Align.center);
        clickLabel.setPosition(400, 50, Align.center);
        clickLabel.getColor().a = 0;
        clickLabel.addAction(Actions.sequence(
            Actions.delay(1.0f),
            Actions.fadeIn(0.5f),
            Actions.forever(Actions.sequence(
                Actions.fadeOut(0.8f),
                Actions.fadeIn(0.8f)
            ))
        ));
        stage.addActor(clickLabel);

        stage.addListener(new ClickListener() {
            @Override
            public void clicked(InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });
    }

    private void animateSnake1() {
        TextureRegion snakeRegion = assets.getGameAtlas().findRegion(RegionNames.SNAKE1);
        if (snakeRegion != null) {
            Image snake = new Image(snakeRegion);
            snake.setSize(100, 100);
            snake.setPosition(-150, 220);
            snake.setOrigin(Align.center);
            snake.getColor().a = 0;

            snake.addAction(Actions.sequence(
                Actions.delay(0.3f),
                Actions.parallel(
                    Actions.moveTo(275, 200, 2.0f),
                    Actions.fadeIn(1.0f),
                    Actions.rotateBy(360, 2.0f)
                ),
                Actions.forever(Actions.sequence(
                    Actions.moveBy(0, 15, 1.0f),
                    Actions.moveBy(0, -15, 1.0f)
                ))
            ));
            stage.addActor(snake);
        }
    }

    private void animateSnake2() {
        TextureRegion snakeRegion = assets.getGameAtlas().findRegion(RegionNames.SNAKE2);
        if (snakeRegion != null) {
            Image snake = new Image(snakeRegion);
            snake.setSize(90, 90);
            snake.setPosition(850, 130);
            snake.setOrigin(Align.center);
            snake.getColor().a = 0;

            snake.addAction(Actions.sequence(
                Actions.delay(0.8f),
                Actions.parallel(
                    Actions.moveTo(640, 100, 2.5f),
                    Actions.fadeIn(1.2f),
                    Actions.rotateBy(-360, 2.5f)
                ),
                Actions.forever(Actions.sequence(
                    Actions.rotateBy(20, 0.6f),
                    Actions.rotateBy(-20, 0.6f)
                ))
            ));
            stage.addActor(snake);
        }
    }

    private void animateSnake3() {
        TextureRegion snakeRegion = assets.getGameAtlas().findRegion(RegionNames.SNAKE3);
        if (snakeRegion != null) {
            Image snake = new Image(snakeRegion);
            snake.setSize(100, 100);
            snake.setPosition(-120, 100);
            snake.setOrigin(Align.center);
            snake.getColor().a = 0;

            snake.addAction(Actions.sequence(
                Actions.delay(1.2f),
                Actions.parallel(
                    Actions.moveTo(60, 100, 1.8f),
                    Actions.fadeIn(1.0f),
                    Actions.scaleTo(1.2f, 1.2f, 1.8f)
                ),
                Actions.forever(Actions.sequence(
                    Actions.scaleTo(1.3f, 1.3f, 0.7f),
                    Actions.scaleTo(1.1f, 1.1f, 0.7f)
                ))
            ));
            stage.addActor(snake);
        }
    }

    private void animateLadder1() {
        TextureRegion ladderRegion = assets.getGameAtlas().findRegion(RegionNames.LADDERS1);
        if (ladderRegion != null) {
            Image ladder = new Image(ladderRegion);
            ladder.setSize(70, 120);
            ladder.setPosition(280, -150);
            ladder.setOrigin(Align.center);
            ladder.getColor().a = 0;

            ladder.addAction(Actions.sequence(
                Actions.delay(0.5f),
                Actions.parallel(
                    Actions.moveTo(415, 200, 2.2f),
                    Actions.fadeIn(1.0f),
                    Actions.rotateBy(380, 2.2f)
                ),
                Actions.forever(Actions.sequence(
                    Actions.moveBy(10, 0, 0.9f),
                    Actions.moveBy(-10, 0, 0.9f)
                ))
            ));
            stage.addActor(ladder);
        }
    }

    private void animateLadder2() {
        TextureRegion ladderRegion = assets.getGameAtlas().findRegion(RegionNames.LADDERS2);
        if (ladderRegion != null) {
            Image ladder = new Image(ladderRegion);
            ladder.setSize(60, 110);
            ladder.setPosition(-100, 250); //uletue od levu stranu
            ladder.setOrigin(Align.center);
            ladder.getColor().a = 0;

            ladder.addAction(Actions.sequence(
                Actions.delay(1.0f),
                Actions.parallel(
                    Actions.moveTo(170, 320, 2.0f),
                    Actions.fadeIn(1.2f),
                    Actions.rotateBy(-200, 2.0f)
                ),
                Actions.forever(Actions.sequence(
                    Actions.rotateBy(15, 0.8f),
                    Actions.rotateBy(-15, 0.8f)
                ))
            ));
            stage.addActor(ladder);
        }
    }

    @Override
    public void render(float delta) {
        //ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1);
        // theme background color
        Preferences prefs = Gdx.app.getPreferences("lefterova_board_game_settings");
        String theme = prefs.getString("theme", "Light");

        if (theme.equals("Dark")) {
            // Dark mode - dark background
            ScreenUtils.clear(0.05f, 0.05f, 0.1f, 1);
        } else {
            // Light mode - light background
            ScreenUtils.clear(0.85f, 0.85f, 0.9f, 1);
        }
        stage.act(delta); //apdejtira gi svi actors na stage
        stage.draw(); //crta gi svi actors
    }

    @Override //kd ke se smeni golemina na prozor da se prilagodi
    public void resize(int width, int height) {
        stage.getViewport().update(width, height, true);
    }

    @Override
    public void dispose() {
        stage.dispose();
        if (introBackground != null) {
            introBackground.dispose();
        }
    }
}

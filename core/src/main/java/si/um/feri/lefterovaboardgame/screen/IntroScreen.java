package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.graphics.g2d.BitmapFont;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;

public class IntroScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;
    private Stage stage;
    private float time = 0;
    private static final float DURATION = 4.5f; // Increased for longer animation

    public IntroScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(800, 480), game.getBatch());

        // Create title label
        Label.LabelStyle titleStyle = new Label.LabelStyle();
        titleStyle.font = assets.getGameFont();
        titleStyle.fontColor = Color.YELLOW;

        Label title = new Label("SNAKES & LADDERS", titleStyle);
        title.setPosition(400 - title.getWidth()/2, 400);
        title.setColor(1, 1, 1, 0); // Start transparent
        title.addAction(Actions.sequence(
            Actions.delay(0.5f),
            Actions.fadeIn(1.5f),
            Actions.delay(1f),
            Actions.fadeOut(1f)
        ));

        // Create multiple snakes and ladders for thematic animation
        if (assets.getGameAtlas().findRegion("red") != null) {
            // Red pawn moving up a ladder
            Image redPawn = new Image(assets.getGameAtlas().findRegion("red"));
            redPawn.setPosition(200, 50);
            redPawn.setScale(0.8f);
            redPawn.addAction(Actions.sequence(
                Actions.delay(0.8f),
                Actions.parallel(
                    Actions.moveTo(200, 250, 2f),
                    Actions.rotateBy(720, 2f)
                ),
                Actions.fadeOut(0.5f)
            ));

            // Green pawn moving down a snake
            Image greenPawn = new Image(assets.getGameAtlas().findRegion("green"));
            greenPawn.setPosition(600, 300);
            greenPawn.setScale(0.8f);
            greenPawn.addAction(Actions.sequence(
                Actions.delay(1f),
                Actions.parallel(
                    Actions.moveTo(600, 100, 2f),
                    Actions.rotateBy(-720, 2f)
                ),
                Actions.fadeOut(0.5f)
            ));

            // Create visual ladder using multiple pawns
            for (int i = 0; i < 5; i++) {
                Image ladderRung = new Image(assets.getGameAtlas().findRegion("yellow"));
                ladderRung.setPosition(180 + i * 10, 60 + i * 40);
                ladderRung.setScale(0.3f, 1.5f);
                ladderRung.setColor(Color.BROWN);
                ladderRung.addAction(Actions.sequence(
                    Actions.delay(i * 0.1f),
                    Actions.fadeIn(0.3f),
                    Actions.delay(2f - i * 0.1f),
                    Actions.fadeOut(0.3f)
                ));
                stage.addActor(ladderRung);
            }

            // Create visual snake using multiple pawns
            for (int i = 0; i < 8; i++) {
                Image snakeSegment = new Image(assets.getGameAtlas().findRegion("blue"));
                snakeSegment.setPosition(580 + (i % 2 == 0 ? 20 : -20), 280 - i * 25);
                snakeSegment.setScale(0.4f, 0.8f);
                snakeSegment.setColor(Color.GREEN);
                snakeSegment.addAction(Actions.sequence(
                    Actions.delay(i * 0.1f),
                    Actions.fadeIn(0.3f),
                    Actions.delay(2f - i * 0.1f),
                    Actions.fadeOut(0.3f)
                ));
                stage.addActor(snakeSegment);
            }

            stage.addActor(redPawn);
            stage.addActor(greenPawn);
        }

        // Add subtitle
        Label subtitle = new Label("Climb to Victory!", titleStyle);
        subtitle.setPosition(400 - subtitle.getWidth()/2, 350);
        subtitle.setColor(1, 1, 1, 0);
        subtitle.addAction(Actions.sequence(
            Actions.delay(2f),
            Actions.fadeIn(1f),
            Actions.delay(1f),
            Actions.fadeOut(1f)
        ));

        stage.addActor(title);
        stage.addActor(subtitle);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.1f, 0.15f, 1);
        time += delta;

        if (time > DURATION) {
            game.setScreen(new MenuScreen(game, assets));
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
    }
}

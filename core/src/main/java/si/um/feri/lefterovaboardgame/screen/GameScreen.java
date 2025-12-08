package si.um.feri.lefterovaboardgame.screen;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.ScreenUtils;

import si.um.feri.lefterovaboardgame.Assets;
import si.um.feri.lefterovaboardgame.LefterovaBoardGame;
import si.um.feri.lefterovaboardgame.RegionNames;

public class GameScreen extends ScreenAdapter {

    private final LefterovaBoardGame game;
    private final Assets assets;

    private Stage stage;
    private Skin skin;

    public GameScreen(LefterovaBoardGame game, Assets assets) {
        this.game = game;
        this.assets = assets;
    }

    @Override
    public void show() {
        stage = new Stage(new FitViewport(800, 480), game.getBatch());
        Gdx.input.setInputProcessor(stage);

        Skin skin = assets.getSkin();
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

        Table root = new Table();
        root.setFillParent(true);
        stage.addActor(root);

        // Title
        Label title = new Label("Snakes & Ladders - Game (placeholder)", skin);
        root.top().padTop(10);
        root.add(title).colspan(3).padBottom(20).row();

        // Board image od atlas
        if (assets.getGameAtlas().findRegion(RegionNames.BOARD) != null) {
            Image board = new Image(assets.getGameAtlas().findRegion(RegionNames.BOARD));
                        float boardWidth = 480f;
            float scale = boardWidth / board.getWidth();
            board.setSize(board.getWidth() * scale, board.getHeight() * scale);
            root.add(board).colspan(3).center().padBottom(20).row();
        } else {
            root.add(new Label("Board image missing in atlas", skin)).colspan(3).row();
        }


        Table pawns = new Table();
        if (assets.getGameAtlas().findRegion(RegionNames.PLAYER_1) != null) {
            pawns.add(new Image(assets.getGameAtlas().findRegion(RegionNames.PLAYER_1))).pad(10);
        }
        if (assets.getGameAtlas().findRegion(RegionNames.PLAYER_2) != null) {
            pawns.add(new Image(assets.getGameAtlas().findRegion(RegionNames.PLAYER_2))).pad(10);
        }
        if (assets.getGameAtlas().findRegion(RegionNames.PLAYER_3) != null) {
            pawns.add(new Image(assets.getGameAtlas().findRegion(RegionNames.PLAYER_3))).pad(10);
        }
        if (assets.getGameAtlas().findRegion(RegionNames.PLAYER_4) != null) {
            pawns.add(new Image(assets.getGameAtlas().findRegion(RegionNames.PLAYER_4))).pad(10);
        }
        root.add(pawns).colspan(3).row();

        // Back button
        TextButton back = new TextButton("BACK", skin);
        back.addListener(new com.badlogic.gdx.scenes.scene2d.utils.ClickListener() {
            @Override public void clicked(com.badlogic.gdx.scenes.scene2d.InputEvent event, float x, float y) {
                game.setScreen(new MenuScreen(game, assets));
            }
        });

        root.add(back).colspan(3).center().padTop(20);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.1f, 0.12f, 0.14f, 1);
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
        if (skin != null && skin != assets.getSkin()) {
            skin.dispose();
        }    }
}

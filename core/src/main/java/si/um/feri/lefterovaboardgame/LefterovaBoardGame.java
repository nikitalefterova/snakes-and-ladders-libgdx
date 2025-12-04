package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import si.um.feri.lefterovaboardgame.screen.IntroScreen;

public class LefterovaBoardGame extends Game {
    private Assets assets;
    public SpriteBatch batch;


    @Override
    public void create() {
        assets = new Assets();
        assets.loadAssets();

        batch = new SpriteBatch();

        Gdx.app.log("Assets", "Game initialized");

        // print loadirani regioni
        TextureAtlas atlas = assets.getGameAtlas();
        Gdx.app.log("Assets", "Atlas has " + atlas.getRegions().size + " regions");

/*
        // Start background music
        assets.getBackgroundMusic().setLooping(true);
        assets.getBackgroundMusic().setVolume(0.5f);
        assets.getBackgroundMusic().play();

 */
        setScreen(new IntroScreen(this, assets));
    }

    @Override
    public void render() {
        // Clear the screen
        Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Let the current screen render itself
        super.render();
    }

    @Override
    public void dispose() {
        batch.dispose();
        if (assets != null) {
            assets.dispose();
        }
    }
    public SpriteBatch getBatch() {
        return batch;
    }

    public Assets getAssets() {
        return assets;
    }

}

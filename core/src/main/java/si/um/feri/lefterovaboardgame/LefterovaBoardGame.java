package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.ApplicationAdapter;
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

public class LefterovaBoardGame extends ApplicationAdapter {
    private Assets assets;
    private SpriteBatch batch;

    @Override
    public void create() {
        assets = new Assets();
        assets.loadAssets();
        batch = new SpriteBatch();

        // Test: print loaded regions
        TextureAtlas atlas = assets.getGameAtlas();
        Gdx.app.log("Assets", "Atlas has " + atlas.getRegions().size + " regions");

        // Start background music
        assets.getBackgroundMusic().setLooping(true);
        assets.getBackgroundMusic().setVolume(0.5f);
        assets.getBackgroundMusic().play();
    }

    @Override
    public void render() {
        Gdx.gl.glClearColor(0.15f, 0.15f, 0.2f, 1f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        // Your game rendering here
    }

    @Override
    public void dispose() {
        if (batch != null) batch.dispose();
        if (assets != null) assets.dispose();
    }
}

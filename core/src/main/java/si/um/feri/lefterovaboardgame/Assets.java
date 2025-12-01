package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.utils.Disposable;

public class Assets implements Disposable {
    private final AssetManager assetManager = new AssetManager();

    // Cached references
    private TextureAtlas gameAtlas;
    private BitmapFont gameFont;

    public void loadAssets() {
        // Queue all assets for loading
        assetManager.load(AssetDescriptors.GAME_ATLAS);
        assetManager.load(AssetDescriptors.GAME_FONT);
        assetManager.load(AssetDescriptors.BACKGROUND_MUSIC);
        assetManager.load(AssetDescriptors.DICE_ROLL_SOUND);
        assetManager.load(AssetDescriptors.MOVE_SOUND);
        assetManager.load(AssetDescriptors.WIN_SOUND);
        assetManager.load(AssetDescriptors.SNAKE_SOUND);
        assetManager.load(AssetDescriptors.LADDER_SOUND);

        // Block until all assets are loaded
        assetManager.finishLoading();

        // Cache frequently used assets
        gameAtlas = assetManager.get(AssetDescriptors.GAME_ATLAS);
        gameFont = assetManager.get(AssetDescriptors.GAME_FONT);
    }

    public TextureAtlas getGameAtlas() {
        return gameAtlas;
    }

    public BitmapFont getGameFont() {
        return gameFont;
    }

    public Music getBackgroundMusic() {
        return assetManager.get(AssetDescriptors.BACKGROUND_MUSIC);
    }

    public Sound getDiceRollSound() {
        return assetManager.get(AssetDescriptors.DICE_ROLL_SOUND);
    }

    public Sound getMoveSound() {
        return assetManager.get(AssetDescriptors.MOVE_SOUND);
    }

    public Sound getWinSound() {
        return assetManager.get(AssetDescriptors.WIN_SOUND);
    }

    public Sound getSnakeSound() {
        return assetManager.get(AssetDescriptors.SNAKE_SOUND);
    }

    public Sound getLadderSound() {
        return assetManager.get(AssetDescriptors.LADDER_SOUND);
    }

    public float getLoadingProgress() {
        return assetManager.getProgress();
    }

    @Override
    public void dispose() {
        assetManager.dispose();
    }
}

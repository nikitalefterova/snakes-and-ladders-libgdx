package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Disposable;

public class Assets implements Disposable {
    private final AssetManager assetManager = new AssetManager();

    private TextureAtlas gameAtlas;
    private BitmapFont gameFont;
    private boolean assetsLoaded = false;

    public void loadAssets() {
        try {

            assetManager.load(AssetPaths.GAME_ATLAS, TextureAtlas.class);
            assetManager.load(AssetPaths.GAME_FONT, BitmapFont.class);

            assetManager.finishLoading();

            // Cache essential assets
            gameAtlas = assetManager.get(AssetPaths.GAME_ATLAS, TextureAtlas.class);
            gameFont = assetManager.get(AssetPaths.GAME_FONT, BitmapFont.class);

            Gdx.app.log("Assets", "Essential assets loaded successfully");
            Gdx.app.log("Assets", "Atlas regions: " + gameAtlas.getRegions().size);

            loadOptionalAssets();
            assetManager.finishLoading();

            assetsLoaded = true;

        } catch (Exception e) {
            Gdx.app.error("Assets", "Error loading essential assets: " + e.getMessage());
            assetsLoaded = true;
        }
    }

    private void loadOptionalAssets() {
        try {
            try {
                assetManager.load(AssetPaths.UI_SKIN, Skin.class);
                Gdx.app.log("Assets", "Loading skin: " + AssetPaths.UI_SKIN);
            } catch (Exception e) {
                Gdx.app.error("Assets", "Could not load skin: " + e.getMessage());
            }

            try {
                if (Gdx.files.internal(AssetPaths.BACKGROUND_MUSIC).exists()) {
                    assetManager.load(AssetPaths.BACKGROUND_MUSIC, Music.class);
                    Gdx.app.log("Assets", "Loading music: " + AssetPaths.BACKGROUND_MUSIC);
                } else {
                    Gdx.app.error("Assets", "Music file not found: " + AssetPaths.BACKGROUND_MUSIC);
                }
            } catch (Exception e) {
                Gdx.app.error("Assets", "Error loading music: " + e.getMessage());
            }

            String[] soundPaths = {
                AssetPaths.DICE_ROLL_SOUND,
                AssetPaths.MOVE_SOUND,
                AssetPaths.WIN_SOUND,
                AssetPaths.SNAKE_SOUND,
                AssetPaths.LADDER_SOUND
            };

            for (String path : soundPaths) {
                try {
                    if (Gdx.files.internal(path).exists()) {
                        assetManager.load(path, Sound.class);
                        Gdx.app.log("Assets", "Loading sound: " + path);
                    } else {
                        Gdx.app.error("Assets", "Sound file not found: " + path);
                    }
                } catch (Exception e) {
                    Gdx.app.error("Assets", "Error loading sound " + path + ": " + e.getMessage());
                }
            }

        } catch (Exception e) {
            Gdx.app.error("Assets", "Error loading optional assets: " + e.getMessage());
        }
    }

    public TextureAtlas getGameAtlas() {
        return gameAtlas;
    }

    public BitmapFont getGameFont() {
        return gameFont;
    }

    public Music getBackgroundMusic() {
        try {
            if (assetManager.isLoaded(AssetPaths.BACKGROUND_MUSIC, Music.class)) {
                return assetManager.get(AssetPaths.BACKGROUND_MUSIC, Music.class);
            }
        } catch (Exception e) {
            Gdx.app.error("Assets", "Background music not available: " + e.getMessage());
        }
        return null;
    }

    public Sound getDiceRollSound() {
        return getSound(AssetPaths.DICE_ROLL_SOUND);
    }

    public Sound getMoveSound() {
        return getSound(AssetPaths.MOVE_SOUND);
    }

    public Sound getWinSound() {
        return getSound(AssetPaths.WIN_SOUND);
    }

    public Sound getSnakeSound() {
        return getSound(AssetPaths.SNAKE_SOUND);
    }

    public Sound getLadderSound() {
        return getSound(AssetPaths.LADDER_SOUND);
    }

    private Sound getSound(String path) {
        try {
            if (assetManager.isLoaded(path, Sound.class)) {
                return assetManager.get(path, Sound.class);
            }
        } catch (Exception e) {
            Gdx.app.error("Assets", "Sound not available: " + path + " - " + e.getMessage());
        }
        return null;
    }

    public Skin getSkin() {
        try {
            if (assetManager.isLoaded(AssetPaths.UI_SKIN, Skin.class)) {
                return assetManager.get(AssetPaths.UI_SKIN, Skin.class);
            }
        } catch (Exception e) {
            Gdx.app.error("Assets", "Skin not available: " + e.getMessage());
        }
        return null;
    }

    public boolean updateLoading() {
        if (assetsLoaded) {
            return true;
        }

        if (assetManager.update()) {
            gameAtlas = assetManager.get(AssetPaths.GAME_ATLAS, TextureAtlas.class);
            gameFont = assetManager.get(AssetPaths.GAME_FONT, BitmapFont.class);
            assetsLoaded = true;
            Gdx.app.log("Assets", "All assets loaded successfully");
            return true;
        }
        return false;
    }

    public boolean areAssetsLoaded() {
        return assetsLoaded;
    }

    public float getLoadingProgress() {
        return assetManager.getProgress();
    }

    @Override
    public void dispose() {
        assetManager.dispose();
    }
}

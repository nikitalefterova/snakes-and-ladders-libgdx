package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class AssetDescriptors {
    // Atlas
    public static final AssetDescriptor<TextureAtlas> GAME_ATLAS =
        new AssetDescriptor<>(AssetPaths.GAME_ATLAS, TextureAtlas.class);

    // Fonts
    public static final AssetDescriptor<BitmapFont> GAME_FONT =
        new AssetDescriptor<>(AssetPaths.GAME_FONT, BitmapFont.class);

    // Music
    public static final AssetDescriptor<Music> BACKGROUND_MUSIC =
        new AssetDescriptor<>(AssetPaths.BACKGROUND_MUSIC, Music.class);

    // Sounds
    public static final AssetDescriptor<Sound> DICE_ROLL_SOUND =
        new AssetDescriptor<>(AssetPaths.DICE_ROLL_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> MOVE_SOUND =
        new AssetDescriptor<>(AssetPaths.MOVE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> WIN_SOUND =
        new AssetDescriptor<>(AssetPaths.WIN_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> SNAKE_SOUND =
        new AssetDescriptor<>(AssetPaths.SNAKE_SOUND, Sound.class);
    public static final AssetDescriptor<Sound> LADDER_SOUND =
        new AssetDescriptor<>(AssetPaths.LADDER_SOUND, Sound.class);


    public static final AssetDescriptor<Skin> UI_SKIN =
        new AssetDescriptor<>(AssetPaths.UI_SKIN, Skin.class);

}

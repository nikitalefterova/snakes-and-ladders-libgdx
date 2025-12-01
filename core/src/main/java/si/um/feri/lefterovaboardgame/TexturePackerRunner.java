package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.tools.texturepacker.TexturePacker;

public class TexturePackerRunner {
    public static void main(String[] args) {
        TexturePacker.Settings settings = new TexturePacker.Settings();
        settings.maxWidth = 2048;
        settings.maxHeight = 2048;
        settings.paddingX = 2;
        settings.paddingY = 2;

        // Pack all images from 'images' folder into atlas
        TexturePacker.process(
            settings,
            "lwjgl3/src/main/resources/images",    // Input folder with your images
            "lwjgl3/src/main/resources/atlas",     // Output folder for atlas
            "game"                                  // Atlas name (will create game.atlas and game.png)
        );

        System.out.println("Texture atlas created successfully!");
        System.out.println("Location: lwjgl3/src/main/resources/atlas/game.atlas");
    }
}

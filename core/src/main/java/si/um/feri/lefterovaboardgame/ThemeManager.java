package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;

public class ThemeManager {

    private static ThemeManager instance;
    private GameManager gameManager;

    private ThemeManager() {
        gameManager = GameManager.getInstance();
    }

    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    public void loadTheme() {
        // GameManager se spravue ss vztrajnost
    }

    public String getCurrentTheme() {
        return gameManager.getTheme();
    }

    public void setTheme(String theme) {
        gameManager.setTheme(theme);
    }

    public void setCurrentTheme(String theme) {
        gameManager.setTheme(theme);
    }

    public Color getBackgroundColor() {
        return getCurrentTheme().equals("Dark") ?
            new Color(0.1f, 0.1f, 0.15f, 1) :
            new Color(0.95f, 0.95f, 0.98f, 1);
    }

    public Color getButtonColor() {
        return getCurrentTheme().equals("Dark") ?
            new Color(0.3f, 0.3f, 0.4f, 1) :
            new Color(0.7f, 0.7f, 0.8f, 1);
    }

    public Color getAccentColor() {
        return getCurrentTheme().equals("Dark") ?
            new Color(0.8f, 0.2f, 0.2f, 1) :
            new Color(0.2f, 0.5f, 0.8f, 1);
    }
}

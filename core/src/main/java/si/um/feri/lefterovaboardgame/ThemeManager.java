package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class ThemeManager {

    private static ThemeManager instance;
    private Preferences preferences;
    private String currentTheme;

    // Theme colors
    private Color backgroundColor;
    private Color textColor;
    private Color buttonColor;
    private Color accentColor;

    private ThemeManager() {
        preferences = Gdx.app.getPreferences("lefterova_board_game_settings");
        loadTheme();
    }

    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    public void loadTheme() {
        currentTheme = preferences.getString("theme", "Light");
        applyTheme(currentTheme);
    }


    private void applyTheme(String theme) {
        if (theme.equals("Dark")) {
            // Dark theme boe
            backgroundColor = new Color(0.1f, 0.1f, 0.15f, 1);
            textColor = Color.WHITE;
            buttonColor = new Color(0.3f, 0.3f, 0.4f, 1);
            accentColor = new Color(0.8f, 0.2f, 0.2f, 1);
        } else {
            // Light theme boe
            backgroundColor = new Color(0.95f, 0.95f, 0.98f, 1);
            textColor = new Color(0.1f, 0.1f, 0.15f, 1);
            buttonColor = new Color(0.7f, 0.7f, 0.8f, 1);
            accentColor = new Color(0.2f, 0.5f, 0.8f, 1);
        }
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public Color getTextColor() {
        return textColor;
    }

    public Color getButtonColor() {
        return buttonColor;
    }

    public Color getAccentColor() {
        return accentColor;
    }

    public String getCurrentTheme() {
        return currentTheme;
    }

    public void applyToLabel(Label label) {
        if (label != null) {
            label.setColor(textColor);
        }
    }

    public void updateSkinColors(Skin skin) {
        if (skin != null) {
            //aptejtiraj gi labeb stilovi
            Label.LabelStyle labelStyle = skin.get(Label.LabelStyle.class);
            if (labelStyle != null) {
                labelStyle.fontColor = textColor;
            }

            // apdejtiraj gi button stilovi
            com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle buttonStyle =
                skin.get(com.badlogic.gdx.scenes.scene2d.ui.TextButton.TextButtonStyle.class);
            if (buttonStyle != null) {
                buttonStyle.fontColor = textColor;
            }
        }
    }

    public void refreshAllScreens() {
        loadTheme();
    }

    public void setTheme(String theme) {
        currentTheme = theme;
        preferences.putString("theme", theme);
        preferences.flush();
        applyTheme(theme);

        Gdx.app.log("ThemeManager", "Theme set to: " + theme);
    }
}

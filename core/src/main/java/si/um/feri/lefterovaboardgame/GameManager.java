package si.um.feri.lefterovaboardgame;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import java.util.ArrayList;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;

public class GameManager {

    private static GameManager instance;
    private Preferences settingsPreferences;
    private FileHandle scoresFile;
    private Json json;

    // Settings keys
    private static final String THEME_KEY = "theme";
    private static final String GAME_SPEED_KEY = "game_speed";
    private static final String DEFAULT_THEME = "Light";
    private static final String DEFAULT_SPEED = "Normal";

    // File names
    private static final String SETTINGS_PREFS = "lefterova_board_game_settings";
    private static final String SCORES_FILE = "scores.json";

    // Score list
    private ArrayList<GameScore> scores;

    private GameManager() {
        json = new Json();
        json.setOutputType(JsonWriter.OutputType.json);

        // Loadni gi settings preferences
        settingsPreferences = Gdx.app.getPreferences(SETTINGS_PREFS);

        scoresFile = Gdx.files.local(SCORES_FILE);

        // Loadni gi postoecki scores
        loadScores();
    }

    public static GameManager getInstance() {
        if (instance == null) {
            instance = new GameManager();
        }
        return instance;
    }

    // SETTINGS METHODS  ( v preferences )

    public String getTheme() {
        return settingsPreferences.getString(THEME_KEY, DEFAULT_THEME);
    }

    public void setTheme(String theme) {
        settingsPreferences.putString(THEME_KEY, theme);
        settingsPreferences.flush();
    }

    public String getGameSpeed() {
        return settingsPreferences.getString(GAME_SPEED_KEY, DEFAULT_SPEED);
    }

    public void setGameSpeed(String gameSpeed) {
        settingsPreferences.putString(GAME_SPEED_KEY, gameSpeed);
        settingsPreferences.flush();
    }

    public float getGameSpeedMultiplier() {
        String speed = getGameSpeed();
        switch (speed) {
            case "Slow": return 2.0f;
            case "Fast": return 0.5f;
            default: return 1.0f;
        }
    }

    // SCORES METHODS ( v json)

    public static class GameScore {
        public String playerName;
        public int score;
        public String pawnColor;
        public String date;
        public int moves; //broj na moves da pobedi
        public int snakesEncountered;
        public int laddersEncountered;

        public GameScore() {
            // Default constructor za JSON deserializaciju
        }

        public GameScore(String playerName, int score, String pawnColor,
                         int moves, int snakesEncountered, int laddersEncountered) {
            this.playerName = playerName;
            this.score = score;
            this.pawnColor = pawnColor;
            this.moves = moves;
            this.snakesEncountered = snakesEncountered;
            this.laddersEncountered = laddersEncountered;

            //dnshanj datum
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
            this.date = sdf.format(new Date());
        }
    }

    private void loadScores() { //pretvara json u arraylist
        try {
            if (scoresFile.exists()) {
                String jsonText = scoresFile.readString();
                scores = json.fromJson(ArrayList.class, GameScore.class, jsonText);
            } else {
                scores = new ArrayList<>();
                // dodadi default scores ako file ne postoi
                addDefaultScores();
            }


            if (scores == null) {
                scores = new ArrayList<>();
            }

        } catch (Exception e) {
            Gdx.app.error("GameManager", "Error loading scores: " + e.getMessage());
            scores = new ArrayList<>();
            addDefaultScores();
        }
    }

    private void addDefaultScores() {
        scores.add(new GameScore("Dragon Slayer", 1250, "Red", 15, 2, 3));
        scores.add(new GameScore("Snake Charmer", 980, "Blue", 20, 1, 4));
        scores.add(new GameScore("Ladder Master", 875, "Green", 25, 3, 5));
        scores.add(new GameScore("Board Walker", 720, "Yellow", 30, 4, 2));
        scores.add(new GameScore("Dice Roller", 650, "Red", 35, 2, 3));
        scores.add(new GameScore("Pawn Mover", 580, "Blue", 40, 5, 1));
        saveScores();
    }

    private void saveScores() { //zapishue gi scores u json
        try {
            String jsonText = json.prettyPrint(scores);
            scoresFile.writeString(jsonText, false);
        } catch (Exception e) {
            Gdx.app.error("GameManager", "Error saving scores: " + e.getMessage());
        }
    }

    public void addScore(String playerName, int score, String pawnColor,
                         int moves, int snakesEncountered, int laddersEncountered) {
        GameScore newScore = new GameScore(playerName, score, pawnColor,
            moves, snakesEncountered, laddersEncountered);
        scores.add(newScore);

        // sortira gi scorovi po opagjacki redosled
        Collections.sort(scores, new Comparator<GameScore>() {
            @Override
            public int compare(GameScore s1, GameScore s2) {
                return Integer.compare(s2.score, s1.score); // opagjacki
            }
        });

        // zadrzi gi samo top 20 scores
        if (scores.size() > 20) {
            scores = new ArrayList<>(scores.subList(0, 20));
        }

        saveScores();
    }

    public ArrayList<GameScore> getScores() {
        return scores;
    }

    public ArrayList<GameScore> getTopScores(int count) {
        if (scores.size() <= count) {
            return new ArrayList<>(scores);
        }
        return new ArrayList<>(scores.subList(0, Math.min(count, scores.size())));
    }

    public void clearAllScores() {
        scores.clear();
        saveScores();
    }

    // GAME STATISTICS METHODS

    public void saveWin(String playerName, String pawnColor, int moves,
                        int snakesEncountered, int laddersEncountered) {
        int baseScore = 1000;
        int score = baseScore;

        // Bonus za pomalko moves
        if (moves < 20) score += 500;
        else if (moves < 30) score += 300;
        else if (moves < 40) score += 100;

        // Bonus za izbegnuvanje na snakes
        score += (5 - snakesEncountered) * 50;

        // Bonus za zgaznuvanje na ladders
        score += laddersEncountered * 75;

        // kazna za golem broj na potezi
        if (moves > 50) score -= 200;

        // minimum score
        score = Math.max(100, score);

        addScore(playerName, score, pawnColor, moves, snakesEncountered, laddersEncountered);

        Gdx.app.log("GameManager", "Saved win for " + playerName +
            ": Score=" + score + ", Moves=" + moves);
    }

    // UTILITY METHODS

    public void resetSettings() {
        settingsPreferences.clear();
        settingsPreferences.flush();
    }

    public void printAllScores() {
        Gdx.app.log("GameManager", "=== ALL SCORES ===");
        for (int i = 0; i < scores.size(); i++) {
            GameScore score = scores.get(i);
            Gdx.app.log("GameManager", (i+1) + ". " + score.playerName +
                " - " + score.score + " pts (" + score.date + ")");
        }
    }
}

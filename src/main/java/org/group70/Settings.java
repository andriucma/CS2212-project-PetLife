package org.group70;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

import com.google.gson.Gson;
import com.google.gson.JsonObject;

/**
 * @author Armin Hatamian
 * <p>
 *     This class represents the settings for PetLife where the
 *     player can adjust the volume of sounds in the game.
 * </p>
 */
public class Settings {

    public int volume;
    public boolean music;

    private static final Gson gson = new Gson();
    private static final String SETTINGS_FILE_PATH = "src\\main\\java\\org\\group70\\JsonFiles\\settings.json";

    /**
     * Default Constructor.
     */
    public Settings() {
        /**  The default setting values for Pet Life Game */
        this.volume = 70;
        this.music = true;
    }

    /**
     * This constructor is used instead if the user already had
     * their own settings set previously. Also includes error handling.
     * @param file The file storing the settings information.
     */
    public Settings(File file) {
        try (FileReader reader = new FileReader(file)) {
            JsonObject root = gson.fromJson(reader, JsonObject.class);
            JsonObject audio = root.getAsJsonObject("audioSettings");

            this.volume = audio.get("volume").getAsInt();
            this.music = audio.get("music").getAsBoolean();
        } catch (IOException | NullPointerException e) {
            new Settings();
        }
    }

    /**
     * Updates the user's settings as requested and stores them in a file.
     * @param volume The game's volume.
     * @param music If music is on or not.
     */
    public void updateSettings(int volume, boolean music) {
        this.volume = volume;
        this.music = music;
        saveToFile();
    }

    public boolean isMusicOn() {
        return music;
    }

    /**
     *  Helper method to write to the file.
     */
    private void saveToFile() {
        JsonObject audio = new JsonObject();
        audio.addProperty("volume", this.volume);
        audio.addProperty("music", this.music);

        JsonObject root = new JsonObject();
        root.add("audioSettings", audio);
        root.addProperty("lastSaved", LocalDateTime.now().toString());

        try (FileWriter writer = new FileWriter(SETTINGS_FILE_PATH)) {
            gson.toJson(root, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

package org.group70;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/**
 * @author Marcu Andriuca, Armin Hatamian, Ian Imrie This class acts as the
 * logic for parental controls in Pet Life.
 */
public class ParentalControls {

    public boolean playTimeRestrictionsEnabled;
    public String allowedPlayTime;
    public String parentPassword;
    public Statistics statistics;
    public String lastSaved;

    /**
     * Path to the JSON file
     */
    private static final String FILE_PATH = "src\\main\\java\\org\\group70\\JsonFiles\\parentalControls.json";
    private static final Gson gson = new Gson();

    public static class Statistics {

        @SerializedName("totalPlayTimeMinutes")
        public int totalMinutes;

        @SerializedName("averageSessionPlaytimeMinutes")
        public int averageMinutes;

        public int sessionCount;
    }

    /**
     * Static factory method to load ParentalControls from the JSON file. If the
     * file cannot be read, returns a new instance with default values.
     */
    public static ParentalControls loadInstance() {
        try (Reader reader = new FileReader(FILE_PATH)) {
            return gson.fromJson(reader, ParentalControls.class);
        } catch (IOException e) {
            /**
             * Initialize with default values if the file doesn't exist.
             */
            ParentalControls pc = new ParentalControls();
            pc.playTimeRestrictionsEnabled = false;
            pc.allowedPlayTime = "00:00-23:59";
            pc.parentPassword = "password";
            pc.statistics = new Statistics();
            pc.statistics.totalMinutes = 0;
            pc.statistics.averageMinutes = 0;
            pc.statistics.sessionCount = 0;
            pc.lastSaved = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            return pc;
        }
    }

    /**
     * Check if the given password is correct.
     */
    public boolean checkPassword(String input) {
        return input.equals(parentPassword);
    }

    /**
     * Change password.
     */
    public void changePassword(String newPassword) {
        this.parentPassword = newPassword;
        saveToFile();
    }

    /**
     * Reset playtime.
     */
    public void resetPlaytime() {
        statistics.totalMinutes = 0;
        statistics.averageMinutes = 0;
        statistics.sessionCount = 0;
        saveToFile();
    }

    /**
     * Update playtime minutes about the current session.
     */
    public static void updateSession(int sessionMinutes) {
        ParentalControls pc = loadInstance();
        pc.statistics.totalMinutes += sessionMinutes;
        pc.statistics.sessionCount++;
        pc.statistics.averageMinutes = pc.statistics.totalMinutes / pc.statistics.sessionCount;
        pc.lastSaved = LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        pc.saveToFile();
    }

    /**
     * Update session count
     */
    public static void updateSessionCount() {
        ParentalControls pc = loadInstance();
        pc.statistics.sessionCount++;
        pc.saveToFile();

    }

    /**
     * Stat displays
     */
    public void showStats() {
        System.out.println("Total Playtime: " + statistics.totalMinutes + " mins");
        System.out.println("Average Session: " + statistics.averageMinutes + " mins");
        System.out.println("Sessions Played: " + statistics.sessionCount);
    }

    /**
     * Revives the pet in the specified save slot. Loads the save file (e.g.
     * "save1.json"), converts the "pet" JSON object into a Pet instance, checks
     * if the pet's state is DEAD (only revives if so), then writes the updated
     * pet data back.
     *
     * @param saveSlot the save slot number (e.g. 1, 2, or 3)
     * @return true if the pet was revived; false otherwise.
     */
    public boolean revivePet(int saveSlot) {
        String filePath = "src\\main\\java\\org\\group70\\JsonFiles\\saves\\save" + saveSlot + ".json";
        try (Reader reader = new FileReader(filePath)) {
            JsonObject save = gson.fromJson(reader, JsonObject.class);
            JsonObject petJson = save.getAsJsonObject("pet");

            Pet pet = gson.fromJson(petJson, Pet.class);

            // Only revive if the pet is dead.
            if (pet.getState() != Pet.PetState.DEAD) {
                System.out.println("Pet in save slot " + saveSlot + " is not dead; cannot revive.");
                return false;
            }

            /**
             * Call the revivePet() method in Pet.java
             */
            pet.revivePet();

            JsonObject updatedPetJson = gson.toJsonTree(pet).getAsJsonObject();
            save.add("pet", updatedPetJson);

            try (Writer writer = new FileWriter(filePath)) {
                gson.toJson(save, writer);
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Saves this instance to the JSON file.
     */
    public void saveToFile() {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(this, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


package org.group70;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/**
 * @author Armin Hatamian
 * <p>
 *     This class acts as a manager for the different save files.
 * </p>
 */
public class SaveManager {
    private static final String SAVE_DIR = "src/main/java/org/group70/JsonFiles/saves/";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

     /**
     * Saves an existing save file.
     *
     * @param slot The save slot number (1, 2, or 3).
     * @param pet The current pet instance to save.
     * @param inventory The inventory associated with the pet.
     */
    public static void saveGame(int slot, Pet pet, Inventory inventory) {
        SaveData data = new SaveData();
        data.pet = pet;
        data.lastSaved = LocalDateTime.now().toString();

        /**  Inventory to simple map for serialization */
        for (Map.Entry<Item, Integer> entry : inventory.getItems().entrySet()) {
            data.itemCounts.put(entry.getKey().toString(), entry.getValue());
        }

        String filename = "save" + slot + ".json";
        File file = new File(SAVE_DIR + filename);
        file.getParentFile().mkdirs(); 

        try (FileWriter writer = new FileWriter(file)) {
            gson.toJson(data, writer);
        } catch (IOException e) {
            System.err.println("[Save Error] Unable to write to file: " + filename);
            e.printStackTrace();
        }
    }

     /**
     * Loads an existing save file.
     *
     * @param slot The save slot number (1, 2, or 3).
     * @return The loaded SaveData object, or null if the file does not exist or cannot be read.
     */
    public static SaveData loadGame(int slot) {
        String filename = "save" + slot + ".json";
        File file = new File(SAVE_DIR + filename);

        if (!file.exists()) {
            System.out.println("[Load Info] Save file does not exist. Returning null.");
            return null;
        }

        try (FileReader reader = new FileReader(file)) {
            SaveData data = gson.fromJson(reader, SaveData.class);

            if (data != null && data.pet != null) {
                Inventory inv = new Inventory();
                if (data.itemCounts != null) {
                    for (Map.Entry<String, Integer> entry : data.itemCounts.entrySet()) {
                        Item item = resolveItem(entry.getKey());
                        if (item != null) {
                            inv.addItem(item, entry.getValue());
                        }
                    }
                }
                data.pet.setInventory(inv); 
            }
            return data;
            
        } catch (IOException e) {
            System.err.println("[Load Error] Unable to read from file: " + filename);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Correctly categorizes items.
     *
     * @param key The string key representing an item.
     * @return The corresponding Item, or null if unknown.
     */
    private static Item resolveItem(String key) {
        return switch (key) {
            case "Food:Basic Food" -> new Food("Basic Food", 0, 20);
            case "Food:Premium Food" -> new Food("Premium Food", 3, 40);
            case "Food:Treat" -> new Food("Treat", 10, 10);
            case "Gift:Ball" -> new Gift("Ball", 15);
            case "Gift:Plush Toy" -> new Gift("Plush Toy", 25);
            case "Gift:Bell" -> new Gift("Bell", 20);
            default -> null;
        };
    }

    /**
     * Stores the essential information related to the game's save functionality.
     */
    public static class SaveData {
        public Pet pet;
        public Map<String, Integer> itemCounts = new HashMap<>();
        public String lastSaved;
    }

      /**
     * Save a new file being created.
     *
     * @param slot The save slot number (1, 2, or 3).
     * @param pet The newly created pet.
     * @param inventory The starting inventory for the pet.
     */
    public static void saveFromStart(int slot, Pet pet, Inventory inventory) {
        saveGame(slot, pet, inventory);
    }

     /**
     * Loads the game from a new file.
     *
     * @param slot The save slot number (1, 2, or 3).
     * @return The loaded SaveData object, or null if the file does not exist or cannot be read.
     */
    public static SaveData loadFromStart(int slot) {
        SaveData data = loadGame(slot);
        return data;
    }
}

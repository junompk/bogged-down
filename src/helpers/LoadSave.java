package helpers;
import ui.ItemInfo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 * This class manages the game file save, read, and write functions. At the moment, it is only verifying
 * that a file can be created and in the future will handle writing and loading specific values to the
 * save file with a configurable name.
 */

public class LoadSave {

    /**
     * Returns a boolean representing if a save file exists
     * @param filename - name of file to check for existence
     * @return - boolean with true representing a file exists, false otherwise
     */
    public static boolean SaveFileExists(String filename) {
        File saveFile = new File("resources/" + filename + ".txt");
        return saveFile.exists();
    }

    /**
     * This class writes to a game file using a 2D array of game data. Each entry has 2 values, a nmae and number
     * that are printed on one line. This will be simplified in the future likely to write one line with a name and value
     * and called multiple places elsewhere.
     * @param filename- file to be written to
     * @param gold - data to write to file
     */
    public static void WriteToFile(String filename, int gold, int experience, ItemInfo[] inventory) {
        File saveFile = new File("resources/" + filename + ".txt");

        if(saveFile.exists()) {
            try {
                PrintWriter pw = new PrintWriter(saveFile);
                pw.println("gold:" + gold);
                pw.println("experience:" + experience);
                for (int i = 0; i < inventory.length; i++) {
                    ItemInfo item = inventory[i];
                    if (item != null) {
                        pw.println("inventorySlot" + i + ":");
                        pw.println("itemName:" + item.getItemName());
                        pw.println("quality:" + item.getQuality());
                        pw.println("goldValue:" + item.getGoldValue());
                    }
                }
                pw.close();
            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * This function reads from a file and returns a list of lines read from the file.
     * @param file - file to be read
     * @return - returns a list of lines read from the file
     */
    static ArrayList<String> ReadFromFile(File file) {
        ArrayList<String> saveList = new ArrayList<>();
        try {
            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                saveList.add(sc.nextLine());
            }
            sc.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return saveList;
    }

    /**
     * This function gets a save data for the game from a file, and if none exists, it prints a warning to the user.
     * This is subject to change and has a few issues, such as hard coding the size of the array on line 65.
     * @param name - name of file to retrieve data from
     * @return - returns the game data by using ReadFromFile and utils
     */
    public static Object[] GetSaveFile(String name) {
        File saveFile = new File("resources/" + name + ".txt");

        if(saveFile.exists()) {
            // if file exists, return the data by using readfromfile and utils gameSaveData
            ArrayList<String> saveList = ReadFromFile(saveFile);
            int gold = 0;
            int level = 0;
            ItemInfo[] inventory = new ItemInfo[12];  // Assuming 12 slots in the inventory

            // Parse each line
            for (int i = 0; i < saveList.size(); i++) {
                String line = saveList.get(i);

                if (line.startsWith("gold:")) {
                    gold = Integer.parseInt(line.split(":")[1]);
                } else if (line.startsWith("experience:")) {
                    level = (Integer.parseInt(line.split(":")[1]));
                } else if (line.startsWith("inventorySlot")) {
                    // Get the slot index
                    int slotIndex = Integer.parseInt(line.split(":")[0].replaceAll("[\\D]", ""));
                    String itemName = "", quality = "";
                    int goldValue = 0;

                    // Read the next three lines for item details
                    for (int j = i + 1; j < i + 4; j++) {
                        line = saveList.get(j);
                        if (line.startsWith("itemName:")) {
                            itemName = line.split(":")[1];
                        } else if (line.startsWith("quality:")) {
                            quality = line.split(":")[1];
                        } else if (line.startsWith("goldValue:")) {
                            goldValue = Integer.parseInt(line.split(":")[1]);
                        }
                    }

                    // Construct the item and add it to the inventory
                    inventory[slotIndex] = new ItemInfo(itemName, quality, goldValue, 0,
                            null, null, null);

                    // Skip the next 3 lines since we've already read them
                    i += 3;
                }
            }

            // Return the parsed data
            return new Object[]{gold, level, inventory};
        }else {
            System.out.println("Save "+ name + " does not exist.");
            return null;
        }

    }

    /**
     * This function creates a new save file for the game with a given name. If a file of the same name already
     * exists, it prints a warning to the user.
     * @param saveName - name of file to create
     */
    public static void CreateGameSave(String saveName) {
        File saveFile = new File("resources/" + saveName + ".txt");

        if (saveFile.exists()) {
            System.out.println("Save file " + saveName + " already exists.");
        }
        else {
            try {
                saveFile.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            WriteToFile(saveName, 0, 0, new ItemInfo[12]);
        }
    }

    /**
     * Deletes a save file based on its name.
     * @param filename - the name of the file to delete (without extension)
     * @return - true if the file was successfully deleted, false otherwise
     */
    public static boolean deleteSaveFile(String filename) {
        File saveFile = new File("resources/" + filename + ".txt");

        if (saveFile.exists()) {
            return saveFile.delete();  // Deletes the file and returns true if successful
        } else {
            return false;  // Returns false if the file does not exist
        }
    }
}

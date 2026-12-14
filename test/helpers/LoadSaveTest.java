package helpers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ui.ItemInfo;

import java.io.File;
import java.io.PrintWriter;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for LoadSave.
 */
public class LoadSaveTest {

    private String testFilename;
    private String invalidFilename;

    @BeforeEach
    public void setUp() {
        testFilename = "test_save";
        invalidFilename = "invalid_save";
    }

    @Test
    public void testSaveFileExists_FileExists() {
        // Creating a save file
        LoadSave.CreateGameSave(testFilename);

        // Verifying that the save file exists
        assertTrue(LoadSave.SaveFileExists(testFilename), "Save file should exist after creation");
    }

    @Test
    public void testSaveFileExists_FileDoesNotExist() {
        // Verifying that a non-existent save file does not exist
        assertFalse(LoadSave.SaveFileExists(invalidFilename), "Save file should not exist if it was never created");
    }

    @Test
    public void testCreateGameSave_NewSaveFile() {
        // Verifying that the save file does not exist initially
        assertFalse(LoadSave.SaveFileExists(testFilename), "Save file should not exist initially");

        // Creating a new game save
        LoadSave.CreateGameSave(testFilename);

        // Verifying that the save file was created
        assertTrue(LoadSave.SaveFileExists(testFilename), "Save file should be created");
    }

    @Test
    public void testCreateGameSave_FileAlreadyExists() {
        // Creating the save file
        LoadSave.CreateGameSave(testFilename);

        // Attempting to create the same save file again
        LoadSave.CreateGameSave(testFilename);

        // Verifying that no new file is created (file already exists)
        assertTrue(LoadSave.SaveFileExists(testFilename), "Save file should already exist");
    }

    @Test
    public void testDeleteSaveFile_FileExists() {
        // Creating the save file
        LoadSave.CreateGameSave(testFilename);

        // Verifying that the save file exists before deletion
        assertTrue(LoadSave.SaveFileExists(testFilename), "Save file should exist before deletion");

        // Deleting the save file
        boolean result = LoadSave.deleteSaveFile(testFilename);

        // Verifying that the save file was deleted
        assertTrue(result, "Save file should be deleted successfully");
        assertFalse(LoadSave.SaveFileExists(testFilename), "Save file should not exist after deletion");
    }

    @Test
    public void testDeleteSaveFile_FileDoesNotExist() {
        // Verifying that attempting to delete a non-existent file returns false
        boolean result = LoadSave.deleteSaveFile(invalidFilename);

        assertFalse(result, "Delete operation should return false if the file does not exist");
    }

    @Test
    public void testWriteToFileAndGetSaveFile() {
        // Creating an array of ItemInfo for inventory slots
        ItemInfo[] inventory = new ItemInfo[12];
        inventory[0] = new ItemInfo("Sword", "Common", 10, 0, null, null, null);
        inventory[1] = new ItemInfo("Shield", "Rare", 25, 0, null, null, null);

        // Writing to file
        LoadSave.WriteToFile(testFilename, 100, 5, inventory);

        // Retrieving data from the save file
        Object[] savedData = LoadSave.GetSaveFile(testFilename);

        // Verifying the loaded data
        assertNotNull(savedData, "Save file data should not be null");
        assertEquals(100, savedData[0], "Gold should match the saved value");
        assertEquals(5, savedData[1], "Experience should match the saved value");
        assertNotNull(savedData[2], "Inventory should not be null");
        ItemInfo[] loadedInventory = (ItemInfo[]) savedData[2];

        // Verifying that inventory items were loaded correctly
        assertEquals("Sword", loadedInventory[0].getItemName(), "First item should be a Sword");
        assertEquals("Rare", loadedInventory[1].getQuality(), "Second item should have Rare quality");
    }

    @Test
    public void testReadFromFile() {
        // Create a file with some test data
        File file = new File("resources/test_read.txt");
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.println("gold:100");
            pw.println("experience:10");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Reading from the file
        var lines = LoadSave.ReadFromFile(file);

        // Verifying that the content was read correctly
        assertEquals(2, lines.size(), "File should contain 2 lines");
        assertTrue(lines.get(0).startsWith("gold:"), "First line should start with 'gold:'");
        assertTrue(lines.get(1).startsWith("experience:"), "Second line should start with 'experience:'");

        file.delete();
    }
}

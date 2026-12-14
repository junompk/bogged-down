package scenes;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import ui.ItemInfo;
import main.Game;

public class InventoryTest {

    private Game mockGame;
    private Inventory inventory;

    @Before
    public void setUp() {
        mockGame = new Game(); // Mock or instantiate the Game object
        inventory = new Inventory(mockGame); // Initialize inventory with the mock game
    }

    @Test
    public void testInventoryInitialization() {
        assertNotNull(inventory); // Ensure inventory is created successfully
    }

    @Test
    public void testAddItemToInventory() {
        ItemInfo newItem = new ItemInfo("Sword", "High", 100, 5, null, null, null);
        inventory.addToInventory(newItem);

        ItemInfo[] inventorySlots = inventory.getInventorySlots();
        assertEquals(newItem, inventorySlots[0]); // Item should be added to the first slot
    }

    @Test
    public void testLoadInventoryFromSave() {
        ItemInfo[] savedItems = new ItemInfo[12];
        savedItems[0] = new ItemInfo("Shield", "Medium", 150, 3, null, null, null);

        inventory.loadInventoryFromSave(savedItems);

        ItemInfo[] inventorySlots = inventory.getInventorySlots();
        assertEquals(savedItems[0], inventorySlots[0]); // Item should be loaded into the first slot
    }

    @Test
    public void testRemoveItemFromInventory() {
        ItemInfo newItem = new ItemInfo("Potion", "Low", 50, 1, null, null, null);
        inventory.addToInventory(newItem);

        inventory.removeFromInventory(0);

        ItemInfo[] inventorySlots = inventory.getInventorySlots();
        assertNull(inventorySlots[0]); // The slot should be empty after removal
    }

    @Test
    public void testIsInventoryFull() {
        ItemInfo[] fullInventory = new ItemInfo[12];
        for (int i = 0; i < fullInventory.length; i++) {
            fullInventory[i] = new ItemInfo("Item" + i, "Low", 50, 1, null, null, null);
        }
        inventory.loadInventoryFromSave(fullInventory);

        assertTrue(inventory.isInventoryFull()); // Inventory should be full
    }

    @Test
    public void testRemoveLastItemFromInventory() {
        ItemInfo item1 = new ItemInfo("Sword", "High", 100, 5, null, null, null);
        ItemInfo item2 = new ItemInfo("Shield", "Medium", 150, 3, null, null, null);

        inventory.addToInventory(item1);
        inventory.addToInventory(item2);

        int removedItemGold = inventory.removeLastItemFromInventory();

        assertEquals(150, removedItemGold); // The gold value of the last item should be 150
    }
}

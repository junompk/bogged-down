package ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.io.File;

class ItemInfoTest {

    private ItemInfo itemInfo;
    private BufferedImage qualityImage;
    private BufferedImage inventoryImage;
    private BufferedImage hoverImage;

    @BeforeEach
    void setUp() throws IOException {
        // Mocking images for testing
        qualityImage = ImageIO.read(new File("src/test/resources/qualityImage.png"));
        inventoryImage = ImageIO.read(new File("src/test/resources/inventoryImage.png"));
        hoverImage = ImageIO.read(new File("src/test/resources/hoverImage.png"));

        // Create an ItemInfo object for testing
        itemInfo = new ItemInfo("Test Sword", "Legendary", 1000, 500, qualityImage, inventoryImage, hoverImage);
    }

    @Test
    void testGetItemName() {
        assertEquals("Test Sword", itemInfo.getItemName(), "Item name should match the given name.");
    }

    @Test
    void testGetQuality() {
        assertEquals("Legendary", itemInfo.getQuality(), "Item quality should match the given quality.");
    }

    @Test
    void testGetGoldValue() {
        assertEquals(1000, itemInfo.getGoldValue(), "Item gold value should match the given gold value.");
    }

    @Test
    void testGetExperienceGranted() {
        assertEquals(500, itemInfo.getExperienceGranted(), "Item experience granted should match the given value.");
    }

    @Test
    void testGetQualityImage() {
        assertNotNull(itemInfo.getQualityImage(), "Quality image should not be null.");
        assertEquals(qualityImage, itemInfo.getQualityImage(), "Quality image should match the one set during initialization.");
    }

    @Test
    void testGetInventoryImage() {
        assertNotNull(itemInfo.getInventoryImage(), "Inventory image should not be null.");
        assertEquals(inventoryImage, itemInfo.getInventoryImage(), "Inventory image should match the one set during initialization.");
    }

    @Test
    void testGetHoverImage() {
        assertNotNull(itemInfo.getHoverImage(), "Hover image should not be null.");
        assertEquals(hoverImage, itemInfo.getHoverImage(), "Hover image should match the one set during initialization.");
    }
}

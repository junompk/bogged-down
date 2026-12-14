package ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QualityHandlerTest {

    private QualityHandler qualityHandler;

    @BeforeEach
    void setUp() {
        qualityHandler = new QualityHandler("sword");
    }

    @Test
    void testCalculateQualityLevel_Broken() {
        ItemInfo itemInfo = qualityHandler.calculateQualityLevel(69.9);
        assertNotNull(itemInfo, "ItemInfo should not be null");
        assertEquals("sword", itemInfo.getItemName(), "Item name should be 'sword'");
        assertEquals("broken", itemInfo.getQuality(), "Quality should be 'broken'");
        assertEquals(5, itemInfo.getGoldValue(), "Gold value should be 5");
        assertEquals(0, itemInfo.getExperienceGranted(), "Experience granted should be 0");
    }

    @Test
    void testCalculateQualityLevel_Blunt() {
        ItemInfo itemInfo = qualityHandler.calculateQualityLevel(75.0);
        assertNotNull(itemInfo, "ItemInfo should not be null");
        assertEquals("blunt", itemInfo.getQuality(), "Quality should be 'blunt'");
        assertEquals(30, itemInfo.getGoldValue(), "Gold value should be 30");
        assertEquals(5, itemInfo.getExperienceGranted(), "Experience granted should be 5");
    }

    @Test
    void testCalculateQualityLevel_Sharp() {
        ItemInfo itemInfo = qualityHandler.calculateQualityLevel(85.0);
        assertNotNull(itemInfo, "ItemInfo should not be null");
        assertEquals("sharp", itemInfo.getQuality(), "Quality should be 'sharp'");
        assertEquals(125, itemInfo.getGoldValue(), "Gold value should be 125");
        assertEquals(30, itemInfo.getExperienceGranted(), "Experience granted should be 30");
    }

    @Test
    void testCalculateQualityLevel_Lethal() {
        ItemInfo itemInfo = qualityHandler.calculateQualityLevel(99.9);
        assertNotNull(itemInfo, "ItemInfo should not be null");
        assertEquals("lethal", itemInfo.getQuality(), "Quality should be 'lethal'");
        assertEquals(300, itemInfo.getGoldValue(), "Gold value should be 300");
        assertEquals(50, itemInfo.getExperienceGranted(), "Experience granted should be 50");
    }

    @Test
    void testCalculateQualityLevel_AccuracyBelowThreshold() {
        ItemInfo itemInfo = qualityHandler.calculateQualityLevel(0);
        assertNotNull(itemInfo, "ItemInfo should not be null");
        assertEquals("broken", itemInfo.getQuality(), "Quality should be 'broken'");
        assertEquals(5, itemInfo.getGoldValue(), "Gold value should be 5");
        assertEquals(0, itemInfo.getExperienceGranted(), "Experience granted should be 0");
    }
}

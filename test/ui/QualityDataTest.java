package ui;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QualityDataTest {

    private QualityData qualityData;

    @BeforeEach
    void setUp() {
        qualityData = new QualityData("Sword", "Sharp", 125, 30, "/images/quality_sword", "/images/inv_sword", "/images/hover_sword");
    }

    @Test
    void testQualityDataInitialization() {
        assertNotNull(qualityData, "QualityData object should be initialized.");
        assertEquals("Sword", qualityData.name, "Name should be 'Sword'");
        assertEquals("Sharp", qualityData.quality, "Quality should be 'Sharp'");
        assertEquals(125, qualityData.goldValue, "Gold value should be 125");
        assertEquals(30, qualityData.experienceGranted, "Experience granted should be 30");
        assertNotNull(qualityData.qualityImage, "Quality image should not be null.");
        assertNotNull(qualityData.invImage, "Inventory image should not be null.");
        assertNotNull(qualityData.hoverImage, "Hover image should not be null.");
    }
}

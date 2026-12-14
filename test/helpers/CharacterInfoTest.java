package helpers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CharacterInfoTest {

    private CharacterInfo characterInfo;


    @BeforeEach
    public void setUp() {
        characterInfo = new CharacterInfo();
    }

    @Test
    public void testInitialValues() {
        assertEquals(0, characterInfo.getGold(), "Initial gold should be 0");
        assertEquals(0, characterInfo.getExperience(), "Initial experience should be 0");
    }

    @Test
    public void testSetAndGetGold() {
        characterInfo.setGold(100);
        assertEquals(100, characterInfo.getGold(), "Gold should be set to 100");

        characterInfo.addGold(50);
        assertEquals(150, characterInfo.getGold(), "Gold should be 150 after adding 50");
    }

    @Test
    public void testSetAndGetExperience() {
        characterInfo.setExperience(200);
        assertEquals(200, characterInfo.getExperience(), "Experience should be set to 200");

        characterInfo.addExperience(100);
        assertEquals(300, characterInfo.getExperience(), "Experience should be 300 after adding 100");
    }

    @Test
    public void testAddGold() {
        characterInfo.addGold(50);
        assertEquals(50, characterInfo.getGold(), "Gold should be 50 after adding 50");

        characterInfo.addGold(30);
        assertEquals(80, characterInfo.getGold(), "Gold should be 80 after adding 30");
    }

    @Test
    public void testAddExperience() {
        characterInfo.addExperience(150);
        assertEquals(150, characterInfo.getExperience(), "Experience should be 150 after adding 150");

        characterInfo.addExperience(200);
        assertEquals(350, characterInfo.getExperience(), "Experience should be 350 after adding 200");
    }
}

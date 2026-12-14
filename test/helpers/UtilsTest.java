package helpers;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class UtilsTest {
    /**
     * Test the utils functionality
     */

    @Test
    void testGameSaveDataBasic() {
        // Using the util method, create a new array and verify the expected 2D array result
        ArrayList<String> list = new ArrayList<>();
        list.add("testa");
        list.add("testb");
        list.add("testc");
        list.add("testd");

        // Expected output: 2x2 grid
        String[][] expected = {
                {"testa", "testb"},
                {"testc", "testd"}
        };

        String[][] result = Utils.GameSaveData(list, 2, 2);
        assertArrayEquals(expected, result, "The 2x2 grid should match the expected output.");
    }

    @Test
    void testGameSaveDataEmptyList() {
        // Test that 2D array is not created when the initial list is empty
        ArrayList<String> list = new ArrayList<>();

        // Expected output: 0x0 grid
        String[][] result = Utils.GameSaveData(list, 0, 0);
        assertNotNull(result, "The result should not be null even if dimensions are 0x0.");
        assertEquals(0, result.length, "The 2D array should have 0 rows for an empty input list.");
    }

    @Test
    void testGameSaveDataMismatchedListAndDimensions() {
        // Test that a failure occurs when the arrays are mismatched
        // TODO: Improve upon in the future
        ArrayList<String> list = new ArrayList<>();
        list.add("testa");
        list.add("testb");
        list.add("testc");  // Only 3 elements, but expecting a 2x2 array (4 elements)

        // Expect an IndexOutOfBoundsException due to insufficient elements in list
        Exception exception = assertThrows(IndexOutOfBoundsException.class, () -> {
            Utils.GameSaveData(list, 2, 2);
        });
        assertEquals("Index 3 out of bounds for length 3", exception.getMessage());
    }

    @Test
    void testGameSaveDataOneRowMultipleColumns() {
        // Test a 2D array is created even when only 1 element in the y direction
        ArrayList<String> list = new ArrayList<>();
        list.add("x");
        list.add("y");
        list.add("z");

        // Expected output: 1x3 grid
        String[][] expected = {
                {"x", "y", "z"}
        };

        String[][] result = Utils.GameSaveData(list, 1, 3);
        assertArrayEquals(expected, result, "The 1x3 grid should match the expected output.");
    }

    @Test
    void testGameSaveDataOneColumnMultipleRows() {
        // Test that a 2D array is created when only 1 element in the x direction
        ArrayList<String> list = new ArrayList<>();
        list.add("alpha");
        list.add("beta");
        list.add("gamma");

        // Expected output: 3x1 grid
        String[][] expected = {
                {"alpha"},
                {"beta"},
                {"gamma"}
        };

        String[][] result = Utils.GameSaveData(list, 3, 1);
        assertArrayEquals(expected, result, "The 3x1 grid should match the expected output.");
    }
}

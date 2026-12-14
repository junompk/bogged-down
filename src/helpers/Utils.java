package helpers;
import java.util.ArrayList;

public class Utils {
    /**
     * This complex function takes in data from getSaveFile in LoadSave and returns an array of data for the game to
     * reference. This function will be used in the future to populate the players inventory with initial values.
     * @param list - List of data retrieved from a file read action
     * @param ySize - size of the array to create in the y direction
     * @param xSize - size of the array to create in the x direction
     * @return - data to be used to populate initial game values
     */
    public static String[][] GameSaveData(ArrayList<String> list, int ySize, int xSize) {
        String[][] newArr = new String[ySize][xSize];

        for (int j = 0; j < newArr.length; j++) {
            for (int i = 0; i < newArr[j].length; i++) {
                int index = j * xSize + i;
                newArr[j][i] = list.get(index);
            }
        }
        return newArr;
    }
}

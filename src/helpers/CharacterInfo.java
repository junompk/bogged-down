package helpers;

/**
 * This class represents the info for a given save, this data can be retrieved
 * and written to the save file. The save file has a total gold value and total
 * experience accumulated through play.
 */
public class CharacterInfo {
    private int gold;
    private int experience;

    /**
     * Initialize the character info to 0 on init
     */
    public CharacterInfo() {
        this.gold = 0;
        this.experience = 0;
    }

    /**
     * Get the total gold of the save
     * @return - gold integer
     */
    public int getGold() {
        return gold;
    }

    /**
     * Assign the total gold of the save
     * @param gold - gold integer
     */
    public void setGold(int gold) {
        this.gold = gold;
    }

    /**
     * Add gold to the total amount (such as when selling)
     * @param amount - amount to add
     */
    public void addGold(int amount) {
        this.gold += amount;
    }

    /**
     * Get the total experience accumulated through play
     * @return - integer representing experience
     */
    public int getExperience() {
        return experience;
    }

    /**
     * Set the experience level (such as when loading a save)
     * @param experience - integer of experience
     */
    public void setExperience(int experience) {
        this.experience = experience;
    }

    /**
     * Add to the total experience accumulated (such as when the minigame is complete)
     * @param amount - amount of experience to add
     */
    public void addExperience(int amount) {
        this.experience += amount;
    }
}

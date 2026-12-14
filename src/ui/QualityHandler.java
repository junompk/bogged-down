package ui;

public class QualityHandler {

    private static final QualityData[] QUALITY_DATA = {
            new QualityData("sword","broken", 5, 0,"/quality_broken", "/inventory_slots/broken_sword", "/inventory_hover/hover_broken_sword"),
            new QualityData("sword","blunt", 30, 5, "/quality_blunt", "/inventory_slots/blunt_sword", "/inventory_hover/hover_blunt_sword"),
            new QualityData("sword","dull", 50, 10,"/quality_dull", "/inventory_slots/dull_sword", "/inventory_hover/hover_dull_sword"),
            new QualityData("sword","sharp", 125, 30,"/quality_sharp", "/inventory_slots/sharp_sword", "/inventory_hover/hover_sharp_sword"),
            new QualityData("sword","lethal", 300, 50,"/quality_lethal", "/inventory_slots/lethal_sword", "/inventory_hover/hover_lethal_sword")
    };
    String itemType;

    public QualityHandler(String itemType) {
        this.itemType = itemType; // Configurable in the future
    }

    // Calculate quality level based on accuracy
    public ItemInfo calculateQualityLevel(double accuracy) {
        int index = getQualityIndex(accuracy); // Find the appropriate index based on accuracy
        QualityData qualityData = QUALITY_DATA[index];

        return new ItemInfo(itemType, qualityData.quality, qualityData.goldValue, qualityData.experienceGranted,
                qualityData.qualityImage, qualityData.invImage, qualityData.hoverImage);
    }

    private int getQualityIndex(double accuracy) {
        if (accuracy >= 99) {
            return 4; // Lethal
        } else if (accuracy >= 90) {
            return 3; // Sharp
        } else if (accuracy >= 80) {
            return 2; // Dull
        } else if (accuracy >= 70) {
            return 1; // Blunt
        } else {
            return 0; // Broken
        }
    }
}

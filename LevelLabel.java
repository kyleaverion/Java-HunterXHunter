import greenfoot.*;

/**
 * LevelLabel - Displays the current level category, number, and progress
 */
public class LevelLabel extends Actor
{
    private String category;
    private int levelNumber;
    private int treasuresCollected;
    private int totalTreasures;
    private boolean hasKey;
    
    public LevelLabel(String category, int levelNumber, int treasuresCollected, int totalTreasures, boolean hasKey)
    {
        this.category = category;
        this.levelNumber = levelNumber;
        this.treasuresCollected = treasuresCollected;
        this.totalTreasures = totalTreasures;
        this.hasKey = hasKey;
        updateImage();
    }
    
    public void update(String category, int levelNumber, int treasuresCollected, int totalTreasures, boolean hasKey)
    {
        this.category = category;
        this.levelNumber = levelNumber;
        this.treasuresCollected = treasuresCollected;
        this.totalTreasures = totalTreasures;
        this.hasKey = hasKey;
        updateImage();
    }
    
    private void updateImage()
    {
        GreenfootImage img = new GreenfootImage(400, 50);
        img.setColor(new Color(0, 0, 0, 0)); // Transparent background
        img.fill();
        
        // Draw level info
        img.setColor(Color.WHITE);
        img.setFont(new Font("Arial", true, false, 18));
        String levelText = category + " - Level " + levelNumber;
        img.drawString(levelText, 10, 20);
        
        // Draw progress
        img.setFont(new Font("Arial", false, false, 16));
        String progressText = "Treasures: " + treasuresCollected + "/" + totalTreasures;
        img.drawString(progressText, 10, 40);
        
        // Draw key status
        if (hasKey) {
            img.setColor(Color.GREEN);
            img.drawString("Key: ✓", 200, 40);
        } else {
            img.setColor(Color.RED);
            img.drawString("Key: ✗", 200, 40);
        }
        
        setImage(img);
    }
}

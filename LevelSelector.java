import greenfoot.*;

/**
 * LevelSelector - Screen for selecting difficulty category and level
 */
public class LevelSelector extends World
{
    private String[] categories = {"EASY", "MEDIUM", "HARD", "EXPERT"};
    private int selectedCategory = 0;
    private int selectedLevel = 0;
    
    public LevelSelector()
    {    
        super(600, 400, 1);
        updateDisplay();
    }
    
    private void updateDisplay()
    {
        // Set background image
        GreenfootImage bg = new GreenfootImage("LevelSelector.png");
        bg.scale(getWidth(), getHeight());
        
        // Draw all categories
        for (int i = 0; i < categories.length; i++)
        {
            if (i == selectedCategory)
            {
                bg.setColor(Color.GREEN);
                bg.setFont(new Font("Arial", true, false, 24));
            }
            else
            {
                bg.setColor(Color.LIGHT_GRAY);
                bg.setFont(new Font("Arial", false, false, 20));
            }
            bg.drawString(categories[i], 80 + i * 120, 160);
        }
        
        // Draw level numbers
        for (int i = 0; i < 4; i++)
        {
            if (i == selectedLevel)
            {
                bg.setColor(Color.GREEN);
                bg.setFont(new Font("Arial", true, false, 32));
            }
            else
            {
                bg.setColor(Color.LIGHT_GRAY);
                bg.setFont(new Font("Arial", false, false, 24));
            }
            bg.drawString(String.valueOf(i + 1), 140 + i * 100, 270);
        }
        
        setBackground(bg);
    }
    
    public void act()
    {
        String key = Greenfoot.getKey();
        if (key != null)
        {
            if (key.equals("left"))
            {
                selectedCategory = (selectedCategory - 1 + categories.length) % categories.length;
                updateDisplay();
            }
            else if (key.equals("right"))
            {
                selectedCategory = (selectedCategory + 1) % categories.length;
                updateDisplay();
            }
            else if (key.equals("up"))
            {
                selectedLevel = (selectedLevel - 1 + 4) % 4;
                updateDisplay();
            }
            else if (key.equals("down"))
            {
                selectedLevel = (selectedLevel + 1) % 4;
                updateDisplay();
            }
            else if (key.equals("enter"))
            {
                Greenfoot.setWorld(new MyWorld(selectedCategory, selectedLevel));
            }
        }
    }
}

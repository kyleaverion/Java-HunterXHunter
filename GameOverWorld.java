import greenfoot.*;

/**
 * GameOverWorld - Shows game over screen with retry and main menu options
 */
public class GameOverWorld extends World
{
    private int finalScore;
    private int category;
    private int level;
    private boolean retrySelected = true;
    
    public GameOverWorld(int score, int category, int level)
    {    
        super(600, 400, 1);
        this.finalScore = score;
        this.category = category;
        this.level = level;
        updateDisplay();
    }
    
    private void updateDisplay()
    {
        // Set background image
        GreenfootImage bg = new GreenfootImage("GameOverWorld.png");
        bg.scale(getWidth(), getHeight());
        
        // Retry option
        if (retrySelected) {
            bg.setColor(Color.GREEN);
            bg.setFont(new Font("Arial", true, false, 28));
        } else {
            bg.setColor(Color.LIGHT_GRAY);
            bg.setFont(new Font("Arial", false, false, 24));
        }
        bg.drawString("RETRY LEVEL", 210, 270);
        
        // Main Menu option
        if (!retrySelected) {
            bg.setColor(Color.GREEN);
            bg.setFont(new Font("Arial", true, false, 28));
        } else {
            bg.setColor(Color.LIGHT_GRAY);
            bg.setFont(new Font("Arial", false, false, 24));
        }
        bg.drawString("MAIN MENU", 220, 310);
        
        setBackground(bg);
    }
    
    public void act()
    {
        String key = Greenfoot.getKey();
        if (key != null)
        {
            if (key.equals("up") || key.equals("down"))
            {
                retrySelected = !retrySelected;
                updateDisplay();
            }
            else if (key.equals("enter"))
            {
                if (retrySelected)
                {
                    // Retry the same level
                    Greenfoot.setWorld(new MyWorld(category, level));
                }
                else
                {
                    // Go to main menu
                    Greenfoot.setWorld(new MainMenu());
                }
            }
        }
    }
}

import greenfoot.*;

/**
 * VictoryWorld - Congratulations screen when all 16 levels are completed
 */
public class VictoryWorld extends World
{
    private int finalScore;
    
    public VictoryWorld(int score)
    {    
        super(600, 400, 1);
        this.finalScore = score;
        prepare();
    }
    
    private void prepare()
    {
        // Set background image
        GreenfootImage bg = new GreenfootImage("VictoryWorld.png");
        bg.scale(getWidth(), getHeight());
        
        setBackground(bg);
    }
    
    public void act()
    {
        String key = Greenfoot.getKey();
        if (key != null)
        {
            if (key.equals("enter"))
            {
                Greenfoot.setWorld(new MainMenu());
            }
            else if (key.equals("space"))
            {
                Greenfoot.setWorld(new LevelSelector());
            }
        }
    }
}

import greenfoot.*;

/**
 * MainMenu - The initial screen where players can start the game
 */
public class MainMenu extends World
{
    public MainMenu()
    {    
        super(600, 400, 1);
        prepare();
    }
    
    private void prepare()
    {
        // Set background image
        GreenfootImage bg = new GreenfootImage("MainMenu.png");
        bg.scale(getWidth(), getHeight());
        
        setBackground(bg);
    }
    
    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            Greenfoot.setWorld(new LevelSelector());
        }
    }
}

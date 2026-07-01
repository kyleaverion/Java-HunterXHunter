import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Door is a barrier that requires the Hunter to have a Key to pass through.
 */
public class Door extends Actor
{
    public Door()
    {
        setImage("door.png"); 
        GreenfootImage image = getImage();
        
        if (image != null) {
            if (image.getWidth() > 1) { 
                image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
                setImage(image);
                return;
            }
        } else {
        GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
        
        fallback.setColor(greenfoot.Color.RED); 
        fallback.fillRect(0, 0, MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
        setImage(fallback);
        }
    }
}


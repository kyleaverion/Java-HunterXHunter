import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Treasure is a collectible item that increases the player's score.
 */
public class Treasure extends Actor
{
    public Treasure()
    {
        setImage("treasure.png"); 
        GreenfootImage image = getImage();
        
        if (image != null) {
            if (image.getWidth() > 1) { 
                image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
                setImage(image);
                return;
            }
        } else {
            GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            fallback.setColor(Color.BLUE);
            fallback.fillOval(5, 5, MyWorld.CELL_SIZE - 10, MyWorld.CELL_SIZE - 10);
            setImage(fallback);
        }
    }
}



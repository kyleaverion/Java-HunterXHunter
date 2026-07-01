import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Wall is a static barrier that blocks movement.
 */
public class Wall extends Actor
{
    public Wall()
    {
        setImage("wall.png"); 
        GreenfootImage image = getImage();
        
        if (image != null) {
            if (image.getWidth() > 1) { 
                image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
                setImage(image);
                return;
            }
        } else {
            GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            fallback.setColor(new Color(139, 69, 19)); // Brown
            fallback.fillRect(0, 0, MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            setImage(fallback);
        }
    }
}



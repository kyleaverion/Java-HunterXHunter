import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Key is a collectible item that allows the Hunter to open a Door.
 */
public class Key extends Actor
{
    public Key()
    {
        setImage("key.png"); 
        GreenfootImage image = getImage();
        
        if (image != null) {
            if (image.getWidth() > 1) { 
                image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
                setImage(image);
                return;
            }
        } else {
            GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            fallback.setColor(Color.YELLOW);
            fallback.fillRect(MyWorld.CELL_SIZE / 4, MyWorld.CELL_SIZE / 2 - 2, MyWorld.CELL_SIZE / 2, 4);
            fallback.fillRect(MyWorld.CELL_SIZE / 2 - 2, MyWorld.CELL_SIZE / 4, 4, MyWorld.CELL_SIZE / 2);
            setImage(fallback);
        }
    }
}



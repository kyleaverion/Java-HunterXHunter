import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Enemy is a dynamic obstacle that moves back and forth.
 * The Hunter loses a life upon collision.
 */
public class Enemy extends Actor
{
    private int dx = 1; // horizontal direction
    private int dy = 0; // vertical direction
    private int moveDelay = 0;
    private static final int MOVE_SPEED = 15; // Delay between moves
    private int directionChangeCounter = 0;
    private static final int CHANGE_DIRECTION_INTERVAL = 20; // Change direction every 20 moves
    
    public Enemy()
    {
        setImage("enemy.png"); 

        GreenfootImage image = getImage();
        
        if (image != null) {
            image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            setImage(image);
        } else {
        GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
        fallback.setColor(Color.MAGENTA);
        int[] xPoints = {0, MyWorld.CELL_SIZE / 2, MyWorld.CELL_SIZE};
        int[] yPoints = {MyWorld.CELL_SIZE, 0, MyWorld.CELL_SIZE};
        fallback.fillPolygon(xPoints, yPoints, 3);
        setImage(fallback);
        }
    }
    
    /**
     * The act method moves the enemy and checks for walls to turn around.
     */
    public void act()
    {
        if (moveDelay <= 0) {
            moveEnemy();
            moveDelay = MOVE_SPEED;
        } else {
            moveDelay--;
        }
    }
    
    /**
     * Implements intelligent movement with random direction changes.
     */
    private void moveEnemy()
    {
        directionChangeCounter++;
        
        // Try to move in current direction
        Actor wall = getOneObjectAtOffset(dx, dy, Wall.class);
        Actor door = getOneObjectAtOffset(dx, dy, Door.class);
        
        if (wall != null || door != null || directionChangeCounter >= CHANGE_DIRECTION_INTERVAL)
        {
            // Change direction randomly
            chooseNewDirection();
            directionChangeCounter = 0;
        }
        else
        {
            // Move in current direction
            int newX = getX() + dx;
            int newY = getY() + dy;
            
            // Check world boundaries
            if (newX >= 0 && newX < getWorld().getWidth() && 
                newY >= 0 && newY < getWorld().getHeight())
            {
                setLocation(newX, newY);
            }
            else
            {
                chooseNewDirection();
            }
        }
    }
    
    /**
     * Randomly chooses a new direction for the enemy.
     */
    private void chooseNewDirection()
    {
        int choice = Greenfoot.getRandomNumber(4);
        switch(choice)
        {
            case 0: dx = 1; dy = 0; break;  // Right
            case 1: dx = -1; dy = 0; break; // Left
            case 2: dx = 0; dy = 1; break;  // Down
            case 3: dx = 0; dy = -1; break; // Up
        }
    }
}



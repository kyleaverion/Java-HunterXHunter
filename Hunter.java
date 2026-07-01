import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * The Hunter class represents the player. It handles movement, collision
 * with walls, and interaction with game objects like Treasure, Key, Door, and Enemy.
 */
public class Hunter extends Actor
{
    private static final int MOVE_DISTANCE = 1; 
    private MyWorld world;
    private int moveDelay = 0;
    private static final int MOVE_SPEED = 5; // Lower value = faster movement
    
    public Hunter()
    {
        setImage("hunter.png"); 

        GreenfootImage image = getImage();
        
        if (image != null) {
            image.scale(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            setImage(image);
        } else {
            GreenfootImage fallback = new GreenfootImage(MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            fallback.setColor(Color.GREEN);
            fallback.fillOval(0, 0, MyWorld.CELL_SIZE, MyWorld.CELL_SIZE);
            setImage(fallback);
        }
    }
    
    public void addedToWorld(World w)
    {
        world = (MyWorld) w;
    }
    
    //checks for user input for movement and handles interactions.
    public void act()
    {
        checkKeypress();
        checkInteractions();
    }
    
    //Checks for arrow key presses and attempts to move the Hunter with smooth continuous movement.
    private void checkKeypress()
    {
        int dx = 0;
        int dy = 0;
        
        // Check if keys are currently being held down for smooth movement
        if (Greenfoot.isKeyDown("up")) {
            dy = -MOVE_DISTANCE;
        } else if (Greenfoot.isKeyDown("down")) {
            dy = MOVE_DISTANCE;
        } else if (Greenfoot.isKeyDown("left")) {
            dx = -MOVE_DISTANCE;
        } else if (Greenfoot.isKeyDown("right")) {
            dx = MOVE_DISTANCE;
        }
        
        // Apply movement delay for smooth but not too fast movement
        if (dx != 0 || dy != 0) {
            if (moveDelay <= 0) {
                attemptMove(dx, dy);
                moveDelay = MOVE_SPEED;
            } else {
                moveDelay--;
            }
        } else {
            moveDelay = 0; // Reset delay when no key is pressed
        }
    }
    
    //checking for collisions with Walls and Doors.
    private void attemptMove(int dx, int dy)
    {
        int newX = getX() + dx;
        int newY = getY() + dy;
        
        Actor wall = getOneObjectAtOffset(dx, dy, Wall.class);
        Actor door = getOneObjectAtOffset(dx, dy, Door.class);

        if (wall == null) {
            if (door == null) {
                setLocation(newX, newY);
            } else {
                if (world.canOpenDoor()) {
                    // Open door and complete level
                    world.completeLevel();
                } else if (!world.getHasKey()) {
                    world.showText("Door is locked! Find the key first.", world.getWidth() / 2, world.getHeight() - 1);
                } else {
                    world.showText("Collect all treasures before opening the door!", world.getWidth() / 2, world.getHeight() - 1);
                }
            }
        }
    }
    
    //Checks for collisions with collectibles and enemies.
    private void checkInteractions()
    {
        Treasure treasure = (Treasure) getOneIntersectingObject(Treasure.class);
        if (treasure != null) {
            Greenfoot.playSound("treasure.wav");
            world.increaseScore(100);
            world.removeObject(treasure);
            world.showText(" ", world.getWidth() / 2, world.getHeight() - 1); 
        }
        
        Key key = (Key) getOneIntersectingObject(Key.class);
        if (key != null) {
            Greenfoot.playSound("key.wav");
            world.setHasKey(true);
            world.removeObject(key);
            world.showText("You found a key! Find the door.", world.getWidth() / 2, world.getHeight() - 1);
        }
        
        Enemy enemy = (Enemy) getOneIntersectingObject(Enemy.class);
        if (enemy != null) {
            world.loseLife();
            world.showText("You were hit by an enemy!", world.getWidth() / 2, world.getHeight() - 1);
        }
    }
}



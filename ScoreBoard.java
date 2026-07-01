import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * ScoreBoard displays the current score and lives to the player.
 * NOTE: This class is updated to be compatible with MyWorld.
 */
public class ScoreBoard extends Actor
{
    private GreenfootImage background;
    private final int IMAGE_WIDTH;
    private final int IMAGE_HEIGHT;
    
    /**
     * Constructor now accepts initial score and lives, as called by MyWorld.
     */
    public ScoreBoard(int score, int lives)
    {
        // 1. Calculate a safe width: 7 * CELL_SIZE is a common pattern for 7-cell-wide worlds
        IMAGE_WIDTH = MyWorld.CELL_SIZE * 7; 
        IMAGE_HEIGHT = MyWorld.CELL_SIZE;
        
        // Create an image that spans a reasonable width
        background = new GreenfootImage(IMAGE_WIDTH, IMAGE_HEIGHT); 
        
        // Initialize the display immediately
        update(score, lives);
        setImage(background);
    }
    
    /**
     * Updates the display with current game stats.
     */
    public void update(int score, int lives)
    {
        // Clear the background
        background.clear();
        background.setColor(Color.DARK_GRAY);
        background.fill();
        
        // Prepare text for display
        String scoreText = "Score: " + score;
        String livesText = "Lives: " + lives;
        
        // Set font and color
        background.setColor(Color.WHITE);
        // Use a slightly smaller font size, e.g., 18, for better fit
        background.setFont(background.getFont().deriveFont(18.0F)); 
        
        // Draw the text components
        // The text needs to be drawn relative to the 'background' image's top-left corner (0, 0).
        // The Y-coordinate should be near the vertical center of the image.
        int centerY = IMAGE_HEIGHT / 2 + 6; // +6 to adjust for font baseline
        
        // 1. Calculate X position for Score (start near left edge)
        int scoreX = 10; 
        
        // 2. Calculate X position for Lives (position it in the center)
        // This is the core fix for alignment: distribute text across the image width.
        int livesX = IMAGE_WIDTH / 2;
        
        // Draw Score
        background.drawString(scoreText, scoreX, centerY);
        
        // Draw Lives
        background.drawString(livesText, livesX, centerY);
        
        setImage(background);
    }
    
    public void act()
    {
        // The update method is called by MyWorld when stats change, so act() remains empty.
    }
}


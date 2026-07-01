import greenfoot.*; // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.ArrayList;


public class MyWorld extends World
{
    // Constants for game state
    public static final int CELL_SIZE = 50;
    private int score = 0;
    private int lives = 3;
    private ScoreBoard scoreBoard;
    private Hunter hunter;
    private boolean hasKey = false;
    private int currentCategory;
    private int currentLevel;
    private int totalTreasures = 0;
    private int collectedTreasures = 0;
    private LevelLabel levelLabel;
    
    // All 16 level maps: 4 categories × 4 levels
    // W=Wall, H=Hunter (Start), T=Treasure, K=Key, D=Door, E=Enemy, Space=" "
    
    // EASY CATEGORY (Category 0)
    private static String[][][] easyLevels = {
        // Easy Level 1
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", "W", " ", " ", " ", "T", "W"},
            {"W", " ", "W", " ", "W", " ", "W", "W", " ", "W"},
            {"W", " ", "W", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", "W", "W", "W", "W", " ", "W", "W", "K", "W"},
            {"W", "D", " ", " ", " ", " ", " ", " ", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Easy Level 2
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", " ", " ", "W", "T", "W"},
            {"W", " ", "W", "W", " ", "W", " ", "W", " ", "W"},
            {"W", " ", "W", "W", " ", "W", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", " ", "W"},
            {"W", "W", "W", " ", "W", "W", "K", " ", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", "D", "W"},
            {"W", "T", "W", "W", " ", "W", " ", " ", " ", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Easy Level 3
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", " ", "W", " ", "T", "W"},
            {"W", "W", "W", "W", " ", "W", "W", " ", "W", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "W", "W", " ", "W"},
            {"W", " ", "W", "K", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", " ", "W", "W", "W", "W"},
            {"W", "D", " ", " ", " ", " ", " ", "T", " ", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Easy Level 4
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", "T", "W", "T", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", "W", " ", " ", " ", " ", "W", " ", "W"},
            {"W", " ", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "W", "W", "K", "W"},
            {"W", "D", " ", " ", " ", " ", " ", " ", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        }
    };
    
    // MEDIUM CATEGORY (Category 1)
    private static String[][][] mediumLevels = {
        // Medium Level 1
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", "W", "W", " ", " ", " ", "W", " ", " ", "T", "W"},
            {"W", " ", " ", "W", " ", "W", " ", "W", " ", "W", "W", "W"},
            {"W", "W", " ", " ", " ", "W", " ", " ", " ", " ", " ", "W"},
            {"W", "E", "W", "W", "W", "W", " ", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", "K", " ", " ", "W"},
            {"W", " ", "W", "W", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", "T", "W", "W", " ", "W", "W", "W", " ", "W", "D", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Medium Level 2
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", "W", "T", " ", " ", " ", " ", "W"},
            {"W", "W", "W", "W", " ", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "W", "W", "E", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", "W", "W", " ", "W", "W", "W", "W", " ", "W", " ", "W"},
            {"W", "K", " ", " ", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", "W", "W", "W", " ", "W", "D", "W", "W", "W", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Medium Level 3
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", " ", " ", " ", "W", "T", " ", "W"},
            {"W", " ", "W", "W", " ", "W", "W", " ", "W", "W", " ", "W"},
            {"W", " ", "W", "W", " ", "W", " ", " ", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", "W", " ", "W", "W", "W", "E", "W"},
            {"W", "W", "W", "W", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "K", " ", " ", " ", " ", "W"},
            {"W", "D", " ", " ", " ", " ", " ", "W", "W", "W", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Medium Level 4
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", " ", "W", " ", " ", " ", "T", "W"},
            {"W", "W", "W", " ", "W", " ", "W", " ", "W", "W", "W", "W"},
            {"W", " ", " ", " ", "W", " ", " ", " ", "W", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "W", "E", "W", " ", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", " ", "W", "W"},
            {"W", "W", "W", "W", " ", "W", "W", "W", "W", " ", "K", "W"},
            {"W", " ", " ", " ", " ", "W", " ", " ", " ", " ", " ", "W"},
            {"W", "T", "W", "W", "D", "W", " ", "W", "W", "W", " ", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        }
    };
    
    // HARD CATEGORY (Category 2)
    private static String[][][] hardLevels = {
        // Hard Level 1
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", "W", " ", "E", " ", "W", "T", " ", "W", " ", "W"},
            {"W", "W", "W", " ", "W", " ", "W", " ", "W", "W", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", "W", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "E", "W", "W", "W", " ", "W", "W", "W", "W"},
            {"W", " ", " ", " ", "W", " ", " ", " ", "E", " ", " ", "W", " ", "W"},
            {"W", "W", "W", " ", "W", " ", "W", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", "W", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "E", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", "D", " ", " ", " ", " ", " ", " ", " ", "K", " ", " ", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Hard Level 2
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", " ", " ", "E", " ", "W", " ", " ", "T", "W"},
            {"W", " ", "W", "W", " ", "W", "W", "W", " ", "W", " ", "W", "W", "W"},
            {"W", " ", "W", "W", " ", "W", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", "W", " ", "W", "W", "W", "W", "W", "E", "W"},
            {"W", "W", "W", " ", "W", "W", " ", " ", "E", " ", " ", " ", " ", "W"},
            {"W", "E", " ", " ", " ", " ", " ", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", " ", "W", " ", " ", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", "W", " ", " ", " ", "W"},
            {"W", "T", "W", "W", "W", " ", "W", "W", "K", "W", "W", "W", "D", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Hard Level 3
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", "W", "T", " ", " ", " ", " ", "W", " ", "W"},
            {"W", "W", "W", "W", " ", "W", "W", "W", " ", "W", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "E", " ", "W", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "E", "W", "W", " ", "W", " ", "W", " ", "W"},
            {"W", " ", "W", " ", " ", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", " ", "W", " ", "W", "W", "W", "W", "W", "W", "E", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "E", " ", " ", " ", "W", " ", "W"},
            {"W", "W", "W", "W", "W", " ", "W", "W", "W", " ", "W", "W", " ", "W"},
            {"W", "D", " ", " ", " ", " ", " ", "K", " ", " ", " ", " ", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Hard Level 4
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", " ", " ", "W", " ", "E", " ", " ", "T", "W"},
            {"W", " ", "W", "W", " ", "W", " ", "W", " ", "W", "W", "W", "W", "W"},
            {"W", " ", "W", "W", " ", "W", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", "E", "W", "W", "W", " ", "W"},
            {"W", "W", "W", "W", " ", " ", " ", " ", " ", " ", " ", "E", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", " ", "W", "W", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", " ", "E", " ", " ", " ", "K", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", "W", "W", " ", "W", " ", "W"},
            {"W", "D", "W", "W", "W", "T", "W", "W", "W", "W", " ", " ", " ", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        }
    };
    
    // EXPERT CATEGORY (Category 3)
    private static String[][][] expertLevels = {
        // Expert Level 1
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", "W", " ", "E", " ", " ", "W", "T", " ", "W", "W"},
            {"W", "W", "W", "W", " ", "W", " ", "W", "W", " ", "W", "W", " ", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", " ", " ", " ", "E", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "W", "E", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", "E", " ", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", "W", "W", " ", "W", "W", "W", "W", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", "E", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", " ", "W", "W", "W", " ", "W", "W", "W", "E", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", "W"},
            {"W", "T", "W", "W", "W", " ", "W", "W", "K", "W", "W", "W", " ", "D", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Expert Level 2
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", "E", " ", " ", " ", "W", " ", " ", " ", "T", "W"},
            {"W", " ", "W", "W", " ", "W", "W", "W", " ", "W", " ", "W", "W", "W", "W"},
            {"W", " ", "W", "W", " ", " ", " ", "E", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", "W", "W", "W", " ", " ", " ", " ", " ", " ", " ", "E", " ", " ", "W"},
            {"W", "E", " ", " ", " ", "W", "W", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", " ", " ", " ", " ", " ", " ", "E", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", "W", "W", " ", "W", "W", " ", "W"},
            {"W", "W", "W", " ", "W", "W", "E", "W", " ", " ", " ", " ", " ", " ", "W"},
            {"W", "D", " ", " ", " ", " ", " ", " ", " ", "W", "W", "K", "W", "T", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Expert Level 3
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", " ", " ", " ", "W", "T", " ", "E", " ", " ", " ", "W", "W"},
            {"W", "W", "W", "W", " ", "W", "W", "W", "W", " ", "W", "W", " ", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "E", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", "W", "W", "W", "E", "W", "W", "W", "W", "W", " ", "W", " ", "W"},
            {"W", " ", "W", " ", " ", " ", " ", " ", " ", " ", " ", " ", "W", " ", "W"},
            {"W", " ", "W", " ", "W", "W", "W", " ", "W", "W", "W", "W", "W", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", "E", " ", " ", " ", " ", " ", "W"},
            {"W", "W", "W", "W", "W", " ", "W", "W", "W", " ", "W", "W", "W", "E", "W"},
            {"W", " ", " ", " ", " ", " ", " ", " ", " ", " ", " ", "E", " ", " ", "W"},
            {"W", "T", "W", "W", "K", "W", "W", "W", " ", "W", "W", "W", "W", "D", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        },
        // Expert Level 4
        {
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"},
            {"W", "H", " ", "W", " ", "E", " ", " ", " ", "W", " ", " ", " ", "T", "W"},
            {"W", " ", "W", "W", " ", "W", "W", "W", " ", "W", " ", "W", "W", "W", "W"},
            {"W", " ", "W", "W", " ", " ", " ", " ", " ", " ", " ", " ", "E", " ", "W"},
            {"W", " ", " ", " ", " ", "W", "W", "W", "E", "W", "W", "W", "W", " ", "W"},
            {"W", "W", "W", "W", " ", " ", " ", " ", " ", " ", " ", " ", "E", " ", "W"},
            {"W", "E", " ", " ", " ", "W", "W", "W", " ", "W", "W", "W", "W", " ", "W"},
            {"W", " ", "W", "W", "W", "W", " ", "E", " ", " ", " ", " ", " ", " ", "W"},
            {"W", " ", " ", " ", " ", " ", " ", "W", "W", "W", " ", "W", "W", " ", "W"},
            {"W", "W", "W", "W", " ", "W", " ", "W", " ", " ", " ", " ", "E", " ", "W"},
            {"W", "T", " ", " ", " ", " ", " ", " ", " ", "W", "K", "W", "W", "D", "W"},
            {"W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W", "W"}
        }
    };

    /**
     * Constructor for objects of class MyWorld with category and level selection.
     */
    public MyWorld(int category, int level)
    {    
        // Get the appropriate level map FIRST
        super(getLevelMapStatic(category, level)[0].length, 
              getLevelMapStatic(category, level).length, 
              CELL_SIZE, false);
        
        this.currentCategory = category;
        this.currentLevel = level;
        
        // Get the level map again for building
        String[][] currentMap = getLevelMap(category, level);
        
        Greenfoot.setSpeed(50);

        // 1. Prepare the world
        setPaintOrder(ScoreBoard.class, LevelLabel.class, Hunter.class, Enemy.class, Treasure.class, Key.class, Door.class, Wall.class);
        
        // 2. Build the maze
        buildLevel(currentMap);
        
        // 3. Add the scoreboard to the top center
        scoreBoard = new ScoreBoard(score, lives);
        int centerCellX = currentMap[0].length / 2;
        addObject(scoreBoard, centerCellX, 0);
        
        // 4. Add level label to show category, level, and progress
        levelLabel = new LevelLabel(getCategoryName(), currentLevel + 1, collectedTreasures, totalTreasures, hasKey);
        addObject(levelLabel, centerCellX, currentMap.length - 1);
        
        // 5. Add exit instruction text in lower right
        addExitText();
    }
    
    /**
     * Adds "Press ESC to exit" text to the lower right corner.
     */
    private void addExitText()
    {
        GreenfootImage bg = getBackground();
        bg.setColor(Color.WHITE);
        bg.setFont(new Font("Arial", false, false, 14));
        String text = "Press ESC to exit";
        int textWidth = 120;
        int x = getWidth() * CELL_SIZE - textWidth - 10;
        int y = getHeight() * CELL_SIZE - 10;
        bg.drawString(text, x, y);
    }
    
    /**
     * Static version to get level map (for constructor).
     */
    private static String[][] getLevelMapStatic(int category, int level)
    {
        switch(category)
        {
            case 0: return easyLevels[level];
            case 1: return mediumLevels[level];
            case 2: return hardLevels[level];
            case 3: return expertLevels[level];
            default: return easyLevels[0];
        }
    }
    
    /**
     * Gets the level map based on category and level.
     */
    private String[][] getLevelMap(int category, int level)
    {
        return getLevelMapStatic(category, level);
    }
    
    /**
     * Reads the 2D map array and places actors accordingly.
     */
    private void buildLevel(String[][] map)
    {
        totalTreasures = 0;
        collectedTreasures = 0;
        
        for (int y = 0; y < map.length; y++)
        {
            for (int x = 0; x < map[y].length; x++)
            {
                String element = map[y][x];
                
                if (element.equals("W"))
                {
                    addObject(new Wall(), x, y);
                }
                else if (element.equals("H"))
                {
                    hunter = new Hunter();
                    addObject(hunter, x, y);
                }
                else if (element.equals("T"))
                {
                    addObject(new Treasure(), x, y);
                    totalTreasures++;
                }
                else if (element.equals("K"))
                {
                    addObject(new Key(), x, y);
                }
                else if (element.equals("D"))
                {
                    addObject(new Door(), x, y);
                }
                else if (element.equals("E"))
                {
                    addObject(new Enemy(), x, y);
                }
            }
        }
    }
    
    /**
     * Increases the player's score and updates the ScoreBoard.
     */
    public void increaseScore(int amount)
    {
        score += amount;
        collectedTreasures++;
        scoreBoard.update(score, lives);
        updateLevelLabel();
    }
    
    /**
     * Checks if player can open the door (has key and all treasures).
     */
    public boolean canOpenDoor()
    {
        return hasKey && (collectedTreasures >= totalTreasures);
    }
    
    /**
     * Updates the level label with current progress.
     */
    private void updateLevelLabel()
    {
        if (levelLabel != null)
        {
            levelLabel.update(getCategoryName(), currentLevel + 1, collectedTreasures, totalTreasures, hasKey);
        }
    }
    
    /**
     * Gets the category name as a string.
     */
    private String getCategoryName()
    {
        switch(currentCategory)
        {
            case 0: return "EASY";
            case 1: return "MEDIUM";
            case 2: return "HARD";
            case 3: return "EXPERT";
            default: return "UNKNOWN";
        }
    }
    
    /**
     * Sets the state to indicate the hunter has a key.
     */
    public void setHasKey(boolean state)
    {
        hasKey = state;
        updateLevelLabel();
    }
    
    /**
     * Returns the key state.
     */
    public boolean getHasKey()
    {
        return hasKey;
    }
    
    /**
     * Reduces a life and resets the Hunter's position.
     */
    public void loseLife()
    {
        lives--;
        scoreBoard.update(score, lives);
        
        if (lives <= 0)
        {
            Greenfoot.playSound("gameover.wav");
            // Go to game over screen
            Greenfoot.setWorld(new GameOverWorld(score, currentCategory, currentLevel));
        }
        else
        {
            // Reset Hunter to start position
            Greenfoot.playSound("hit.wav");
            // Find the hunter's starting position from the map
            String[][] map = getLevelMap(currentCategory, currentLevel);
            for (int y = 0; y < map.length; y++) {
                for (int x = 0; x < map[y].length; x++) {
                    if (map[y][x].equals("H")) {
                        hunter.setLocation(x, y);
                        return;
                    }
                }
            }
        }
    }
    
    /**
     * Completes the current level and progresses to next level.
     */
    public void completeLevel()
    {
        Greenfoot.playSound("door.wav");
        showText("LEVEL COMPLETE! Score: " + score, getWidth() / 2, getHeight() / 2);
        Greenfoot.delay(100);
        
        // Progress to next level
        int nextLevel = currentLevel + 1;
        int nextCategory = currentCategory;
        
        // Check if we need to move to next category
        if (nextLevel >= 4) {
            nextLevel = 0;
            nextCategory++;
            
            // Check if all levels completed
            if (nextCategory >= 4) {
                Greenfoot.playSound("victory.wav");
                Greenfoot.setWorld(new VictoryWorld(score));
                return;
            }
        }
        
        // Go to next level
        Greenfoot.setWorld(new MyWorld(nextCategory, nextLevel));
    }
    
    /**
     * Act method - checks for ESC key to exit to main menu.
     */
    public void act()
    {
        String key = Greenfoot.getKey();
        if (key != null && key.equals("escape"))
        {
            Greenfoot.setWorld(new MainMenu());
        }
    }
}




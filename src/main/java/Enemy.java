/**
 * Represents an enemy and its game-related information.
 */
public class Enemy {

    /**
     * Maximum number of characters allowed in a text field.
     */
    public static final int MAX_TEXT_LENGTH = 30;

    /**
     * Minimum allowed health value.
     */
    public static final int MIN_HEALTH = 1;

    /**
     * Maximum allowed health value.
     */
    public static final int MAX_HEALTH = 1000;

    /**
     * Minimum allowed damage value.
     */
    public static final int MIN_DAMAGE = 0;

    /**
     * Maximum allowed damage value.
     */
    public static final int MAX_DAMAGE = 200;

    /**
     * Minimum allowed speed value.
     */
    public static final double MIN_SPEED = 0.0;

    /**
     * Maximum allowed speed value.
     */
    public static final double MAX_SPEED = 50.0;

    /**
     * Minimum allowed reward points value.
     */
    public static final int MIN_REWARD_POINTS = 0;

    /**
     * Maximum allowed reward points value.
     */
    public static final int MAX_REWARD_POINTS = 99999;

    /**
     * Enemy name.
     */
    private String name;

    /**
     * Game area where the enemy appears.
     */
    private String gameArea;

    /**
     * Enemy health value.
     */
    private int health;

    /**
     * Enemy damage value.
     */
    private int damage;

    /**
     * Enemy speed value.
     */
    private double speed;

    /**
     * Enemy weakness.
     */
    private String weakness;

    /**
     * Reward points given for the enemy.
     */
    private int rewardPoints;

    /**
     * Stores whether the enemy has been defeated.
     */
    private boolean defeated;

    /**
     * Creates an enemy using the given information.
     */
    public Enemy(
            String name,
            String gameArea,
            int health,
            int damage,
            double speed,
            String weakness,
            int rewardPoints,
            boolean defeated
    ) {
        this.name = "";
        this.gameArea = "";
        this.health = 0;
        this.damage = -1;
        this.speed = -1;
        this.weakness = "";
        this.rewardPoints = -1;
        this.defeated = defeated;

        setName(name);
        setGameArea(gameArea);
        setHealth(health);
        setDamage(damage);
        setSpeed(speed);
        setWeakness(weakness);
        setRewardPoints(rewardPoints);
    }

    /**
     * Calculates the enemy difficulty score.
     */
    public double calculateDifficultyScore() {
        return health + (damage * 10) + (speed * 5);
    }

    // Calculating the Difficulty

    /**
     * Gets the difficulty rating based on the difficulty score.
     */
    public String getDifficultyRating() {
        double score = calculateDifficultyScore();

        if (score <= 300) {
            return "Easy";
        } else if (score <= 600) {
            return "Medium";
        } else if (score <= 850) {
            return "Hard";
        } else {
            return "Very Hard";
        }
    }

    /**
     * Checks whether all enemy fields contain valid values.
     */
    public boolean isValid() {
        return isValidText(name)
                && isValidText(gameArea)
                && isValidHealth(health)
                && isValidDamage(damage)
                && isValidSpeed(speed)
                && isValidText(weakness)
                && isValidRewardPoints(rewardPoints);
    }

    /**
     * Checks whether a text value is valid.
     */
    public static boolean isValidText(String text) {
        return text != null
                && text.trim().length() > 0
                && text.trim().length() <= MAX_TEXT_LENGTH
                && !text.contains("|");
    }

    /**
     * Checks whether a health value is within the allowed range.
     */
    public static boolean isValidHealth(int value) {
        return value >= MIN_HEALTH
                && value <= MAX_HEALTH;
    }

    /**
     * Checks whether a damage value is within the allowed range.
     */
    public static boolean isValidDamage(int value) {
        return value >= MIN_DAMAGE
                && value <= MAX_DAMAGE;
    }

    /**
     * Checks whether a speed value is within the allowed range.
     */
    public static boolean isValidSpeed(double value) {
        return value >= MIN_SPEED
                && value <= MAX_SPEED;
    }

    /**
     * Checks whether a reward points value is within the allowed range.
     */
    public static boolean isValidRewardPoints(int value) {
        return value >= MIN_REWARD_POINTS
                && value <= MAX_REWARD_POINTS;
    }

    // Reading the files

    /**
     * Converts the enemy into a line that can be saved to a file.
     */
    public String toFileLine(String delimiter) {
        return name
                + delimiter
                + gameArea
                + delimiter
                + health
                + delimiter
                + damage
                + delimiter
                + speed
                + delimiter
                + weakness
                + delimiter
                + rewardPoints
                + delimiter
                + defeated;
    }

    /**
     * Builds a description of the enemy.
     */
    public String toString() {
        return "Name: " + name
                + " | Area: " + gameArea
                + " | Health: " + health
                + " | Damage: " + damage
                + " | Speed: " + speed
                + " | Weakness: " + weakness
                + " | Reward Points: " + rewardPoints
                + " | Defeated: " + defeated
                + " | Difficulty: "
                + calculateDifficultyScore()
                + " ("
                + getDifficultyRating()
                + ")";
    }

    /**
     * Gets the enemy name.
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the game area.
     */
    public String getGameArea() {
        return gameArea;
    }

    /**
     * Gets the enemy health.
     */
    public int getHealth() {
        return health;
    }

    /**
     * Gets the enemy damage.
     */
    public int getDamage() {
        return damage;
    }

    /**
     * Gets the enemy speed.
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Gets the enemy weakness.
     */
    public String getWeakness() {
        return weakness;
    }

    /**
     * Gets the enemy reward points.
     */
    public int getRewardPoints() {
        return rewardPoints;
    }

    /**
     * Checks whether the enemy has been defeated.
     */
    public boolean isDefeated() {
        return defeated;
    }

    /**
     * Sets the enemy name when the value is valid.
     */
    public boolean setName(String name) {
        if (isValidText(name)) {
            this.name = name.trim();
            return true;
        }

        return false;
    }

    /**
     * Sets the game area when the value is valid.
     */
    public boolean setGameArea(String gameArea) {
        if (isValidText(gameArea)) {
            this.gameArea = gameArea.trim();
            return true;
        }

        return false;
    }

    /**
     * Sets the enemy health when the value is valid.
     */
    public boolean setHealth(int health) {
        if (isValidHealth(health)) {
            this.health = health;
            return true;
        }

        return false;
    }

    /**
     * Sets the enemy damage when the value is valid.
     */
    public boolean setDamage(int damage) {
        if (isValidDamage(damage)) {
            this.damage = damage;
            return true;
        }

        return false;
    }

    /**
     * Sets the enemy speed when the value is valid.
     */
    public boolean setSpeed(double speed) {
        if (isValidSpeed(speed)) {
            this.speed = speed;
            return true;
        }

        return false;
    }

    /**
     * Sets the enemy weakness when the value is valid.
     */
    public boolean setWeakness(String weakness) {
        if (isValidText(weakness)) {
            this.weakness = weakness.trim();
            return true;
        }

        return false;
    }

    /**
     * Sets the reward points when the value is valid.
     */
    public boolean setRewardPoints(int rewardPoints) {
        if (isValidRewardPoints(rewardPoints)) {
            this.rewardPoints = rewardPoints;
            return true;
        }

        return false;
    }

    /**
     * Sets whether the enemy has been defeated.
     */
    public boolean setDefeated(boolean defeated) {
        this.defeated = defeated;
        return true;
    }
}
import java.util.ArrayList;

/**
 * Manages enemy records and communicates with the repository.
 */
public class EnemyManager {

    /**
     * Stores and retrieves enemy records.
     */
    private EnemyRepository repository;

    /**
     * Stores the latest manager or repository message.
     */
    private String lastMessage;

    /**
     * Creates an enemy manager using the given repository.
     */
    public EnemyManager(EnemyRepository repository) {
        this.repository = repository;
        this.lastMessage = repository.getLastMessage();
    }

    // Add an enemy directly to the database

    /**
     * Adds a valid enemy to the database.
     */
    public boolean addEnemy(Enemy enemy) {
        if (enemy == null || !enemy.isValid()) {
            lastMessage = "Enemy was not added because one or more fields were invalid.";
            return false;
        }

        if (hasEnemy(enemy.getName())) {
            lastMessage = "Enemy was not added because that name already exists.";
            return false;
        }

        boolean success = repository.addEnemy(enemy);
        lastMessage = repository.getLastMessage();

        return success;
    }

    // Remove an enemy directly from the database

    /**
     * Removes an enemy from the database by name.
     */
    public boolean removeEnemyByName(String name) {
        if (!hasEnemy(name)) {
            lastMessage = "Enemy not found. Nothing was removed.";
            return false;
        }

        boolean success = repository.removeEnemyByName(name);
        lastMessage = repository.getLastMessage();

        return success;
    }

    // Replace every field for an existing enemy

    /**
     * Replaces all fields of an existing enemy.
     */
    public boolean updateEnemy(
            String originalName,
            Enemy updatedEnemy
    ) {
        Enemy originalEnemy = findEnemyByName(originalName);

        if (originalEnemy == null) {
            lastMessage = "Enemy not found. Nothing was updated.";
            return false;
        }

        if (updatedEnemy == null || !updatedEnemy.isValid()) {
            lastMessage = "Enemy was not updated because one or more fields were invalid.";
            return false;
        }

        Enemy duplicateEnemy =
                findEnemyByName(updatedEnemy.getName());

        if (duplicateEnemy != null
                && !duplicateEnemy.getName()
                .equalsIgnoreCase(originalName)) {
            lastMessage = "Enemy was not updated because the new name already exists.";
            return false;
        }

        boolean success = repository.updateEnemy(
                originalName,
                updatedEnemy
        );

        lastMessage = repository.getLastMessage();

        return success;
    }

    /**
     * Updates the name of an existing enemy.
     */
    public boolean updateEnemyName(
            String oldName,
            String newName
    ) {
        Enemy enemy = findEnemyByName(oldName);

        if (enemy == null) {
            lastMessage = "Enemy not found. Name was not updated.";
            return false;
        }

        if (!Enemy.isValidText(newName)) {
            lastMessage = "Name was not updated. Enter 1-30 characters and do not use |.";
            return false;
        }

        Enemy duplicateEnemy = findEnemyByName(newName);

        if (duplicateEnemy != null
                && !duplicateEnemy.getName()
                .equalsIgnoreCase(oldName)) {
            lastMessage = "Name was not updated because that name already exists.";
            return false;
        }

        enemy.setName(newName);

        return updateEnemy(oldName, enemy);
    }

    /**
     * Updates the game area of an existing enemy.
     */
    public boolean updateEnemyGameArea(
            String name,
            String gameArea
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Area was not updated.";
            return false;
        }

        if (!enemy.setGameArea(gameArea)) {
            lastMessage = "Area was not updated. Enter 1-30 characters and do not use |.";
            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the health of an existing enemy.
     */
    public boolean updateEnemyHealth(
            String name,
            int health
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Health was not updated.";
            return false;
        }

        if (!enemy.setHealth(health)) {
            lastMessage = "Health was not updated. Enter a whole number from "
                    + Enemy.MIN_HEALTH
                    + " to "
                    + Enemy.MAX_HEALTH
                    + ".";

            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the damage of an existing enemy.
     */
    public boolean updateEnemyDamage(
            String name,
            int damage
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Damage was not updated.";
            return false;
        }

        if (!enemy.setDamage(damage)) {
            lastMessage = "Damage was not updated. Enter a whole number from "
                    + Enemy.MIN_DAMAGE
                    + " to "
                    + Enemy.MAX_DAMAGE
                    + ".";

            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the speed of an existing enemy.
     */
    public boolean updateEnemySpeed(
            String name,
            double speed
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Speed was not updated.";
            return false;
        }

        if (!enemy.setSpeed(speed)) {
            lastMessage = "Speed was not updated. Enter a decimal number from "
                    + Enemy.MIN_SPEED
                    + " to "
                    + Enemy.MAX_SPEED
                    + ".";

            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the weakness of an existing enemy.
     */
    public boolean updateEnemyWeakness(
            String name,
            String weakness
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Weakness was not updated.";
            return false;
        }

        if (!enemy.setWeakness(weakness)) {
            lastMessage = "Weakness was not updated. Enter 1-30 characters and do not use |.";
            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the reward points of an existing enemy.
     */
    public boolean updateEnemyRewardPoints(
            String name,
            int rewardPoints
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Reward points were not updated.";
            return false;
        }

        if (!enemy.setRewardPoints(rewardPoints)) {
            lastMessage = "Reward points were not updated. Enter a whole number from "
                    + Enemy.MIN_REWARD_POINTS
                    + " to "
                    + Enemy.MAX_REWARD_POINTS
                    + ".";

            return false;
        }

        return updateEnemy(name, enemy);
    }

    /**
     * Updates the defeated status of an existing enemy.
     */
    public boolean updateEnemyDefeated(
            String name,
            boolean defeated
    ) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Defeated status was not updated.";
            return false;
        }

        enemy.setDefeated(defeated);

        return updateEnemy(name, enemy);
    }

    // Search the records that were read from the database

    /**
     * Finds the position of an enemy in the current enemy list.
     */
    public int findEnemyIndexByName(String name) {
        ArrayList<Enemy> enemies = getAllEnemies();

        for (int i = 0; i < enemies.size(); i++) {
            if (enemies.get(i)
                    .getName()
                    .trim()
                    .equalsIgnoreCase(name.trim())) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Finds an enemy by name.
     */
    public Enemy findEnemyByName(String name) {
        if (name == null) {
            return null;
        }

        ArrayList<Enemy> enemies =
                repository.getAllEnemies();

        for (Enemy enemy : enemies) {
            if (enemy.getName()
                    .trim()
                    .equalsIgnoreCase(name.trim())) {
                return enemy;
            }
        }

        return null;
    }

    /**
     * Checks whether an enemy with the given name exists.
     */
    public boolean hasEnemy(String name) {
        return findEnemyByName(name) != null;
    }

    // Read the latest enemy records from the database

    /**
     * Gets the latest enemy records from the database.
     */
    public ArrayList<Enemy> getAllEnemies() {
        ArrayList<Enemy> enemies =
                repository.getAllEnemies();

        lastMessage = repository.getLastMessage();

        return new ArrayList<Enemy>(enemies);
    }

    /**
     * Calculates the difficulty score of an enemy.
     */
    public double calculateDifficulty(String name) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            lastMessage = "Enemy not found. Difficulty was not calculated.";
            return -1;
        }

        lastMessage = "Difficulty calculated for "
                + enemy.getName()
                + ".";

        return enemy.calculateDifficultyScore();
    }

    /**
     * Gets the difficulty rating of an enemy.
     */
    public String getDifficultyRating(String name) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            return "Enemy not found";
        }

        return enemy.getDifficultyRating();
    }

    /**
     * Builds a report showing the current values of an enemy.
     */
    public String buildEnemyUpdateReport(String name) {
        Enemy enemy = findEnemyByName(name);

        if (enemy == null) {
            return "Enemy not found.";
        }

        return "\nCurrent enemy values:\n"
                + "1. Name: "
                + enemy.getName()
                + "\n"
                + "2. Game area: "
                + enemy.getGameArea()
                + "\n"
                + "3. Health: "
                + enemy.getHealth()
                + "\n"
                + "4. Damage: "
                + enemy.getDamage()
                + "\n"
                + "5. Speed: "
                + enemy.getSpeed()
                + "\n"
                + "6. Weakness: "
                + enemy.getWeakness()
                + "\n"
                + "7. Reward points: "
                + enemy.getRewardPoints()
                + "\n"
                + "8. Defeated: "
                + enemy.isDefeated();
    }

    /**
     * Builds a report containing all stored enemies.
     */
    public String buildRosterReport() {
        ArrayList<Enemy> enemies = getAllEnemies();

        if (enemies.size() == 0) {
            return "No enemies are currently stored.";
        }

        StringBuilder report = new StringBuilder();

        report.append(
                "\n---------- ENEMY ROSTER ----------\n"
        );

        for (int i = 0; i < enemies.size(); i++) {
            report.append(i + 1)
                    .append(". ")
                    .append(enemies.get(i).toString())
                    .append("\n");
        }

        return report.toString();
    }

    /**
     * Gets the latest manager or repository message.
     */
    public String getLastMessage() {
        return lastMessage;
    }
}
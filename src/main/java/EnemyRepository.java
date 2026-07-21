import java.util.ArrayList;

/**
 * Defines the operations used to store and manage enemy records.
 */
public interface EnemyRepository {

    /**
     * Adds an enemy to the repository.
     */
    boolean addEnemy(Enemy enemy);

    /**
     * Gets all enemies stored in the repository.
     */
    ArrayList<Enemy> getAllEnemies();

    /**
     * Updates an existing enemy in the repository.
     */
    boolean updateEnemy(
            String originalName,
            Enemy updatedEnemy
    );

    /**
     * Removes an enemy from the repository by name.
     */
    boolean removeEnemyByName(String name);

    /**
     * Gets the latest repository message.
     */
    String getLastMessage();
}
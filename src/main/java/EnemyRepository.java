import java.util.ArrayList;

public interface EnemyRepository {

    boolean addEnemy(Enemy enemy);

    ArrayList<Enemy> getAllEnemies();

    boolean updateEnemy(String originalName, Enemy updatedEnemy);

    boolean removeEnemyByName(String name);

    String getLastMessage();
}
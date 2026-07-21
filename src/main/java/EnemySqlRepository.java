import java.sql.*;
import java.util.ArrayList;

/**
 * Stores and retrieves enemy records using a SQLite.
 */
public class EnemySqlRepository implements EnemyRepository {

    private String databaseUrl;
    private String lastMessage;

    /**
     * Creates a repository using a database path provided by the user.
     */
    public EnemySqlRepository(String databasePath) {
        databaseUrl = "jdbc:sqlite:" + databasePath;
        lastMessage = "Database repository ready.";

        createEnemyTable();
    }

    /**
     * Opens a connection to the database.
     */
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(databaseUrl);
    }

    /**
     * Creates the enemies table.
     */
    private void createEnemyTable() {
        String sql = """
                CREATE TABLE IF NOT EXISTS enemies (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL UNIQUE,
                    game_area TEXT NOT NULL,
                    health INTEGER NOT NULL,
                    damage INTEGER NOT NULL,
                    speed REAL NOT NULL,
                    weakness TEXT NOT NULL,
                    reward_points INTEGER NOT NULL,
                    defeated INTEGER NOT NULL
                )
                """;

        try (
                Connection connection = connect();
                Statement statement = connection.createStatement()
        ) {
            statement.execute(sql);
            lastMessage = "Database connected and enemies table is ready.";

        } catch (SQLException error) {
            lastMessage = "Database setup error: " + error.getMessage();
        }
    }

    /**
     * Creates a new enemy.
     */
    @Override
    public boolean addEnemy(Enemy enemy) {
        String sql = """
                INSERT INTO enemies (
                    name,
                    game_area,
                    health,
                    damage,
                    speed,
                    weakness,
                    reward_points,
                    defeated
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
                Connection connection = connect();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {
            statement.setString(1, enemy.getName());
            statement.setString(2, enemy.getGameArea());
            statement.setInt(3, enemy.getHealth());
            statement.setInt(4, enemy.getDamage());
            statement.setDouble(5, enemy.getSpeed());
            statement.setString(6, enemy.getWeakness());
            statement.setInt(7, enemy.getRewardPoints());
            statement.setBoolean(8, enemy.isDefeated());

            statement.executeUpdate();

            lastMessage = "Enemy added to database: "
                    + enemy.getName();

            return true;

        } catch (SQLException error) {
            lastMessage = "Enemy could not be added: "
                    + error.getMessage();

            return false;
        }
    }

    /**
     * Reads all enemies.
     */
    @Override
    public ArrayList<Enemy> getAllEnemies() {
        ArrayList<Enemy> enemies = new ArrayList<Enemy>();

        String sql = """
                SELECT
                    name,
                    game_area,
                    health,
                    damage,
                    speed,
                    weakness,
                    reward_points,
                    defeated
                FROM enemies
                ORDER BY name
                """;

        try (
                Connection connection = connect();
                PreparedStatement statement =
                        connection.prepareStatement(sql);
                ResultSet results = statement.executeQuery()
        ) {
            while (results.next()) {
                Enemy enemy = new Enemy(
                        results.getString("name"),
                        results.getString("game_area"),
                        results.getInt("health"),
                        results.getInt("damage"),
                        results.getDouble("speed"),
                        results.getString("weakness"),
                        results.getInt("reward_points"),
                        results.getBoolean("defeated")
                );

                enemies.add(enemy);
            }

            lastMessage = "Loaded " + enemies.size()
                    + " enemies from the database.";

        } catch (SQLException error) {
            lastMessage = "Enemies could not be loaded: "
                    + error.getMessage();
        }

        return enemies;
    }

    /**
     * Updates an enemy.
     */
    @Override
    public boolean updateEnemy(
            String originalName,
            Enemy updatedEnemy
    ) {
        String sql = """
                UPDATE enemies
                SET name = ?,
                    game_area = ?,
                    health = ?,
                    damage = ?,
                    speed = ?,
                    weakness = ?,
                    reward_points = ?,
                    defeated = ?
                WHERE LOWER(name) = LOWER(?)
                """;

        try (
                Connection connection = connect();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {
            statement.setString(1, updatedEnemy.getName());
            statement.setString(2, updatedEnemy.getGameArea());
            statement.setInt(3, updatedEnemy.getHealth());
            statement.setInt(4, updatedEnemy.getDamage());
            statement.setDouble(5, updatedEnemy.getSpeed());
            statement.setString(6, updatedEnemy.getWeakness());
            statement.setInt(7, updatedEnemy.getRewardPoints());
            statement.setBoolean(8, updatedEnemy.isDefeated());
            statement.setString(9, originalName);

            int rowsChanged = statement.executeUpdate();

            if (rowsChanged > 0) {
                lastMessage = "Enemy updated in database: "
                        + updatedEnemy.getName();

                return true;
            }

            lastMessage = "Enemy was not found. Nothing was updated.";
            return false;

        } catch (SQLException error) {
            lastMessage = "Enemy could not be updated: "
                    + error.getMessage();

            return false;
        }
    }

    /**
     * Deletes an enemy by name.
     */
    @Override
    public boolean removeEnemyByName(String name) {
        String sql = """
                DELETE FROM enemies
                WHERE LOWER(name) = LOWER(?)
                """;

        try (
                Connection connection = connect();
                PreparedStatement statement =
                        connection.prepareStatement(sql)
        ) {
            statement.setString(1, name);

            int rowsChanged = statement.executeUpdate();

            if (rowsChanged > 0) {
                lastMessage = "Enemy removed from database: "
                        + name;

                return true;
            }

            lastMessage = "Enemy was not found. Nothing was removed.";
            return false;

        } catch (SQLException error) {
            lastMessage = "Enemy could not be removed: "
                    + error.getMessage();

            return false;
        }
    }

    @Override
    public String getLastMessage() {
        return lastMessage;
    }
}
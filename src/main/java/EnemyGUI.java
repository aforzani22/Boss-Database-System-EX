import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

/**
 * Gives the GUI for managing enemy records.
 */
public class EnemyGUI extends JFrame {

    /**
     * Manages the database records.
     */
    private EnemyManager manager;

    /**
     * Stores the path of the selected database.
     */
    private String databasePath;

    /**
     * Window background color.
     */
    private static final Color WINDOW_BACKGROUND =
            new Color(4, 8, 54);

    /**
     * Panel background color.
     */
    private static final Color PANEL_BACKGROUND =
            new Color(8, 16, 76);

    /**
     * Text field background color.
     */
    private static final Color FIELD_BACKGROUND =
            new Color(29, 43, 122);

    /**
     * Enemy list background color.
     */
    private static final Color LIST_BACKGROUND =
            new Color(24, 35, 115);

    /**
     * Selected enemy list color.
     */
    private static final Color LIST_SELECTED =
            new Color(43, 61, 165);

    /**
     * Main text color.
     */
    private static final Color TEXT_COLOR =
            new Color(210, 230, 255);

    /**
     * Light blue border color.
     */
    private static final Color LIGHT_BLUE =
            new Color(67, 126, 205);

    /**
     * Blue button color.
     */
    private static final Color BUTTON_BLUE =
            new Color(47, 72, 180);

    /**
     * Purple button color.
     */
    private static final Color BUTTON_PURPLE =
            new Color(62, 53, 168);

    /**
     * Red highlight color.
     */
    private static final Color RED =
            new Color(255, 0, 69);

    /**
     * Green highlight color.
     */
    private static final Color GREEN =
            new Color(119, 255, 151);

    /**
     * White text color.
     */
    private static final Color WHITE =
            new Color(245, 245, 255);

    /**
     * Stores the names shown in the enemy roster.
     */
    private DefaultListModel<String> enemyListModel;

    /**
     * Displays the enemy roster.
     */
    private JList<String> enemyList;

    /**
     * Enemy name input field.
     */
    private JTextField nameField;

    /**
     * Game area input field.
     */
    private JTextField gameAreaField;

    /**
     * Health input field.
     */
    private JTextField healthField;

    /**
     * Damage input field.
     */
    private JTextField damageField;

    /**
     * Speed input field.
     */
    private JTextField speedField;

    /**
     * Weakness input field.
     */
    private JTextField weaknessField;

    /**
     * Reward points input field.
     */
    private JTextField rewardPointsField;

    /**
     * Defeated status input.
     */
    private JCheckBox defeatedCheckBox;

    /**
     * Displays the calculated difficulty score.
     */
    private JLabel difficultyLabel;

    /**
     * Displays the enemy difficulty rating.
     */
    private JLabel ratingLabel;

    /**
     * Displays program status messages.
     */
    private JLabel statusLabel;

    /**
     * Connects the program to the database selected by the user.
     */
    public EnemyGUI(String databasePath) {
        this.databasePath = databasePath;

        EnemySqlRepository repository =
                new EnemySqlRepository(databasePath);

        manager = new EnemyManager(repository);

        buildWindow();
        refreshEnemyList();
        setStatus("Database: " + databasePath);
    }

    /**
     * Starts the program.
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                        UIManager.getCrossPlatformLookAndFeelClassName()
                );
            } catch (Exception error) {
                System.out.println(
                        "Could not change the appearance."
                );
            }

            String selectedDatabase = chooseDatabasePath(null);

            if (selectedDatabase.length() == 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "No database was selected. "
                                + "The program will close.",
                        "Boss Database System",
                        JOptionPane.INFORMATION_MESSAGE
                );

                return;
            }

            EnemyGUI gui = new EnemyGUI(selectedDatabase);
            gui.setVisible(true);
        });
    }

    /**
     * Asks the user where the SQLite database is located.
     */
    private static String chooseDatabasePath(Component parent) {
        JFileChooser fileChooser = new JFileChooser();

        fileChooser.setDialogTitle(
                "Select or Create SQLite Database"
        );

        fileChooser.setSelectedFile(
                new File("sample-bosses.db")
        );

        fileChooser.setFileFilter(
                new FileNameExtensionFilter(
                        "SQLite Database (*.db, *.sqlite)",
                        "db",
                        "sqlite"
                )
        );

        int result = fileChooser.showSaveDialog(parent);

        if (result != JFileChooser.APPROVE_OPTION) {
            return "";
        }

        File selectedFile = fileChooser.getSelectedFile();
        String path = selectedFile.getAbsolutePath();
        String lowerPath = path.toLowerCase();

        if (!lowerPath.endsWith(".db")
                && !lowerPath.endsWith(".sqlite")) {
            path = path + ".db";
        }

        return path;
    }

    /**
     * Builds the main window.
     */
    private void buildWindow() {
        setTitle("Boss Database System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 660);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBackground(WINDOW_BACKGROUND);
        mainPanel.setBorder(
                new EmptyBorder(15, 15, 15, 15)
        );

        mainPanel.add(
                createTitlePanel(),
                BorderLayout.NORTH
        );

        mainPanel.add(
                createRosterPanel(),
                BorderLayout.WEST
        );

        mainPanel.add(
                createDetailsPanel(),
                BorderLayout.CENTER
        );

        mainPanel.add(
                createStatusPanel(),
                BorderLayout.SOUTH
        );

        setContentPane(mainPanel);
    }

    /**
     * Creates the title at the top of the window.
     */
    private JPanel createTitlePanel() {
        JPanel panel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        panel.setBackground(WINDOW_BACKGROUND);

        JLabel titleLabel =
                new JLabel("Boss Database System");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 27)
        );

        titleLabel.setForeground(WHITE);

        panel.add(titleLabel);

        return panel;
    }

    /**
     * Creates the enemy list and database buttons.
     */
    private JPanel createRosterPanel() {
        JPanel panel =
                new JPanel(new BorderLayout(10, 10));

        panel.setBackground(PANEL_BACKGROUND);
        panel.setPreferredSize(new Dimension(290, 480));
        panel.setBorder(createSectionBorder("ENEMY ROSTER"));

        enemyListModel = new DefaultListModel<String>();
        enemyList = new JList<String>(enemyListModel);

        enemyList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        enemyList.setBackground(PANEL_BACKGROUND);
        enemyList.setForeground(TEXT_COLOR);
        enemyList.setSelectionBackground(LIST_SELECTED);
        enemyList.setSelectionForeground(WHITE);
        enemyList.setFont(
                new Font("Arial", Font.PLAIN, 18)
        );

        enemyList.setFixedCellHeight(45);
        enemyList.setBorder(
                new EmptyBorder(8, 8, 8, 8)
        );

        enemyList.setCellRenderer(
                new DefaultListCellRenderer() {
                    @Override
                    public Component getListCellRendererComponent(
                            JList<?> list,
                            Object value,
                            int index,
                            boolean isSelected,
                            boolean cellHasFocus
                    ) {
                        JLabel label =
                                (JLabel) super
                                        .getListCellRendererComponent(
                                                list,
                                                value,
                                                index,
                                                isSelected,
                                                cellHasFocus
                                        );

                        label.setFont(
                                new Font(
                                        "Arial",
                                        Font.PLAIN,
                                        18
                                )
                        );

                        label.setForeground(TEXT_COLOR);
                        label.setOpaque(true);
                        label.setBorder(
                                new EmptyBorder(
                                        8,
                                        15,
                                        8,
                                        15
                                )
                        );

                        if (isSelected) {
                            label.setBackground(LIST_SELECTED);
                            label.setForeground(WHITE);

                            label.setBorder(
                                    BorderFactory
                                            .createCompoundBorder(
                                                    new LineBorder(
                                                            LIGHT_BLUE,
                                                            1
                                                    ),
                                                    new EmptyBorder(
                                                            7,
                                                            14,
                                                            7,
                                                            14
                                                    )
                                            )
                            );
                        } else {
                            label.setBackground(
                                    LIST_BACKGROUND
                            );
                        }

                        return label;
                    }
                }
        );

        enemyList.addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                loadSelectedEnemy();
            }
        });

        JScrollPane scrollPane =
                new JScrollPane(enemyList);

        scrollPane.setBorder(
                new LineBorder(LIGHT_BLUE, 1)
        );

        scrollPane.getViewport().setBackground(
                PANEL_BACKGROUND
        );

        JButton refreshButton = createButton(
                "Refresh",
                BUTTON_BLUE,
                LIGHT_BLUE
        );

        JButton databaseButton = createButton(
                "Change DB",
                BUTTON_PURPLE,
                LIGHT_BLUE
        );

        refreshButton.addActionListener(
                event -> refreshDatabase()
        );

        databaseButton.addActionListener(
                event -> changeDatabase()
        );

        JPanel databaseButtonPanel =
                new JPanel(new GridLayout(1, 2, 8, 0));

        databaseButtonPanel.setBackground(
                PANEL_BACKGROUND
        );

        databaseButtonPanel.add(refreshButton);
        databaseButtonPanel.add(databaseButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(
                databaseButtonPanel,
                BorderLayout.SOUTH
        );

        return panel;
    }

    /**
     * Creates the enemy information form.
     */
    private JPanel createDetailsPanel() {
        JPanel panel =
                new JPanel(new BorderLayout(10, 15));

        panel.setBackground(WINDOW_BACKGROUND);
        panel.setBorder(
                createSectionBorder("ENEMY DETAILS")
        );

        nameField = createTextField();
        gameAreaField = createTextField();
        healthField = createTextField();
        damageField = createTextField();
        speedField = createTextField();
        weaknessField = createTextField();
        rewardPointsField = createTextField();

        defeatedCheckBox =
                new JCheckBox("Enemy has been defeated");

        defeatedCheckBox.setBackground(
                WINDOW_BACKGROUND
        );

        defeatedCheckBox.setForeground(TEXT_COLOR);
        defeatedCheckBox.setFocusPainted(false);

        defeatedCheckBox.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        JPanel formPanel =
                new JPanel(new GridBagLayout());

        formPanel.setBackground(WINDOW_BACKGROUND);

        addFormItem(
                formPanel,
                "Name",
                nameField,
                0,
                0
        );

        addFormItem(
                formPanel,
                "Game Area",
                gameAreaField,
                1,
                0
        );

        addFormItem(
                formPanel,
                "Health (1-1000)",
                healthField,
                0,
                1
        );

        addFormItem(
                formPanel,
                "Damage (0-200)",
                damageField,
                1,
                1
        );

        addFormItem(
                formPanel,
                "Speed (0.0-50.0)",
                speedField,
                0,
                2
        );

        addFormItem(
                formPanel,
                "Weakness",
                weaknessField,
                1,
                2
        );

        addFormItem(
                formPanel,
                "Reward Points (0-99999)",
                rewardPointsField,
                0,
                3
        );

        addFormItem(
                formPanel,
                "Defeated Status",
                defeatedCheckBox,
                1,
                3
        );

        panel.add(formPanel, BorderLayout.NORTH);

        panel.add(
                createDifficultyAndButtonPanel(),
                BorderLayout.CENTER
        );

        return panel;
    }

    /**
     * Creates a styled text field.
     */
    private JTextField createTextField() {
        JTextField field = new JTextField();

        field.setBackground(FIELD_BACKGROUND);
        field.setForeground(TEXT_COLOR);
        field.setCaretColor(WHITE);
        field.setSelectionColor(LIST_SELECTED);
        field.setSelectedTextColor(WHITE);

        field.setFont(
                new Font("Arial", Font.PLAIN, 16)
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(LIGHT_BLUE, 1),
                        new EmptyBorder(7, 9, 7, 9)
                )
        );

        return field;
    }

    /**
     * Adds one label and input component to the form.
     */
    private void addFormItem(
            JPanel panel,
            String labelText,
            JComponent component,
            int sectionColumn,
            int row
    ) {
        int startingColumn = sectionColumn * 2;

        GridBagConstraints labelConstraints =
                new GridBagConstraints();

        labelConstraints.gridx = startingColumn;
        labelConstraints.gridy = row;
        labelConstraints.insets =
                new Insets(8, 8, 4, 8);

        labelConstraints.anchor =
                GridBagConstraints.WEST;

        JLabel label = new JLabel(labelText);
        label.setForeground(TEXT_COLOR);

        label.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        panel.add(label, labelConstraints);

        GridBagConstraints fieldConstraints =
                new GridBagConstraints();

        fieldConstraints.gridx = startingColumn + 1;
        fieldConstraints.gridy = row;
        fieldConstraints.insets =
                new Insets(8, 0, 4, 15);

        fieldConstraints.fill =
                GridBagConstraints.HORIZONTAL;

        fieldConstraints.weightx = 1.0;

        component.setPreferredSize(
                new Dimension(170, 36)
        );

        panel.add(component, fieldConstraints);
    }

    /**
     * Creates the difficulty display and action buttons.
     */
    private JPanel createDifficultyAndButtonPanel() {
        JPanel panel =
                new JPanel(new BorderLayout(10, 15));

        panel.setBackground(WINDOW_BACKGROUND);

        JPanel difficultyPanel = new JPanel();

        difficultyPanel.setLayout(
                new BoxLayout(
                        difficultyPanel,
                        BoxLayout.Y_AXIS
                )
        );

        difficultyPanel.setBackground(
                WINDOW_BACKGROUND
        );

        TitledBorder difficultyBorder =
                BorderFactory.createTitledBorder(
                        new LineBorder(RED, 2),
                        "DIFFICULTY"
                );

        difficultyBorder.setTitleColor(RED);

        difficultyBorder.setTitleFont(
                new Font("Arial", Font.BOLD, 14)
        );

        difficultyPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        difficultyBorder,
                        new EmptyBorder(10, 15, 10, 15)
                )
        );

        difficultyLabel =
                new JLabel("Difficulty score: --");

        difficultyLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        difficultyLabel.setForeground(GREEN);

        difficultyLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        ratingLabel = new JLabel("Rating: --");

        ratingLabel.setFont(
                new Font("Arial", Font.BOLD, 19)
        );

        ratingLabel.setForeground(RED);

        ratingLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        difficultyPanel.add(
                Box.createVerticalStrut(10)
        );

        difficultyPanel.add(difficultyLabel);

        difficultyPanel.add(
                Box.createVerticalStrut(9)
        );

        difficultyPanel.add(ratingLabel);

        difficultyPanel.add(
                Box.createVerticalStrut(10)
        );

        JButton addButton = createButton(
                "Add",
                BUTTON_BLUE,
                LIGHT_BLUE
        );

        JButton updateButton = createButton(
                "Update",
                BUTTON_PURPLE,
                LIGHT_BLUE
        );

        JButton deleteButton = createButton(
                "Delete",
                BUTTON_PURPLE,
                RED
        );

        JButton calculateButton = createButton(
                "Calculate",
                BUTTON_BLUE,
                WHITE
        );

        JButton clearButton = createButton(
                "Clear",
                new Color(38, 48, 108),
                LIGHT_BLUE
        );

        JButton exitButton = createButton(
                "Exit",
                new Color(120, 20, 55),
                RED
        );

        addButton.addActionListener(
                event -> addEnemy()
        );

        updateButton.addActionListener(
                event -> updateEnemy()
        );

        deleteButton.addActionListener(
                event -> deleteEnemy()
        );

        calculateButton.addActionListener(
                event -> calculateDifficulty()
        );

        clearButton.addActionListener(
                event -> clearForm()
        );

        exitButton.addActionListener(
                event -> exitProgram()
        );

        JPanel buttonPanel =
                new JPanel(new GridLayout(1, 6, 8, 0));

        buttonPanel.setBackground(WINDOW_BACKGROUND);
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        panel.add(
                difficultyPanel,
                BorderLayout.CENTER
        );

        panel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        return panel;
    }

    /**
     * Creates a styled button.
     */
    private JButton createButton(
            String text,
            Color backgroundColor,
            Color borderColor
    ) {
        JButton button = new JButton(text);

        button.setBackground(backgroundColor);
        button.setForeground(WHITE);

        button.setFont(
                new Font("Arial", Font.BOLD, 16)
        );

        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setBorder(
                BorderFactory.createCompoundBorder(
                        new LineBorder(borderColor, 2),
                        new EmptyBorder(8, 12, 8, 12)
                )
        );

        return button;
    }

    /**
     * Creates a border with a title.
     */
    private Border createSectionBorder(String title) {
        TitledBorder border =
                BorderFactory.createTitledBorder(
                        new LineBorder(LIGHT_BLUE, 1),
                        title
                );

        border.setTitleColor(LIGHT_BLUE);

        border.setTitleFont(
                new Font("Arial", Font.BOLD, 16)
        );

        return BorderFactory.createCompoundBorder(
                border,
                new EmptyBorder(5, 5, 5, 5)
        );
    }

    /**
     * Creates the message bar at the bottom.
     */
    private JPanel createStatusPanel() {
        JPanel panel =
                new JPanel(new BorderLayout());

        panel.setBackground(PANEL_BACKGROUND);
        panel.setBorder(
                new LineBorder(LIGHT_BLUE, 1)
        );

        statusLabel = new JLabel("Ready.");
        statusLabel.setForeground(TEXT_COLOR);

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        statusLabel.setBorder(
                new EmptyBorder(7, 10, 7, 10)
        );

        panel.add(statusLabel, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Adds a new enemy to SQLite.
     */
    private void addEnemy() {
        try {
            Enemy enemy = readEnemyFromForm();
            boolean success = manager.addEnemy(enemy);

            if (success) {
                refreshEnemyList();
                selectEnemyInList(enemy.getName());
                setStatus(manager.getLastMessage());
            } else {
                showError(manager.getLastMessage());
            }

        } catch (IllegalArgumentException error) {
            showError(error.getMessage());
        }
    }

    /**
     * Updates the selected database record.
     */
    private void updateEnemy() {
        String selectedName =
                enemyList.getSelectedValue();

        if (selectedName == null) {
            showError(
                    "Select an enemy from the roster "
                            + "before updating."
            );

            return;
        }

        try {
            Enemy updatedEnemy = readEnemyFromForm();

            boolean success = manager.updateEnemy(
                    selectedName,
                    updatedEnemy
            );

            if (success) {
                refreshEnemyList();

                selectEnemyInList(
                        updatedEnemy.getName()
                );

                showDifficulty(updatedEnemy);
                setStatus(manager.getLastMessage());
            } else {
                showError(manager.getLastMessage());
            }

        } catch (IllegalArgumentException error) {
            showError(error.getMessage());
        }
    }

    /**
     * Deletes the selected database record.
     */
    private void deleteEnemy() {
        String selectedName =
                enemyList.getSelectedValue();

        if (selectedName == null) {
            showError(
                    "Select an enemy from the roster "
                            + "before deleting."
            );

            return;
        }

        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to remove "
                        + selectedName + "?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (choice != JOptionPane.YES_OPTION) {
            setStatus("Delete cancelled.");
            return;
        }

        boolean success =
                manager.removeEnemyByName(selectedName);

        if (success) {
            refreshEnemyList();
            clearForm();
            setStatus(manager.getLastMessage());
        } else {
            showError(manager.getLastMessage());
        }
    }

    /**
     * Calculates difficulty using the values in the form.
     */
    private void calculateDifficulty() {
        try {
            Enemy enemy = readEnemyFromForm();
            showDifficulty(enemy);

            setStatus(
                    "Difficulty calculated for "
                            + enemy.getName() + "."
            );

        } catch (IllegalArgumentException error) {
            showError(error.getMessage());
        }
    }

    /**
     * Reads all enemy values from the form.
     */
    private Enemy readEnemyFromForm() {
        String name = nameField.getText().trim();

        String gameArea =
                gameAreaField.getText().trim();

        String weakness =
                weaknessField.getText().trim();

        if (!Enemy.isValidText(name)) {
            throw new IllegalArgumentException(
                    "Name must contain 1-30 characters "
                            + "and cannot contain |."
            );
        }

        if (!Enemy.isValidText(gameArea)) {
            throw new IllegalArgumentException(
                    "Game area must contain 1-30 characters "
                            + "and cannot contain |."
            );
        }

        if (!Enemy.isValidText(weakness)) {
            throw new IllegalArgumentException(
                    "Weakness must contain 1-30 characters "
                            + "and cannot contain |."
            );
        }

        int health = readIntegerField(
                healthField,
                "Health",
                Enemy.MIN_HEALTH,
                Enemy.MAX_HEALTH
        );

        int damage = readIntegerField(
                damageField,
                "Damage",
                Enemy.MIN_DAMAGE,
                Enemy.MAX_DAMAGE
        );

        double speed = readDoubleField(
                speedField,
                "Speed",
                Enemy.MIN_SPEED,
                Enemy.MAX_SPEED
        );

        int rewardPoints = readIntegerField(
                rewardPointsField,
                "Reward points",
                Enemy.MIN_REWARD_POINTS,
                Enemy.MAX_REWARD_POINTS
        );

        boolean defeated =
                defeatedCheckBox.isSelected();

        return new Enemy(
                name,
                gameArea,
                health,
                damage,
                speed,
                weakness,
                rewardPoints,
                defeated
        );
    }

    /**
     * Reads and validates a whole number from a text field.
     */
    private int readIntegerField(
            JTextField field,
            String fieldName,
            int minimum,
            int maximum
    ) {
        String text = field.getText().trim();

        try {
            int number = Integer.parseInt(text);

            if (number < minimum || number > maximum) {
                throw new IllegalArgumentException(
                        fieldName
                                + " must be a whole number from "
                                + minimum
                                + " to "
                                + maximum
                                + "."
                );
            }

            return number;

        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(
                    fieldName
                            + " must be a whole number from "
                            + minimum
                            + " to "
                            + maximum
                            + "."
            );
        }
    }

    /**
     * Reads and validates a decimal number from a text field.
     */
    private double readDoubleField(
            JTextField field,
            String fieldName,
            double minimum,
            double maximum
    ) {
        String text = field.getText().trim();

        try {
            double number =
                    Double.parseDouble(text);

            if (number < minimum || number > maximum) {
                throw new IllegalArgumentException(
                        fieldName
                                + " must be a decimal number from "
                                + minimum
                                + " to "
                                + maximum
                                + "."
                );
            }

            return number;

        } catch (NumberFormatException error) {
            throw new IllegalArgumentException(
                    fieldName
                            + " must be a decimal number from "
                            + minimum
                            + " to "
                            + maximum
                            + "."
            );
        }
    }

    /**
     * Puts the selected database record into the form.
     */
    private void loadSelectedEnemy() {
        String selectedName =
                enemyList.getSelectedValue();

        if (selectedName == null) {
            return;
        }

        Enemy enemy =
                manager.findEnemyByName(selectedName);

        if (enemy == null) {
            showError(
                    "The selected enemy could not be found."
            );

            return;
        }

        nameField.setText(enemy.getName());

        gameAreaField.setText(
                enemy.getGameArea()
        );

        healthField.setText(
                String.valueOf(enemy.getHealth())
        );

        damageField.setText(
                String.valueOf(enemy.getDamage())
        );

        speedField.setText(
                String.valueOf(enemy.getSpeed())
        );

        weaknessField.setText(
                enemy.getWeakness()
        );

        rewardPointsField.setText(
                String.valueOf(enemy.getRewardPoints())
        );

        defeatedCheckBox.setSelected(
                enemy.isDefeated()
        );

        showDifficulty(enemy);

        setStatus(
                "Selected enemy: " + enemy.getName()
        );
    }

    /**
     * Displays the enemy difficulty and rating.
     */
    private void showDifficulty(Enemy enemy) {
        String scoreText = formatDifficultyScore(
                enemy.calculateDifficultyScore()
        );

        difficultyLabel.setText(
                enemy.getName()
                        + " difficulty: "
                        + scoreText
        );

        ratingLabel.setText(
                "Rating: "
                        + enemy.getDifficultyRating()
                        .toUpperCase()
        );
    }

    /**
     * Removes the decimal part when a score is a whole number.
     */
    private String formatDifficultyScore(double score) {
        if (score == Math.floor(score)) {
            return String.valueOf((int) score);
        }

        return String.format("%.1f", score);
    }

    /**
     * Reads the newest enemy records from SQLite.
     */
    private void refreshEnemyList() {
        enemyListModel.clear();

        ArrayList<Enemy> enemies =
                manager.getAllEnemies();

        for (Enemy enemy : enemies) {
            enemyListModel.addElement(
                    enemy.getName()
            );
        }
    }

    /**
     * Refreshes the records without changing database files.
     */
    private void refreshDatabase() {
        String selectedName =
                enemyList.getSelectedValue();

        refreshEnemyList();

        if (selectedName != null) {
            selectEnemyInList(selectedName);
        }

        setStatus(manager.getLastMessage());
    }

    /**
     * Lets the user select a different SQLite file.
     */
    private void changeDatabase() {
        String selectedDatabase =
                chooseDatabasePath(this);

        if (selectedDatabase.length() == 0) {
            setStatus("Database change cancelled.");
            return;
        }

        databasePath = selectedDatabase;

        EnemySqlRepository repository =
                new EnemySqlRepository(databasePath);

        manager = new EnemyManager(repository);

        clearForm();
        refreshEnemyList();

        setStatus(
                "Database changed to: " + databasePath
        );
    }

    /**
     * Selects an enemy in the roster.
     */
    private void selectEnemyInList(String name) {
        for (
                int i = 0;
                i < enemyListModel.size();
                i++
        ) {
            String currentName =
                    enemyListModel.getElementAt(i);

            if (currentName.equalsIgnoreCase(name)) {
                enemyList.setSelectedIndex(i);
                enemyList.ensureIndexIsVisible(i);
                return;
            }
        }
    }

    /**
     * Clears the form fields.
     */
    private void clearForm() {
        enemyList.clearSelection();

        nameField.setText("");
        gameAreaField.setText("");
        healthField.setText("");
        damageField.setText("");
        speedField.setText("");
        weaknessField.setText("");
        rewardPointsField.setText("");
        defeatedCheckBox.setSelected(false);

        difficultyLabel.setText(
                "Difficulty score: --"
        );

        ratingLabel.setText("Rating: --");

        setStatus("Form cleared.");
    }

    /**
     * Shows a normal status message.
     */
    private void setStatus(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(TEXT_COLOR);
    }

    /**
     * Shows an error message.
     */
    private void showError(String message) {
        statusLabel.setText(message);
        statusLabel.setForeground(RED);

        JOptionPane.showMessageDialog(
                this,
                message,
                "Boss Database System",
                JOptionPane.ERROR_MESSAGE
        );
    }

    /**
     * Closes the program after asking for confirmation.
     */
    private void exitProgram() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to exit?",
                "Exit Boss Database System",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
            System.exit(0);
        } else {
            setStatus("Exit cancelled.");
        }
    }
}
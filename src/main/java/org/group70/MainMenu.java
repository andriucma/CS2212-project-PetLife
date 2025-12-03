package org.group70;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.Timer;

/**
 * @author Anthony Stefaunto, Campbell Carlisle
 * <p>
 * This class represents the main menu or main gameplay screen. This essentially
 * where all user actions to the pet are controlled, including feeding,
 * restoring the pets health, and navigating to arcade games.
 * </p>
 */
public class MainMenu extends JFrame implements KeyListener {

    private final Pet pet;
    private final JFrame frame;
    private JPanel statsPanel;
    private Timer statsTimer;
    private JProgressBar healthBar;
    private JProgressBar sleepBar;
    private JProgressBar fullnessBar;
    private JProgressBar happinessBar;
    private JLabel scoreLabel;
    private JPanel inventoryPanel;
    private JLabel petSprite;
    private Timer flipTimer;
    private boolean isFlipped = false;
    private JButton[] commandButtons;
    private double minsPlayed = 0;
    private Boolean paused = false;

    /**
     * Constructor. Initialize the pet and JPanels.
     *
     * @param pet The user's pet.
     */
    public MainMenu(Pet pet) {
        this.pet = pet;
        this.frame = this;
        initialize();
    }

    /**
     * Intialzies the Jframe and the logic of the code
     */
    private void initialize() {
        setTitle("Pet Life - " + pet.getName() + " the " + pet.getType());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        /**
         * Add key listener
         */
        addKeyListener(this);
        setFocusable(true);

        /**
         * create main layout
         */
        setLayout(new BorderLayout());

        /**
         * Initialize petSprite first
         */
        petSprite = new JLabel();
        updatePetSprite(false);

        /**
         * Pet sprite panel with centered layout and padding
         */
        JPanel petPanel = new JPanel(new GridBagLayout());
        petPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        petPanel.add(petSprite);
        add(petPanel, BorderLayout.CENTER);

        /**
         * Stats panel
         */
        statsPanel = new JPanel();
        statsPanel.setLayout(new BoxLayout(statsPanel, BoxLayout.Y_AXIS));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        /**
         * Initialize progress bars
         */
        healthBar = createProgressBar("Health");
        sleepBar = createProgressBar("Sleep");
        fullnessBar = createProgressBar("Fullness");
        happinessBar = createProgressBar("Happiness");
        scoreLabel = new JLabel("Score: 0");

        /**
         * Add progress bars to stats panel
         */
        statsPanel.add(new JLabel("Health:"));
        statsPanel.add(healthBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Sleep:"));
        statsPanel.add(sleepBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Fullness:"));
        statsPanel.add(fullnessBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(new JLabel("Happiness:"));
        statsPanel.add(happinessBar);
        statsPanel.add(Box.createVerticalStrut(5));
        statsPanel.add(scoreLabel);

        add(statsPanel, BorderLayout.EAST);

        /**
         * commands panel (bottom)
         */
        JPanel commandsPanel = createCommandsPanel();
        add(commandsPanel, BorderLayout.SOUTH);

        /**
         * start timer to update stats
         */
        statsTimer = new Timer(2000, e -> updateStats());
        statsTimer.start();

        /**
         * Start flip animation timer
         */
        flipTimer = new Timer(5000, e -> {
            isFlipped = true;
            updatePetSprite(true);
            new Timer(1000, ev -> {
                isFlipped = false;
                updatePetSprite(false);
                ((Timer) ev.getSource()).stop();
            }).start();
        });
        flipTimer.start();

        setVisible(true);
    }

    private JPanel createStatsPanel() {
        JPanel panel = new JPanel(new GridLayout(2, 4, 10, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // create progress bars
        healthBar = createProgressBar("Health");
        sleepBar = createProgressBar("Sleep");
        fullnessBar = createProgressBar("Fullness");
        happinessBar = createProgressBar("Happiness");

        // add labels and bars
        panel.add(new JLabel("Health:"));
        panel.add(new JLabel("Sleep:"));
        panel.add(new JLabel("Fullness:"));
        panel.add(new JLabel("Happiness:"));

        panel.add(healthBar);
        panel.add(sleepBar);
        panel.add(fullnessBar);
        panel.add(happinessBar);

        return panel;
    }

    private JProgressBar createProgressBar(String name) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setStringPainted(true);
        bar.setString(name);
        return bar;
    }

    /**
     * creates the panel that will contain the comands
     */
    private JPanel createCommandsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // command buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout());

        JButton sleepBtn = new JButton("Sleep");
        JButton feedBtn = new JButton("Feed");
        JButton giftBtn = new JButton("Give Gift");
        JButton vetBtn = new JButton("Vet");
        JButton playBtn = new JButton("Play");
        JButton exerciseBtn = new JButton("Exercise");
        JButton arcadeBtn = new JButton("Arcade");
        JButton menuBtn = new JButton("Main Menu");
        JButton pauseBtn = new JButton("Pause");
        JButton saveBtn = new JButton("Save");

        /**
         * Add tooltips for shortcuts
         */
        sleepBtn.setToolTipText("Shortcut: S");
        feedBtn.setToolTipText("Shortcut: F");
        giftBtn.setToolTipText("Shortcut: G");
        vetBtn.setToolTipText("Shortcut: V");
        playBtn.setToolTipText("Shortcut: P");
        exerciseBtn.setToolTipText("Shortcut: E");
        arcadeBtn.setToolTipText("Shortcut: A");
        menuBtn.setToolTipText("Shortcut: ESC");
        pauseBtn.setToolTipText("Shortcut: Ctrl+P");
        saveBtn.setToolTipText("Shortcut: Ctrl+S");

        /**
         * add action listeners
         */
        sleepBtn.addActionListener(e -> commandSleep());
        feedBtn.addActionListener(e -> commandFeed());
        giftBtn.addActionListener(e -> commandGift());
        vetBtn.addActionListener(e -> commandVet());
        playBtn.addActionListener(e -> commandPlay());
        exerciseBtn.addActionListener(e -> commandExercise());
        arcadeBtn.addActionListener(e -> showArcadeScreen());
        menuBtn.addActionListener(e -> returnToMainMenu());
        pauseBtn.addActionListener(e -> commandPause());
        saveBtn.addActionListener(e -> saveGame());

        /**
         * remove focusable from each button
         */
        sleepBtn.setFocusable(false);
        feedBtn.setFocusable(false);
        giftBtn.setFocusable(false);
        vetBtn.setFocusable(false);
        playBtn.setFocusable(false);
        exerciseBtn.setFocusable(false);
        arcadeBtn.setFocusable(false);
        menuBtn.setFocusable(false);
        pauseBtn.setFocusable(false);
        saveBtn.setFocusable(false);

        /**
         * add buttons to panel
         */
        buttonPanel.add(saveBtn);
        buttonPanel.add(pauseBtn);
        buttonPanel.add(sleepBtn);
        buttonPanel.add(feedBtn);
        buttonPanel.add(giftBtn);
        buttonPanel.add(vetBtn);
        buttonPanel.add(playBtn);
        buttonPanel.add(exerciseBtn);
        buttonPanel.add(arcadeBtn);
        buttonPanel.add(menuBtn);

        panel.add(buttonPanel, BorderLayout.CENTER);

        /**
         * create inventory panel
         */
        inventoryPanel = new JPanel();
        updateInventoryDisplay();
        panel.add(inventoryPanel, BorderLayout.NORTH);

        /**
         * Store buttons for state management
         */
        this.commandButtons = new JButton[]{
            sleepBtn, feedBtn, giftBtn, vetBtn, playBtn, exerciseBtn, arcadeBtn, pauseBtn
        };

        return panel;
    }

    /**
     * Updates the inventory to show the correct amount of items
     */
    public void updateInventoryDisplay() {
        inventoryPanel.removeAll();
        inventoryPanel.setBorder(BorderFactory.createTitledBorder("Inventory"));

        for (Map.Entry<Item, Integer> entry : pet.getInventory().getItems().entrySet()) {
            JLabel itemLabel = new JLabel(entry.getKey().name() + ": " + entry.getValue());
            inventoryPanel.add(itemLabel);
        }

        inventoryPanel.revalidate();
        inventoryPanel.repaint();
    }

    private void showInventoryDialog(String type) {
        JDialog dialog = new JDialog(this, "Select " + type, true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));

        Map<Item, Integer> items = pet.getInventory().getItems();
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            Item item = entry.getKey();
            if ((type.equals("food") && item instanceof Food)
                    || (type.equals("gift") && item instanceof Gift)) {

                JPanel itemPanel = new JPanel();
                itemPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

                JButton useButton = new JButton("Use " + item.name());
                JLabel countLabel = new JLabel("(" + entry.getValue() + ")");

                useButton.addActionListener(e -> {
                    if (pet.getInventory().useItem(item)) {
                        updateInventoryDisplay();
                        dialog.dispose();
                    }
                });

                itemPanel.add(useButton);
                itemPanel.add(countLabel);
                dialog.add(itemPanel);
            }
        }

        JButton cancelButton = new JButton("Cancel");
        cancelButton.addActionListener(e -> dialog.dispose());
        dialog.add(cancelButton);

        dialog.pack();
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    /**
     * updates the stats of the pet
     */
    void updateStats() {
        /**
         * If game is paused, only update visual elements without changing stats
         */
        if (paused) {
            /**
             * Update progress bars
             */
            healthBar.setValue(pet.getHealth());
            sleepBar.setValue(pet.getSleep());
            fullnessBar.setValue(pet.getHunger());
            happinessBar.setValue(pet.getHappiness());
            scoreLabel.setText("Score: " + pet.getScore());

            updateProgressBarColors();

            /**
             * Update pet sprite based on current state
             */
            updatePetSprite(false);

            /**
             * Force revalidation and repainting of statsPanel
             */
            statsPanel.revalidate();
            statsPanel.repaint();
            return;
        }

        /**
         * Tracks the mins played
         */
        minsPlayed += 0.008;
        if (minsPlayed / 1 >= 1) {
            ParentalControls.updateSession(1);
            minsPlayed -= 1;
        }
        pet.updateScore(1);
        /**
         * Update progress bars
         */
        healthBar.setValue(pet.getHealth());
        sleepBar.setValue(pet.getSleep());
        fullnessBar.setValue(pet.getHunger());
        happinessBar.setValue(pet.getHappiness());
        scoreLabel.setText("Score: " + pet.getScore());

        updateProgressBarColors();

        /**
         * Update pet sprite based on current state
         */
        updatePetSprite(false);

        /**
         * Force revalidation and repainting of statsPanel so visual updates
         * occur immediately
         */
        statsPanel.revalidate();
        statsPanel.repaint();

        /**
         * Handle state transitions and stat updates
         */
        if (pet.getState() != Pet.PetState.DEAD) {
            /**
             * Handle sleep state
             */
            if (pet.getSleep() <= 0 && pet.getState() != Pet.PetState.SLEEPING) {
                pet.setState(Pet.PetState.SLEEPING);
                /**
                 * Health penalty for sleep deprivation
                 */
                pet.setHealth(Math.max(0, pet.getHealth() - 20));
                JOptionPane.showMessageDialog(this, pet.getName() + " is too tired and has fallen asleep!");
            }

            /**
             * Handle hungry state
             */
            if (pet.getHunger() <= 0 && pet.getState() != Pet.PetState.HUNGRY) {
                pet.setState(Pet.PetState.HUNGRY);
                JOptionPane.showMessageDialog(this, pet.getName() + " is hungry!");
            }

            /**
             * Handle angry state
             */
            if (pet.getHappiness() <= 0 && pet.getState() != Pet.PetState.ANGRY) {
                pet.setState(Pet.PetState.ANGRY);
                JOptionPane.showMessageDialog(this, pet.getName() + " is angry!");
            }

            /**
             * Handle death state
             */
            if (pet.getHealth() <= 0) {
                pet.setState(Pet.PetState.DEAD);
                JOptionPane.showMessageDialog(this, pet.getName() + " has died! Game Over!");
            }

            /**
             * Update stats based on current state
             */
            switch (pet.getState()) {
                case SLEEPING:
                    /**
                     * Increase sleep while sleeping
                     */
                    pet.setSleep(Math.min(pet.getMaxSleep(), pet.getSleep() + 5));
                    /**
                     * Decay other stats while sleeping
                     */
                    pet.setHunger(Math.max(0, (int) (pet.getHunger() - pet.getType().getHungerDecayRate())));
                    pet.setHappiness(Math.max(0, (int) (pet.getHappiness() - pet.getType().getHappinessDecayRate())));
                    break;
                case HUNGRY:
                    /**
                     * Increased happiness decay and health loss while hungry
                     */
                    pet.setHappiness(Math.max(0, (int) (pet.getHappiness() - pet.getType().getHappinessDecayRate() * 2)));
                    pet.setHealth(Math.max(0, pet.getHealth() - 5));
                    /**
                     * Exit hungry state if hunger is above 0
                     */
                    if (pet.getHunger() > 0) {
                        pet.setState(Pet.PetState.NORMAL);
                        JOptionPane.showMessageDialog(this, pet.getName() + " is no longer hungry!");
                    }
                    break;
                case ANGRY:
                    /**
                     * Increased health loss while angry
                     */
                    pet.setHealth(Math.max(0, pet.getHealth() - 3));
                    /**
                     * Exit angry state if happiness is above half max
                     */
                    if (pet.getHappiness() >= pet.getMaxHappiness() / 2) {
                        pet.setState(Pet.PetState.NORMAL);
                        JOptionPane.showMessageDialog(this, pet.getName() + " is no longer angry!");
                    }
                    break;
                case NORMAL:
                    /**
                     * Normal stat decay
                     */
                    pet.setSleep(Math.max(0, (int) (pet.getSleep() - pet.getType().getSleepDecayRate())));
                    pet.setHunger(Math.max(0, (int) (pet.getHunger() - pet.getType().getHungerDecayRate())));
                    pet.setHappiness(Math.max(0, (int) (pet.getHappiness() - pet.getType().getHappinessDecayRate())));
                    break;
            }
        }

        /**
         * Update button states based on current pet state
         */
        updateButtonStates();
    }

    /**
     * updates the button states
     */
    private void updateButtonStates() {
        if (pet.getState() == Pet.PetState.DEAD) {
            /**
             * When pet is dead, only enable save and main menu buttons
             */
            for (JButton button : commandButtons) {
                button.setEnabled(false);
            }
        } else if (pet.getState() == Pet.PetState.SLEEPING) {
            /**
             * When pet is sleeping, only enable sleep button
             */
            for (JButton button : commandButtons) {
                button.setEnabled(button.getText().equals("Sleep"));
            }
        } else if (pet.getState() == Pet.PetState.ANGRY) {
            /**
             * When pet is angry, only enable happiness-increasing commands
             */
            for (JButton button : commandButtons) {
                String text = button.getText();
                button.setEnabled(text.equals("Play") || text.equals("Give Gift"));
            }
        } else if (paused) {
            /**
             * When pet is sleeping, only enable pause button
             */
            for (JButton button : commandButtons) {
                String text = button.getText();
                button.setEnabled(text.equals("Pause"));
            }
        } else {
            /**
             * Normal state - enable all buttons
             */
            for (JButton button : commandButtons) {
                button.setEnabled(true);
            }
        }
    }

    private void updatePetSprite(boolean flipped) {
        String spritePath = pet.getSpritePath();
        ImageIcon originalIcon = new ImageIcon(getClass().getResource(spritePath));

        /**
         * Wait for the image to load
         */
        while (originalIcon.getImageLoadStatus() != java.awt.MediaTracker.COMPLETE) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                break;
            }
        }
        int targetWidth = 300;
        int targetHeight = (int) (targetWidth * (double) originalIcon.getIconHeight() / originalIcon.getIconWidth());
        Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);

        java.awt.MediaTracker tracker = new java.awt.MediaTracker(this);
        tracker.addImage(scaledImage, 0);
        try {
            tracker.waitForID(0);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        if (flipped) {
            scaledImage = flipImage(scaledImage);
        }

        petSprite.setIcon(new ImageIcon(scaledImage));
    }

    /**
     * Handles the movement of the image
     *
     * @param image is the image that will be loaded
     */
    private Image flipImage(Image image) {
        /**
         * Ensure image is loaded
         */
        java.awt.MediaTracker tracker = new java.awt.MediaTracker(this);
        tracker.addImage(image, 0);
        try {
            tracker.waitForID(0);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        int width = image.getWidth(null);
        int height = image.getHeight(null);

        if (width <= 0 || height <= 0) {
            /**
             * Return original image if dimensions are invalid
             */
            return image;
        }

        java.awt.image.BufferedImage bufferedImage = new java.awt.image.BufferedImage(
                width,
                height,
                java.awt.image.BufferedImage.TYPE_INT_ARGB
        );

        java.awt.Graphics2D g = bufferedImage.createGraphics();
        g.drawImage(image, width, 0, -width, height, null);
        g.dispose();

        return bufferedImage;
    }

    /**
     * command methods
     */
    private void commandSleep() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }

        if (pet.getState() == Pet.PetState.SLEEPING) {
            pet.wakeUp();
            JOptionPane.showMessageDialog(this, pet.getName() + " has woken up!");
        } else if (pet.isSleepAvailable()) {
            pet.goToBed();
            JOptionPane.showMessageDialog(this, pet.getName() + " is now sleeping.");
        } else {
            JOptionPane.showMessageDialog(this, pet.getName() + " needs to wait before sleeping again!");
        }
    }

    /**
     * Handles the feed command
     */
    private void commandFeed() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }

        /**
         * Filter only food items
         */
        Object[] foodItems = pet.getInventory().getItems().keySet().stream()
                .filter(item -> item instanceof Food)
                .toArray();

        if (foodItems.length == 0) {
            JOptionPane.showMessageDialog(frame, "No food available!");
            return;
        }

        /**
         * Create a custom list cell renderer for food items
         */
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Food) {
                    Food food = (Food) value;
                    setText(String.format("%s (+%d Hunger, +%d Happiness, +%d Health)",
                            food.name(),
                            food.hungerRestore(),
                            food.happinessRestore(),
                            food.healthRestore()));
                }
                return this;
            }
        };

        JComboBox<Object> comboBox = new JComboBox<>(foodItems);
        comboBox.setRenderer(renderer);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Select food to feed your pet:"));
        panel.add(comboBox);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Feed Pet",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            Food selectedFood = (Food) comboBox.getSelectedItem();
            if (selectedFood != null && pet.getInventory().useItem(selectedFood)) {
                pet.useItem(selectedFood);
                JOptionPane.showMessageDialog(frame, pet.getName() + " enjoyed the " + selectedFood.name() + "!");
                updateInventoryDisplay();
                updateStats();
            }
        }
    }

    /**
     * Handles the gift command
     */
    private void commandGift() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }

        /**
         * Filter only gift items
         */
        Object[] giftItems = pet.getInventory().getItems().keySet().stream()
                .filter(item -> item instanceof Gift)
                .toArray();

        if (giftItems.length == 0) {
            JOptionPane.showMessageDialog(frame, "No gifts available!");
            return;
        }

        /**
         * Create a custom list cell renderer for gift items
         */
        DefaultListCellRenderer renderer = new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int index, boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Gift) {
                    Gift gift = (Gift) value;
                    setText(String.format("%s (+%d Happiness, +%d Health)",
                            gift.name(),
                            gift.happinessRestore(),
                            gift.healthRestore()));
                }
                return this;
            }
        };

        JComboBox<Object> comboBox = new JComboBox<>(giftItems);
        comboBox.setRenderer(renderer);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Select a gift for your pet:"));
        panel.add(comboBox);

        int result = JOptionPane.showConfirmDialog(frame, panel, "Give Gift",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            Gift selectedGift = (Gift) comboBox.getSelectedItem();
            if (selectedGift != null && pet.getInventory().useItem(selectedGift)) {
                pet.useItem(selectedGift);
                JOptionPane.showMessageDialog(frame, pet.getName() + " loved the " + selectedGift.name() + "!");
                updateInventoryDisplay();
                updateStats();
            }
        }
    }

    /**
     * Handles the vet command
     */
    private void commandVet() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }

        if (!pet.vetAvailable) {
            JOptionPane.showMessageDialog(this, "The vet is not available right now. Try again later!");
            return;
        }

        pet.takeToVet();
        pet.vetAvailable = false;
        JOptionPane.showMessageDialog(this, pet.getName() + " has been treated by the vet!");

        /**
         * Start a timer to make vet available again after 5 minutes
         */
        Timer vetTimer = new Timer(300000, e -> {
            pet.vetAvailable = true;
            ((Timer) e.getSource()).stop();
        });
        vetTimer.start();
    }

    /**
     * Handles the play command
     */
    private void commandPlay() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        if (!pet.playAvailable) {
            JOptionPane.showMessageDialog(this, pet.getName() + " is to tired to play right now try again later!");
            return;
        }
        pet.setHappiness(pet.getHappiness() + 30);
        pet.playAvailable = false;
        Timer playTimer = new Timer(300000, e -> {
            pet.vetAvailable = true;
            ((Timer) e.getSource()).stop();
        });
        playTimer.start();
        pet.updateScore(100);
        JOptionPane.showMessageDialog(this, pet.getName() + " is happy you played with him!");
    }

    /**
     * Handles the exersice command
     */
    private void commandExercise() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (pet.getState() == Pet.PetState.DEAD) {
            return;
        }
        pet.updateScore(100);
        pet.exercise();
        JOptionPane.showMessageDialog(this, pet.getName() + " got some exercise!");
    }

    /**
     * Pulls up the arcade screen
     */
    private void showArcadeScreen() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        /**
         * Stop the timers to prevent updates while arcade is open
         */
        statsTimer.stop();
        flipTimer.stop();

        /**
         * Hide the main menu
         */
        setVisible(false);

        /**
         * Create and show the arcade
         */
        new Arcade(pet, this);

        /**
         * When arcade is closed, restart timers and show main menu
         */
        statsTimer.start();
        flipTimer.start();
    }

    /**
     * handles returning to the main menu
     */
    private void returnToMainMenu() {
        statsTimer.stop();
        dispose();
        new Start();
    }

    /**
     * handles saving the game
     */
    private void saveGame() {
        Object[] options = {"Save 1", "Save 2", "Save 3"};
        String selected = (String) JOptionPane.showInputDialog(
                frame,
                "Choose a save slot:",
                "Save Game",
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]
        );

        if (selected != null) {
            int saveSlot = Character.getNumericValue(selected.charAt(selected.length() - 1));
            SaveManager.saveFromStart(saveSlot, pet, pet.getInventory());
            JOptionPane.showMessageDialog(frame, "Game saved in slot " + saveSlot);
        }
    }

    /**
     * Handels pause
     */
    private void commandPause() {
        ParentalControlsUI.checkAndEnforcePlayTimeRestriction();
        if (paused) {
            paused = false;
            statsTimer.start();
            flipTimer.start();
            updateButtonStates();
            JOptionPane.showMessageDialog(frame, "Game is resumed");
        } else {
            paused = true;
            statsTimer.stop();
            flipTimer.stop();
            updateButtonStates();
            JOptionPane.showMessageDialog(frame, "Game is paused - All game activity is suspended");
        }
    }

    // Add KeyListener methods
    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyPressed(KeyEvent e) {
        /**
         * Check for Ctrl+S for save
         */
        if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_S) {
            saveGame();
            return;
        } else if (e.isControlDown() && e.getKeyCode() == KeyEvent.VK_P) {
            commandPause();
            return;
        }

        /**
         * Check for other shortcuts
         */
        switch (e.getKeyCode()) {
            case KeyEvent.VK_S:
                commandSleep();
                break;
            case KeyEvent.VK_F:
                commandFeed();
                break;
            case KeyEvent.VK_G:
                commandGift();
                break;
            case KeyEvent.VK_V:
                commandVet();
                break;
            case KeyEvent.VK_P:
                commandPlay();
                break;
            case KeyEvent.VK_E:
                commandExercise();
                break;
            case KeyEvent.VK_A:
                showArcadeScreen();
                break;
            case KeyEvent.VK_ESCAPE:
                returnToMainMenu();
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    private void updateProgressBarColors() {
        /**
         * Health bar
         */
        if (pet.getHealth() <= pet.getMaxHealth() * 0.25) {
            healthBar.setForeground(new java.awt.Color(255, 0, 0)); // Red
        } else {
            healthBar.setForeground(new java.awt.Color(0, 255, 0)); // Green
        }

        /**
         * Sleep bar
         */
        if (pet.getSleep() <= pet.getMaxSleep() * 0.25) {
            sleepBar.setForeground(new java.awt.Color(255, 0, 0)); // Red
        } else {
            sleepBar.setForeground(new java.awt.Color(0, 0, 255)); // Blue
        }

        /**
         * Hunger bar
         */
        if (pet.getHunger() <= pet.getMaxHunger() * 0.25) {
            fullnessBar.setForeground(new java.awt.Color(255, 0, 0)); // Red
        } else {
            fullnessBar.setForeground(new java.awt.Color(255, 165, 0)); // Orange
        }

        /**
         * Happiness bar
         */
        if (pet.getHappiness() <= pet.getMaxHappiness() * 0.25) {
            happinessBar.setForeground(new java.awt.Color(255, 0, 0)); // Red
        } else {
            happinessBar.setForeground(new java.awt.Color(255, 215, 0)); // Gold
        }
    }
}

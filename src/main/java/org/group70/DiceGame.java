package org.group70;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Image;
import java.util.Random;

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

/**
 * @author Campbell Carlisle
 * <p>
 * This class represents a game the user can play with their pet in which the
 * player rolls two dice against a dealer (random) dice roll and the winner is
 * whomever has the higher dice total. The reward is double the players bet
 * amount.
 * </p>
 */
public class DiceGame implements ArcadeController {

    private final Random random = new Random();
    private final JFrame gameFrame;
    private int playerWins = 0;
    private int dealerWins = 0;
    private final int ROUNDS_TO_WIN = 3;
    private Item betItem;

    /**
     * Constructor. Creates the frame for the minigame.
     */
    public DiceGame() {
        gameFrame = new JFrame("Dice Game");
        gameFrame.setSize(400, 400);
        gameFrame.setLocationRelativeTo(null);
    }

    /**
     * Handles placing a bet in came
     */
    private boolean placeBet(Pet pet) {
        showBettingDialog(pet);
        return betItem != null;
    }

    /**
     * Shows the betting diaolog for the user
     */
    private void showBettingDialog(Pet pet) {
        JDialog dialog = new JDialog(gameFrame, "Place Your Bet", true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
        dialog.setSize(300, 200);

        /**
         * filter only food and gift items
         */
        Object[] betItems = pet.getInventory().getItems().keySet().stream()
                .filter(item -> item instanceof Food || item instanceof Gift)
                .toArray();

        if (betItems.length == 0) {
            JOptionPane.showMessageDialog(gameFrame, "No items available to bet!");
            return;
        }

        /**
         * Create a custom list cell renderer for items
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
                } else if (value instanceof Gift) {
                    Gift gift = (Gift) value;
                    setText(String.format("%s (+%d Happiness, +%d Health)",
                            gift.name(),
                            gift.happinessRestore(),
                            gift.healthRestore()));
                }
                return this;
            }
        };

        JComboBox<Object> comboBox = new JComboBox<>(betItems);
        comboBox.setRenderer(renderer);

        JPanel panel = new JPanel();
        panel.add(new JLabel("Select an item to bet:"));
        panel.add(comboBox);

        int result = JOptionPane.showConfirmDialog(gameFrame, panel, "Place Bet",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            Item selectedItem = (Item) comboBox.getSelectedItem();
            if (selectedItem != null && pet.getInventory().useItem(selectedItem)) {
                betItem = selectedItem;
                dialog.dispose();
            }
        }
    }

    @Override
    public String getGameName() {
        return "Dice Game";
    }

    @Override
    public String getGameDescription() {
        return "Roll two dice against the dealer. First to win " + ROUNDS_TO_WIN + " rounds wins the game! Bet items to win double!";
    }

    /**
     * Constructs the buttons and all actions related to the minigame.
     *
     * @param pet The player's pet.
     */
    @Override
    public void playGame(Pet pet) {
        if (!placeBet(pet)) {
            gameFrame.dispose();
            return;
        }

        gameFrame.getContentPane().removeAll();
        playerWins = 0;
        dealerWins = 0;

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        /**
         * Pet sprite panel
         */
        JPanel petPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ImageIcon originalIcon = new ImageIcon(getClass().getResource(pet.getSpritePath()));
        int targetWidth = 150;
        int targetHeight = (int) (targetWidth * (double) originalIcon.getIconHeight() / originalIcon.getIconWidth());
        Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
        JLabel petSprite = new JLabel(new ImageIcon(scaledImage));
        petPanel.add(petSprite);
        mainPanel.add(petPanel);

        /**
         * Score panel
         */
        JPanel scorePanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel winsLabel = new JLabel("Player Wins: 0 | Dealer Wins: 0");
        scorePanel.add(winsLabel);

        /**
         * Dice results panel
         */
        JPanel dicePanel = new JPanel();
        dicePanel.setLayout(new BoxLayout(dicePanel, BoxLayout.Y_AXIS));
        JLabel playerDiceLabel = new JLabel("Your dice: ");
        JLabel dealerDiceLabel = new JLabel("Dealer dice: ");
        JLabel resultLabel = new JLabel("");

        playerDiceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        dealerDiceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        resultLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        dicePanel.add(playerDiceLabel);
        dicePanel.add(Box.createVerticalStrut(10));
        dicePanel.add(dealerDiceLabel);
        dicePanel.add(Box.createVerticalStrut(10));
        dicePanel.add(resultLabel);

        /**
         * Roll button
         */
        JButton rollButton = new JButton("Roll Dice");
        rollButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        rollButton.addActionListener(e -> {
            /**
             * Player's roll
             */
            int playerDice1 = rollDice();
            int playerDice2 = rollDice();
            int playerTotal = playerDice1 + playerDice2;
            playerDiceLabel.setText(String.format("Your dice: %d + %d = %d",
                    playerDice1, playerDice2, playerTotal));

            /**
             * Dealer's roll
             */
            int dealerDice1 = rollDice();
            int dealerDice2 = rollDice();
            int dealerTotal = dealerDice1 + dealerDice2;
            dealerDiceLabel.setText(String.format("Dealer dice: %d + %d = %d",
                    dealerDice1, dealerDice2, dealerTotal));

            /**
             * Determine winner
             */
            if (playerTotal > dealerTotal) {
                playerWins++;
                resultLabel.setText("You win this round!");
            } else if (dealerTotal > playerTotal) {
                dealerWins++;
                resultLabel.setText("Dealer wins this round!");
            } else {
                resultLabel.setText("It's a tie!");
            }

            winsLabel.setText(String.format("Player Wins: %d | Dealer Wins: %d",
                    playerWins, dealerWins));

            /**
             * Check if game is over
             */
            if (playerWins >= ROUNDS_TO_WIN || dealerWins >= ROUNDS_TO_WIN) {
                rollButton.setEnabled(false);
                if (playerWins >= ROUNDS_TO_WIN) {
                    resultLabel.setText("Congratulations! You've won the game!");
                    /**
                     * Add double the bet item
                     */
                    if (betItem != null) {
                        pet.getInventory().addItem(betItem, 2);
                        JOptionPane.showMessageDialog(gameFrame, "You won double your bet!");
                    }
                } else {
                    resultLabel.setText("Game Over! Dealer wins the game!");
                    JOptionPane.showMessageDialog(gameFrame, "You lost your bet!");
                }
            }
        });

        /**
         * Exit button
         */
        JButton exitButton = new JButton("Return");
        exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        exitButton.addActionListener(e -> gameFrame.dispose());

        mainPanel.add(scorePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(dicePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(rollButton);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(exitButton);

        gameFrame.add(mainPanel);
        gameFrame.setVisible(true);
    }

    /**
     * @return a random number from 1 to 6, representing a die roll.
     */
    private int rollDice() {
        return random.nextInt(6) + 1;
    }
}

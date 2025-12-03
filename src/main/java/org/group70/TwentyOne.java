package org.group70;

import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Image;
import java.util.ArrayList;
import java.util.Random;
import java.util.stream.Collectors;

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
 * @author Campbell Carlisle This class represents a blackjack-style minigame in
 * which the player can win items for their pet.
 */
public class TwentyOne implements ArcadeController {

    private final JFrame gameFrame;
    private final Random random = new Random();
    private ArrayList<Integer> playerHand;
    private ArrayList<Integer> dealerHand;
    private Item betItem;

    /**
     * Constructor. Initialize JFrame.
     */
    public TwentyOne() {
        gameFrame = new JFrame("Twenty One");
        gameFrame.setSize(400, 300);
        gameFrame.setLocationRelativeTo(null);
    }

    /**
     * @return The name of the game.
     */
    @Override
    public String getGameName() {
        return "Twenty One";
    }

    /**
     * @return A short description of the minigame.
     */
    @Override
    public String getGameDescription() {
        return "Get closer to 21 than the dealer without going over! Bet items to win double!";
    }

    /**
     * Run the minigame logic.
     * <p>
     * Click a series of buttons to trigger specific actions such as stand, hit,
     * or exit.
     * </p>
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
        initializeGame();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        // Pet sprite panel
        JPanel petPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        ImageIcon originalIcon = new ImageIcon(getClass().getResource(pet.getSpritePath()));
        int targetWidth = 150;
        int targetHeight = (int) (targetWidth * (double) originalIcon.getIconHeight() / originalIcon.getIconWidth());
        Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
        JLabel petSprite = new JLabel(new ImageIcon(scaledImage));
        petPanel.add(petSprite);
        mainPanel.add(petPanel);

        JLabel playerLabel = new JLabel("Your Hand: " + getHandString(playerHand) + " (Total: " + getHandTotal(playerHand) + ")");
        JLabel dealerLabel = new JLabel("Dealer Shows: " + dealerHand.get(0));

        JButton hitButton = new JButton("Hit");
        JButton standButton = new JButton("Stand");
        JLabel resultLabel = new JLabel("");

        hitButton.addActionListener(e -> {
            playerHand.add(drawCard());
            playerLabel.setText("Your Hand: " + getHandString(playerHand) + " (Total: " + getHandTotal(playerHand) + ")");

            if (getHandTotal(playerHand) > 21) {
                hitButton.setEnabled(false);
                standButton.setEnabled(false);
                resultLabel.setText("Bust! You lose!");
                JOptionPane.showMessageDialog(gameFrame, "You lost your bet!");
            }
        });

        standButton.addActionListener(e -> {
            hitButton.setEnabled(false);
            standButton.setEnabled(false);

            /**
             * Dealer's turn
             */
            while (getHandTotal(dealerHand) < 17) {
                dealerHand.add(drawCard());
            }

            dealerLabel.setText("Dealer Hand: " + getHandString(dealerHand) + " (Total: " + getHandTotal(dealerHand) + ")");

            int playerTotal = getHandTotal(playerHand);
            int dealerTotal = getHandTotal(dealerHand);

            if (dealerTotal > 21 || playerTotal > dealerTotal) {
                resultLabel.setText("You win!");
                /**
                 * Add double the bet item
                 */
                if (betItem != null) {
                    pet.getInventory().addItem(betItem, 2);
                    JOptionPane.showMessageDialog(gameFrame, "You won double your bet!");
                }
            } else if (playerTotal == dealerTotal) {
                resultLabel.setText("Push! It's a tie!");
                /**
                 * Return the original bet
                 */
                if (betItem != null) {
                    pet.getInventory().addItem(betItem, 1);
                    JOptionPane.showMessageDialog(gameFrame, "Your bet has been returned!");
                }
            } else {
                resultLabel.setText("Dealer wins!");
                JOptionPane.showMessageDialog(gameFrame, "You lost your bet!");
            }
        });

        JButton exitButton = new JButton("Return");
        exitButton.addActionListener(e -> gameFrame.dispose());

        mainPanel.add(playerLabel);
        mainPanel.add(dealerLabel);
        mainPanel.add(resultLabel);
        mainPanel.add(hitButton);
        mainPanel.add(standButton);
        mainPanel.add(exitButton);

        gameFrame.add(mainPanel);
        gameFrame.setVisible(true);
    }

    /**
     * Initializes a new card set for both the player and dealer.
     */
    private void initializeGame() {
        playerHand = new ArrayList<>();
        dealerHand = new ArrayList<>();

        // Initial deal
        playerHand.add(drawCard());
        playerHand.add(drawCard());
        dealerHand.add(drawCard());
        dealerHand.add(drawCard());
    }

    /**
     * Draw a random card.
     *
     * @return The card drawn.
     */
    private int drawCard() {
        return random.nextInt(10) + 1;
    }

    /**
     * Calculates the hand total.
     *
     * @param hand The current hand.
     * @return The integer total of the current hand.
     */
    private int getHandTotal(ArrayList<Integer> hand) {
        return hand.stream().mapToInt(Integer::intValue).sum();
    }

    private String getHandString(ArrayList<Integer> hand) {
        return hand.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
    }

    private boolean placeBet(Pet pet) {
        showBettingDialog(pet);
        return betItem != null;
    }

    private void showBettingDialog(Pet pet) {
        JDialog dialog = new JDialog(gameFrame, "Place Your Bet", true);
        dialog.setLayout(new BoxLayout(dialog.getContentPane(), BoxLayout.Y_AXIS));
        dialog.setSize(300, 200);

        /**
         * Filter only food and gift items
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
}

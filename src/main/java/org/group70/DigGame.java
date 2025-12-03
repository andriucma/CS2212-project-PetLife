package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

/**
 * @author Marcu Andriuca
 * <p>
 * This class handles the entire minigame of DigGame. The user is faced with a
 * 4x4 grid. When a tile is pressed the user will see the tile dissapear and it
 * will be one of 4 things. A empty square, a Foodbowl, a Gift, or a Bomb. If it
 * is the empty square nothing happens. If it is a food or gift then a random
 * food or gift will be generated. From here the user can either leave the game
 * with their winnings or continue. If they continue they risk landing on a bomb
 * which is game over and the user loses the items they won
 * </p>
 */
public final class DigGame implements ArcadeController {

    private JFrame frame;
    private JPanel topPanel;
    private DigSquare[][] gameGrid;
    private JButton[][] buttons;
    private JButton exit;
    private ImageIcon rockIcon, giftIcon, foodIcon, bombIcon;
    private Item[] rewards = new Item[16];
    private int index = 0;
    private Pet pet;

    /**
     * constructor method and intalizes the JFrame
     */
    public DigGame() {
        initialize();
    }

    /**
     * adds rewards to array and if its a bomb it clears the array
     */
    public void addRewards(Item reward, Boolean reset) {
        if (reset) {
            index = 0;
            for (int j = 0; j < rewards.length; j++) {
                rewards[j] = null;
            }
        } else {
            rewards[index] = reward;
            index++;
        }
    }

    /**
     * returns the reward array
     */
    public Item[] returnRewards() {
        return rewards;
    }

    private void initialize() {
        /**
         * closes the existing frame if the game is restarted
         */
        if (frame != null) {
            frame.dispose();
        }
        /**
         * initialize JFrame
         */
        frame = new JFrame();
        frame.setTitle("Pet Life");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        /**
         * Top panel with Exit button
         */
        topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        exit = new JButton("Exit with items earned");
        exit.setFocusable(false);
        exit.addActionListener(e -> {
            if (pet != null) {
                // Add rewards to pet's inventory
                for (Item reward : rewards) {
                    if (reward != null) {
                        pet.getInventory().addItem(reward, 1);
                    }
                }
            }
            frame.dispose();
        });
        topPanel.add(exit);
        frame.add(topPanel, BorderLayout.NORTH);

        /**
         * Center panel for grid at bottom-left
         */
        JPanel centerPanel = new JPanel(new BorderLayout());
        JPanel gridPanel = new JPanel(new GridLayout(4, 4, 4, 5));
        JPanel bottomLeftWrapper = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 20));

        gameGrid = new DigSquare[4][4];
        buttons = new JButton[4][4];

        Random rand = new Random();

        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                /**
                 * creates the buttons to press in the game and provides them
                 * with a graphic
                 */
                JButton squareButton = new JButton();
                rockIcon = new ImageIcon(getClass().getResource("/org/group70/Textures/rock.jpg"));
                giftIcon = new ImageIcon(getClass().getResource("/org/group70/Textures/gift.png"));
                foodIcon = new ImageIcon(getClass().getResource("/org/group70/Textures/food.png"));
                bombIcon = new ImageIcon(getClass().getResource("/org/group70/Textures/bomb.png"));
                squareButton.setIcon(rockIcon);
                squareButton.setBorderPainted(false);
                squareButton.setFocusPainted(false);
                squareButton.setContentAreaFilled(false);
                squareButton.setPreferredSize(new Dimension(90, 90));

                /**
                 * Randomize tile type
                 */
                int roll = rand.nextInt(100);
                int value;
                if (roll < 15) {
                    /**
                     * Bomb
                     */
                    value = 4;
                } else if (roll < 80) {
                    /**
                     * Empty
                     */
                    value = 1;
                } else if (roll < 90) {
                    /**
                     * Food
                     */
                    value = 2;
                } else {
                    /**
                     * Gift
                     */
                    value = 3;
                }
                gameGrid[row][col] = new DigSquare(value);
                buttons[row][col] = squareButton;

                final int r = row;
                final int c = col;
                /**
                 * Handles the gameplay of the DigGame
                 */
                squareButton.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        String labelText = gameGrid[r][c].getLabel();
                        if (null != labelText) {
                            switch (labelText) {
                                /**
                                 * Handles the bomb square and restarts
                                 */
                                case "Bomb":
                                    buttons[r][c].setIcon(bombIcon);
                                    buttons[r][c].setDisabledIcon(bombIcon);
                                    buttons[r][c].setEnabled(false);
                                    addRewards(null, true);
                                    JOptionPane.showMessageDialog(frame, "Boom! You clicked a bomb.", "Game Over", JOptionPane.WARNING_MESSAGE);
                                    initialize();
                                    break;
                                /**
                                 * handles gifts
                                 */
                                case "Gift":
                                    buttons[r][c].setIcon(giftIcon);
                                    buttons[r][c].setDisabledIcon(giftIcon);
                                    buttons[r][c].setEnabled(false);
                                    addRewards(gameGrid[r][c].getGift(), false);
                                    break;
                                /**
                                 * Handles Empty Sqaures
                                 */
                                case "Empty":
                                    buttons[r][c].setIcon(null);
                                    buttons[r][c].setEnabled(false);
                                    break;
                                /**
                                 * Handles food
                                 */
                                case "Food":
                                    buttons[r][c].setIcon(foodIcon);
                                    buttons[r][c].setDisabledIcon(foodIcon);
                                    buttons[r][c].setEnabled(false);
                                    addRewards(gameGrid[r][c].getFood(), false);
                                    break;
                                default:
                                    break;
                            }
                        }
                    }
                });

                gridPanel.add(squareButton);
            }
        }

        bottomLeftWrapper.add(gridPanel);
        centerPanel.add(bottomLeftWrapper, BorderLayout.WEST);

        /**
         * Add pet sprite panel to the right side with improved centering
         */
        if (pet != null) {
            JPanel petPanel = new JPanel(new GridBagLayout());
            petPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
            ImageIcon originalIcon = new ImageIcon(getClass().getResource(pet.getSpritePath()));
            int targetWidth = 250;
            int targetHeight = (int) (targetWidth * (double) originalIcon.getIconHeight() / originalIcon.getIconWidth());
            Image scaledImage = originalIcon.getImage().getScaledInstance(targetWidth, targetHeight, Image.SCALE_SMOOTH);
            JLabel petSprite = new JLabel(new ImageIcon(scaledImage));
            petPanel.add(petSprite);
            centerPanel.add(petPanel, BorderLayout.EAST);
        }

        frame.add(centerPanel, BorderLayout.CENTER);
    }

    @Override
    public String getGameName() {
        return "Dig Game";
    }

    @Override
    public String getGameDescription() {
        return "Dig for treasures and find items for your pet!";
    }

    @Override
    public void playGame(Pet pet) {
        this.pet = pet;
        initialize();
        frame.setVisible(true);
    }
}

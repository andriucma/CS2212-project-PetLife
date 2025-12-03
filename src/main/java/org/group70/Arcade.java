package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * @author Campbell Carlisle, Marcu Andriuca
 * <p>
 * This class represents the arcade screen where players can choose different
 * minigames to play with their pet. Each game provides opportunities to win
 * items.
 * </p>
 */
public class Arcade {

    private final JFrame frame;
    private final Pet pet;
    private final MainMenu mainMenu;

    /**
     * Constructor. Initialize the arcade screen with the player's pet and main
     * menu.
     *
     * @param pet The player's pet.
     * @param mainMenu The main menu instance.
     */
    public Arcade(Pet pet, MainMenu mainMenu) {
        this.pet = pet;
        this.mainMenu = mainMenu;
        this.frame = new JFrame();
        initialize();
    }

    /**
     * Initialize and display the arcade interface.
     */
    private void initialize() {
        /**
         * Initialize JFrame
         */
        frame.setTitle("Pet Life - Arcade");
        frame.setSize(800, 500);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        /**
         * Back button
         */
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton back = new JButton("Back to Main Menu");
        topPanel.add(back);
        back.addActionListener(e -> {
            frame.dispose();
            mainMenu.updateInventoryDisplay();
            mainMenu.setVisible(true);
        });
        frame.add(topPanel, BorderLayout.NORTH);

        /**
         * Handle window close (X button) like back button
         */
        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                mainMenu.updateInventoryDisplay();
                mainMenu.setVisible(true);
            }
        });

        /**
         * Create game buttons
         */
        JButton twentyOne = createGameButton(new TwentyOne());
        JButton digGame = createGameButton(new DigGame());
        JButton dice = createGameButton(new DiceGame());

        /**
         * Center panel
         */
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.X_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 30, 50, 30));

        centerPanel.add(Box.createHorizontalGlue());
        centerPanel.add(twentyOne);
        centerPanel.add(Box.createHorizontalStrut(30));
        centerPanel.add(digGame);
        centerPanel.add(Box.createHorizontalStrut(30));
        centerPanel.add(dice);
        centerPanel.add(Box.createHorizontalGlue());

        frame.add(centerPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    /**
     * Creates a styled game button with name and description tooltip.
     *
     * @param game The arcade game to create a button for.
     * @return A styled JButton for the game.
     */
    private JButton createGameButton(ArcadeController game) {
        JButton button = new JButton(game.getGameName());
        button.setPreferredSize(new Dimension(150, 200));
        button.setToolTipText(game.getGameDescription());
        button.addActionListener(e -> {
            game.playGame(pet);
        });
        return button;
    }
}

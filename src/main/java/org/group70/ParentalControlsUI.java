package org.group70;

import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * @author Marcu Andriuca, Armin Hatamian, Ian Imrie A simple Parental Controls
 * UI that: 1. Lets the parent view/edit time restrictions
 * (playTimeRestrictionsEnabled and allowedPlayTime). 2. Lets the parent
 * view/reset the game statistics. 3. Lets the parent revive a pet in a chosen
 * save slot (only if the pet is dead). 4. Provides a static method to enforce
 * playtime restrictions from anywhere else in the game.
 */
public class ParentalControlsUI {

    private static ParentalControlsUI instance;

    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    private ParentalControls parentalControls;

    private JCheckBox enableRestrictionsCheckbox;
    private JComboBox<String> startTimeComboBox;
    private JComboBox<String> endTimeComboBox;
    private JButton saveLimitationsButton;

    private JLabel totalPlaytimeLabel;
    private JLabel averageSessionLabel;
    private JLabel sessionCountLabel;
    private JButton resetStatsButton;

    private JTextField slotField;
    private JButton reviveButton;

    /**
     * Constructor for ParentalControlsUI. We do NOT enforce time restrictions
     * here, because the user wants to call it from other classes at specific
     * points in the game.
     */
    public ParentalControlsUI() {
        /**
         * Keep a static reference to this instance
         */
        instance = this;

        /**
         * Load JSON data into the model using the static factory method
         */
        parentalControls = ParentalControls.loadInstance();

        frame = new JFrame("Parental Controls");
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        /**
         * Add screens
         */
        mainPanel.add(createPasswordScreen(), "PasswordScreen");
        mainPanel.add(createMainMenu(), "MainMenu");
        mainPanel.add(createLimitationsPanel(), "Limitations");
        mainPanel.add(createStatisticsPanel(), "Statistics");
        mainPanel.add(createRevivePetPanel(), "RevivePet");

        frame.add(mainPanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /**
     * Static method to check if we're within allowed play time, using the
     * latest data from the JSON file.
     *
     * @return true if within allowed time OR if format is invalid (default
     * allow)
     */
    public static boolean isWithinAllowedTimeStatic() {
        ParentalControls pc = ParentalControls.loadInstance();
        if (!pc.playTimeRestrictionsEnabled) {
            return true;
        }
        String allowed = pc.allowedPlayTime;
        try {
            String[] parts = allowed.split("-");
            if (parts.length != 2) {
                return true;
            }
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            LocalTime start = LocalTime.parse(parts[0], formatter);
            LocalTime end = LocalTime.parse(parts[1], formatter);
            LocalTime now = LocalTime.now();

            if (end.isBefore(start)) {
                return !now.isBefore(start) || !now.isAfter(end);
            } else {
                return (now.equals(start) || now.isAfter(start)) && (now.equals(end) || now.isBefore(end));
            }
        } catch (Exception e) {
            return true;
        }
    }

    /**
     * Static method to enforce the playtime restriction from anywhere else in
     * the game. If it's outside the allowed time, we pop up a warning and send
     * the user to the password screen.
     */
    public static void checkAndEnforcePlayTimeRestriction() {
        if (!isWithinAllowedTimeStatic()) {
            JOptionPane.showMessageDialog(null, "Your allowed play time has expired. Please log in to Parental Controls to adjust settings. Closing game", "Play Time Restricted", JOptionPane.WARNING_MESSAGE);
            System.exit(0);
        }
    }

    /**
     * Screen where parent enters the password.
     */
    private JPanel createPasswordScreen() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel label = new JLabel("Please enter the password to access the Parental Controls:");
        panel.add(label, gbc);

        gbc.gridy++;
        JPasswordField passwordField = new JPasswordField(15);
        panel.add(passwordField, gbc);

        gbc.gridy++;
        JButton loginButton = new JButton("Enter");
        panel.add(loginButton, gbc);

        loginButton.addActionListener(e -> {
            String input = new String(passwordField.getPassword());
            if (parentalControls.checkPassword(input)) {
                cardLayout.show(mainPanel, "MainMenu");
            } else {
                JOptionPane.showMessageDialog(frame, "Incorrect Password", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> {
            frame.dispose();
            SwingUtilities.invokeLater(() -> new Start());
        });

        return panel;
    }

    /**
     * Main menu of the Parental Controls.
     */
    private JPanel createMainMenu() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 20, 20));

        JButton limitationsButton = new JButton("Limitations");
        JButton statisticsButton = new JButton("Statistics");
        JButton revivePetButton = new JButton("Revive Pet");
        JButton exitButton = new JButton("Back to Main Menu");

        limitationsButton.addActionListener(e -> cardLayout.show(mainPanel, "Limitations"));
        statisticsButton.addActionListener(e -> cardLayout.show(mainPanel, "Statistics"));
        revivePetButton.addActionListener(e -> cardLayout.show(mainPanel, "RevivePet"));
        exitButton.addActionListener(e -> {
            frame.dispose();
            SwingUtilities.invokeLater(() -> new Start());
        });

        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        panel.add(limitationsButton);
        panel.add(statisticsButton);
        panel.add(revivePetButton);
        panel.add(exitButton);

        return panel;
    }

    /**
     * Generate time options in 15-minute intervals.
     */
    private String[] generateTimeOptions() {
        List<String> options = new ArrayList<>();
        for (int hour = 0; hour < 24; hour++) {
            for (int minute = 0; minute < 60; minute += 15) {
                options.add(String.format("%02d:%02d", hour, minute));
            }
        }
        return options.toArray(new String[0]);
    }

    /**
     * Panel for viewing and editing time restrictions. This version uses two
     * dropdown menus for start and end times.
     */
    private JPanel createLimitationsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        /**
         * Title label
         */
        JLabel titleLabel = new JLabel("Limitations Settings", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        /**
         * Checkbox for enabling or disabling restrictions
         */
        enableRestrictionsCheckbox = new JCheckBox("Enable Playtime Restrictions");
        enableRestrictionsCheckbox.setSelected(parentalControls.playTimeRestrictionsEnabled);
        gbc.gridy++;
        gbc.gridwidth = 2;
        panel.add(enableRestrictionsCheckbox, gbc);

        /**
         * Instruction label
         */
        gbc.gridy++;
        JLabel instructionLabel = new JLabel("Please select the allowed playtime", SwingConstants.CENTER);
        panel.add(instructionLabel, gbc);

        /**
         * Panel for time selection dropdowns
         */
        JPanel timePanel = new JPanel(new GridLayout(1, 4, 10, 10));
        String[] timeOptions = generateTimeOptions();

        /**
         * Start time dropdown
         */
        JLabel startLabel = new JLabel("Start Time:");
        startTimeComboBox = new JComboBox<>(timeOptions);

        /**
         * End time dropdown
         */
        JLabel endLabel = new JLabel("End Time:");
        endTimeComboBox = new JComboBox<>(timeOptions);

        /**
         * Set default values based on parentalControls.allowedPlayTime
         */
        String[] allowedTimes = parentalControls.allowedPlayTime.split("-");
        if (allowedTimes.length == 2) {
            startTimeComboBox.setSelectedItem(allowedTimes[0]);
            endTimeComboBox.setSelectedItem(allowedTimes[1]);
        } else {
            startTimeComboBox.setSelectedItem("00:00");
            endTimeComboBox.setSelectedItem("23:59");
        }

        timePanel.add(startLabel);
        timePanel.add(startTimeComboBox);
        timePanel.add(endLabel);
        timePanel.add(endTimeComboBox);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(timePanel, gbc);

        /**
         * Save Changes button
         */
        gbc.gridy++;
        saveLimitationsButton = new JButton("Save Changes");
        panel.add(saveLimitationsButton, gbc);

        saveLimitationsButton.addActionListener(e -> {
            boolean enabled = enableRestrictionsCheckbox.isSelected();
            String selectedStartTime = (String) startTimeComboBox.getSelectedItem();
            String selectedEndTime = (String) endTimeComboBox.getSelectedItem();

            String combinedTime = selectedStartTime + "-" + selectedEndTime;
            parentalControls.playTimeRestrictionsEnabled = enabled;
            parentalControls.allowedPlayTime = combinedTime;

            /**
             * Save the updated values to file
             */
            parentalControls.saveToFile();

            JOptionPane.showMessageDialog(frame, "Limitations saved successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            cardLayout.show(mainPanel, "MainMenu");
        });

        /**
         * Back button
         */
        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }

    /**
     * Panel that displays and allows resetting of game statistics.
     */
    private JPanel createStatisticsPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Statistics", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.gridwidth = 1;
        gbc.gridy++;

        totalPlaytimeLabel = new JLabel("Total Playtime: " + parentalControls.statistics.totalMinutes + " mins");
        averageSessionLabel = new JLabel("Average Session: " + parentalControls.statistics.averageMinutes + " mins");
        sessionCountLabel = new JLabel("Session Count: " + parentalControls.statistics.sessionCount);

        panel.add(totalPlaytimeLabel, gbc);

        gbc.gridy++;
        panel.add(averageSessionLabel, gbc);

        gbc.gridy++;
        panel.add(sessionCountLabel, gbc);

        /**
         * Reset statistics button
         */
        gbc.gridy++;
        resetStatsButton = new JButton("Reset Statistics");
        panel.add(resetStatsButton, gbc);
        resetStatsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parentalControls.resetPlaytime();
                totalPlaytimeLabel.setText("Total Playtime: " + parentalControls.statistics.totalMinutes + " mins");
                averageSessionLabel.setText("Average Session: " + parentalControls.statistics.averageMinutes + " mins");
                sessionCountLabel.setText("Session Count: " + parentalControls.statistics.sessionCount);

                JOptionPane.showMessageDialog(frame, "Statistics reset to 0", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        /**
         * Back button
         */
        gbc.gridy++;
        gbc.gridwidth = 2;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }

    /**
     * Panel that allows the parent to revive a pet in a chosen save slot. The
     * revival will only occur if the pet is dead.
     */
    private JPanel createRevivePetPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Revive Pet", SwingConstants.CENTER);
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 16f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridy++;
        JLabel slotLabel = new JLabel("Enter Save Slot # (e.g. 1, 2, or 3):");
        panel.add(slotLabel, gbc);

        gbc.gridx = 1;
        slotField = new JTextField(5);
        panel.add(slotField, gbc);

        gbc.gridy++;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        reviveButton = new JButton("Revive");
        panel.add(reviveButton, gbc);

        reviveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int slot = Integer.parseInt(slotField.getText().trim());
                    boolean success = parentalControls.revivePet(slot);
                    if (success) {
                        JOptionPane.showMessageDialog(frame, "Pet in save " + slot + " revived successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(frame, "Failed to revive pet in save " + slot + ". It may already be alive.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Invalid slot number. Please enter an integer (1, 2, or 3).", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        gbc.gridy++;
        JButton backButton = new JButton("Back");
        panel.add(backButton, gbc);
        backButton.addActionListener(ev -> cardLayout.show(mainPanel, "MainMenu"));

        return panel;
    }
}

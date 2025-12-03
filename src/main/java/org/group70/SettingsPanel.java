package org.group70;

import java.awt.Color;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.event.ChangeEvent;

/**
 * <p>
 * The SettingsPanel class provides a UI panel that allows the user to adjust
 * game audio settings such as music toggle and volume level.
 * </p>
 *
 * <p>
 * Changes made in the UI are immediately saved to settings.json and 
 * reflected in the game's background music.
 * </p>
 *
 * @author Armin Hatamian
 */
public class SettingsPanel extends JPanel {
    private JLabel volumeLabel;
    private JLabel volumeValue;
    private JSlider volumeSlider;
    private JCheckBox musicCheckBox;
    private JButton backButton;
    private Music music;
    private Settings settings;


    /**
     * Constructs the settings panel with initialized UI components for volume
     * and music toggling, and binds them to the music logic.
     *
     * @param music The Music object that handles background music control.
     */
    public SettingsPanel(Music music) {
        this.music = music;
        this.settings = new Settings(new File("src/main/java/org/group70/JsonFiles/settings.json"));

        setLayout(null);
        setBackground(new Color(90, 90, 90));

        musicCheckBox = new JCheckBox("Music", settings.isMusicOn());
        musicCheckBox.setBounds(150, 100, 100, 30);
        musicCheckBox.setBackground(new Color(90, 90, 90));
        musicCheckBox.setForeground(Color.WHITE);
        musicCheckBox.setFocusPainted(false);
        musicCheckBox.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent event) {
            saveSettingsFromUI();
            if (musicCheckBox.isSelected()) {
                music.startLoop();
            } else {
                music.stop();
            }
            }
        });

        volumeLabel = new JLabel("Volume");
        volumeLabel.setForeground(Color.WHITE);
        volumeLabel.setBounds(155, 160, 100, 20);

        volumeSlider = new JSlider(0, 100, settings.volume);
        volumeSlider.setBounds(100, 190, 200, 40);
        volumeSlider.setBackground(new Color(90, 90, 90));
        volumeSlider.setForeground(Color.WHITE);
        volumeSlider.setPaintTicks(true);
        volumeSlider.setPaintLabels(false);
        volumeSlider.setMajorTickSpacing(25);

        volumeValue = new JLabel(String.valueOf(settings.volume));
        volumeValue.setForeground(Color.WHITE);
        volumeValue.setBounds(190, 230, 40, 20);

        volumeSlider.addChangeListener(new javax.swing.event.ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent event) {
            int vol = volumeSlider.getValue();
            volumeValue.setText(String.valueOf(vol));
            music.setVolume(vol);
            saveSettingsFromUI();
            }
        });

        backButton = new JButton("Back");
        backButton.setBounds(150, 270, 100, 30);
        backButton.setFocusPainted(false);
        backButton.setBackground(Color.DARK_GRAY);
        backButton.setForeground(Color.BLACK);

        backButton.addActionListener(new java.awt.event.ActionListener() {
            @Override
            public void actionPerformed(java.awt.event.ActionEvent e) {
            saveSettingsFromUI();
            music.refresh();
            }
        });

        add(musicCheckBox);
        add(volumeLabel);
        add(volumeSlider);
        add(volumeValue);
        add(backButton);
    }

    /**
     * Retrieves the current values from the slider and checkbox,
     * updates the settings, and saves them to file. Also refreshes the
     * music engine to apply changes.
     */
    private void saveSettingsFromUI() {
        settings.updateSettings(
                volumeSlider.getValue(),
                musicCheckBox.isSelected()
        );

        music.refresh();
    }
}

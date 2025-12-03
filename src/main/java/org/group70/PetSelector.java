package org.group70;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * @author Marcu Andriuca
 */

public class PetSelector extends JDialog {

    private JButton dogButton, catButton, dragonButton;
    private PetType petType = null;

    /**
    * Prompts the user to select a pet.
     *
     * @param parent Gets parent JFrame
    */
    public PetSelector(JFrame parent) {
        super(parent, "Pet Life - Select Your Pet", true); // true = modal
        initialize();
    }

    /**
    * Initialize information about the pet
    */
    private void initialize() {
        setSize(800, 600);
        setLayout(new BorderLayout());

        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 40, 10));

        ImageIcon dogIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dog_normal.png")
                .getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));
        ImageIcon catIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/cat_normal.png")
                .getImage().getScaledInstance(75, 80, Image.SCALE_SMOOTH));
        ImageIcon dragonIcon = new ImageIcon(new ImageIcon("src/main/java/org/group70/Textures/dragon_normal.png")
                .getImage().getScaledInstance(100, 80, Image.SCALE_SMOOTH));

        JPanel dogPanel = new JPanel(new BorderLayout());
        dogButton = new JButton("Dog", dogIcon);
        dogButton.setPreferredSize(new Dimension(200, 200));
        dogButton.setFocusable(false);
        dogButton.addActionListener(e -> {
            petType = PetType.DOG;
            dispose();
        });
        JLabel dogLabel = new JLabel("<html><div style='width: 180px; text-align: center;'>A loyal companion with balanced stats!</div></html>", SwingConstants.CENTER);
        dogPanel.add(dogButton, BorderLayout.CENTER);
        dogPanel.add(dogLabel, BorderLayout.SOUTH);

        JPanel catPanel = new JPanel(new BorderLayout());
        catButton = new JButton("Cat", catIcon);
        catButton.setPreferredSize(new Dimension(200, 200));
        catButton.setFocusable(false);
        catButton.addActionListener(e -> {
            petType = PetType.CAT;
            dispose();
        });
        JLabel catLabel = new JLabel("<html><div style='width: 180px; text-align: center;'>A low-maintenance, yet engaging companion!</div></html>", SwingConstants.CENTER);
        catPanel.add(catButton, BorderLayout.CENTER);
        catPanel.add(catLabel, BorderLayout.SOUTH);

        JPanel dragonPanel = new JPanel(new BorderLayout());
        dragonButton = new JButton("Dragon", dragonIcon);
        dragonButton.setPreferredSize(new Dimension(200, 200));
        dragonButton.setFocusable(false);
        dragonButton.addActionListener(e -> {
            petType = PetType.DRAGON;
            dispose();
        });
        JLabel dragonLabel = new JLabel("<html><div style='width: 180px; text-align: center;'>Ideal for experienced players who can handle a powerful, yet high-maintenance pet!</div></html>", SwingConstants.CENTER);
        dragonPanel.add(dragonButton, BorderLayout.CENTER);
        dragonPanel.add(dragonLabel, BorderLayout.SOUTH);

        buttonPanel.add(dogPanel);
        buttonPanel.add(catPanel);
        buttonPanel.add(dragonPanel);

        JPanel wrapperPanel = new JPanel(new GridBagLayout());
        wrapperPanel.add(buttonPanel);

        add(wrapperPanel, BorderLayout.CENTER);
        setLocationRelativeTo(null);
    }

    /**
    * Getter for pet type.
     *
     * @return pet type
    */
    public PetType getPetType() {
        return petType;
    }
}
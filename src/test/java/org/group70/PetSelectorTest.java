package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

class PetSelectorTest {

    private PetSelector selector;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        JFrame frame = new JFrame();
        frame.setSize(0, 0);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        selector = new PetSelector(frame);
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        selector = null;
    }

    @Test
    void getPetType() {
        assertNull(selector.getPetType());
    }
}
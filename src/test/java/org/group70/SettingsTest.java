package org.group70;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SettingsTest {

    private Settings settings;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        settings = new Settings();
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        settings = null;
    }

    @Test
    void testConstructor() {
        assertEquals(70, settings.volume);
        assertTrue(settings.isMusicOn());
    }

    @Test
    void updateSettings() {
        settings.updateSettings(30, false);

        assertEquals(30, settings.volume);
        assertFalse(settings.isMusicOn());
    }

    @Test
    void isMusicOn() {
        assertTrue(settings.isMusicOn());
        settings.updateSettings(50, false);
        assertFalse(settings.isMusicOn());
    }
}

package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

class ParentalControlsTest {

    private ParentalControls controls;

    @BeforeEach
    void setUp() {
        controls = new ParentalControls();
        controls.parentPassword = "test123";
        controls.statistics = new ParentalControls.Statistics();
    }

    @AfterEach
    void tearDown() {
        controls = null;
    }

    @Test
    void testConstructor() {
        assertNotNull(controls);
        assertNull(controls.lastSaved);
        assertNull(controls.allowedPlayTime);
    }

    @Test
    void loadInstance() {
        ParentalControls loaded = ParentalControls.loadInstance();
        assertNotNull(loaded);
        assertNotNull(loaded.statistics);
        assertNotNull(loaded.allowedPlayTime);
        assertNotNull(loaded.parentPassword);
    }

    @Test
    void testCheckPassword() {
        assertTrue(controls.checkPassword("test123"));
    }

    @Test
    void testChangePassword() {
        controls.changePassword("newPass");
        assertTrue(controls.checkPassword("newPass"));
    }

    @Test
    void testResetPlaytime() {
        controls.statistics.totalMinutes = 90;
        controls.statistics.sessionCount = 3;
        controls.statistics.averageMinutes = 30;

        controls.resetPlaytime();

        assertEquals(0, controls.statistics.totalMinutes);
        assertEquals(0, controls.statistics.averageMinutes);
        assertEquals(0, controls.statistics.sessionCount);
    }

    @Test
    void updateSession() {
        File file = new File("src\\main\\java\\org\\group70\\JsonFiles\\parentalControls.json");
        if (file.exists()) file.delete();

        ParentalControls.updateSession(10);
        ParentalControls updated = ParentalControls.loadInstance();

        assertEquals(10, updated.statistics.totalMinutes);
        assertEquals(1, updated.statistics.sessionCount);
        assertEquals(10, updated.statistics.averageMinutes);
    }

    @Test
    void updateSessionCount() {
        File file = new File("src\\main\\java\\org\\group70\\JsonFiles\\parentalControls.json");
        if (file.exists()) file.delete();

        ParentalControls.updateSessionCount();
        ParentalControls updated = ParentalControls.loadInstance();

        assertEquals(1, updated.statistics.sessionCount);
    }

    @Test
    void saveToFile() {
        controls.parentPassword = "secure";
        controls.allowedPlayTime = "08:00-20:00";
        controls.statistics.totalMinutes = 120;
        controls.statistics.sessionCount = 4;
        controls.statistics.averageMinutes = 30;
        controls.saveToFile();

        ParentalControls fromFile = ParentalControls.loadInstance();
        assertEquals("secure", fromFile.parentPassword);
        assertEquals("08:00-20:00", fromFile.allowedPlayTime);
        assertEquals(120, fromFile.statistics.totalMinutes);
        assertEquals(4, fromFile.statistics.sessionCount);
        assertEquals(30, fromFile.statistics.averageMinutes);
    }
}

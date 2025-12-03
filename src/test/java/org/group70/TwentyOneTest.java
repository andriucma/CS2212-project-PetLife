package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TwentyOneTest {
    private TwentyOne twentyOne;
    private Pet testPet;

    @BeforeEach
    void setUp() {
        twentyOne = new TwentyOne();
        testPet = new Pet("TestPet", PetType.DOG);
    }

    @AfterEach
    void tearDown() {
        twentyOne = null;
        testPet = null;
    }

    @Test
    void testGameName() {
        assertEquals("Twenty One", twentyOne.getGameName());
    }

    @Test
    void testGameDescription() {
        assertTrue(twentyOne.getGameDescription().contains("21"));
    }
}
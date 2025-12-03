package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class DiceGameTest {
    private DiceGame diceGame;
    private Pet testPet;

    @BeforeEach
    void setUp() {
        diceGame = new DiceGame();
        testPet = new Pet("TestPet", PetType.DOG);
    }

    @AfterEach
    void tearDown() {
        diceGame = null;
        testPet = null;
    }

    @Test
    void testGameName() {
        assertEquals("Dice Game", diceGame.getGameName());
    }

    @Test
    void testGameDescription() {
        assertTrue(diceGame.getGameDescription().contains("Roll"));
    }
}
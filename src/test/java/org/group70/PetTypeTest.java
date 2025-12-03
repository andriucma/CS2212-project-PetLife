package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTypeTest {

    private PetType petType;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        petType = PetType.DOG;
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        petType = null;
    }

    @Test
    void testConstructor() {
        PetType dragon = PetType.DRAGON;
        assertEquals("Dragon", dragon.getName());
        assertEquals(100, dragon.getMaxHealth());
        assertEquals(95, dragon.getMaxHappiness());
        assertEquals(80, dragon.getMaxHunger());
        assertEquals(85, dragon.getMaxSleep());
        assertEquals(1.0, dragon.getHappinessDecayRate());
        assertEquals(0.8, dragon.getHungerDecayRate());
        assertEquals(1.3, dragon.getSleepDecayRate());
    }

    @Test
    void getName() {
        assertEquals("Dog", petType.getName());
    }

    @Test
    void getMaxHealth() {
        assertEquals(85, petType.getMaxHealth());
    }

    @Test
    void getMaxHappiness() {
        assertEquals(100, petType.getMaxHappiness());
    }

    @Test
    void getMaxHunger() {
        assertEquals(100, petType.getMaxHunger());
    }

    @Test
    void getMaxSleep() {
        assertEquals(95, petType.getMaxSleep());
    }

    @Test
    void getHappinessDecayRate() {
        assertEquals(0.4, petType.getHappinessDecayRate());
    }

    @Test
    void getHungerDecayRate() {
        assertEquals(1.2, petType.getHungerDecayRate());
    }

    @Test
    void getSleepDecayRate() {
        assertEquals(0.6, petType.getSleepDecayRate());
    }
}
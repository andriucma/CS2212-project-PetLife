package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GiftTest {

    private Gift gift;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        gift = new Gift("Chew Toy", 20);
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        gift = null;
    }

    @Test
    void testConstructor() {
        Gift gift = new Gift("Teddy", 20);
        assertEquals("Teddy", gift.name());
        assertEquals(0, gift.healthRestore());
        assertEquals(0, gift.hungerRestore());
        assertEquals(20, gift.happinessRestore());
    }

    @Test
    void healthRestore() {
        assertEquals(0, gift.healthRestore());
    }

    @Test
    void hungerRestore() {
        assertEquals(0, gift.hungerRestore());
    }

    @Test
    void name() {
        assertEquals("Chew Toy", gift.name());
    }

    @Test
    void happinessRestore() {
        assertEquals(20, gift.happinessRestore());
    }
}

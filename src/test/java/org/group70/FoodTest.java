package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FoodTest {

    private Food food;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        food = new Food("Apple", 5, 15);
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        food = null;
    }

    @Test
    void testConstructor() {
        Food food = new Food("Apple", 5, 10);
        assertEquals("Apple", food.name());
        assertEquals(5, food.healthRestore());
        assertEquals(10, food.hungerRestore());
    }

    @Test
    void happinessRestore() {
        assertEquals(0, food.happinessRestore());
    }

    @Test
    void name() {
        assertEquals("Apple", food.name());
    }

    @Test
    void healthRestore() {
        assertEquals(5, food.healthRestore());
    }

    @Test
    void hungerRestore() {
        assertEquals(15, food.hungerRestore());
    }
}
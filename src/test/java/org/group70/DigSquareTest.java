package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigSquareTest {

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
    }

    @Test
    void getFood() {
        DigSquare foodSquare = new DigSquare(2);
        assertEquals("Food", foodSquare.getLabel());
        assertNotNull(foodSquare.getFood());
    }

    @Test
    void getGift() {
        DigSquare giftSquare = new DigSquare(3);
        assertEquals("Gift", giftSquare.getLabel());
        assertNotNull(giftSquare.getGift());
    }

    @Test
    void getLabel() {
        DigSquare empty = new DigSquare(1);
        assertEquals("Empty", empty.getLabel());

        DigSquare food = new DigSquare(2);
        assertEquals("Food", food.getLabel());

        DigSquare gift = new DigSquare(3);
        assertEquals("Gift", gift.getLabel());

        DigSquare bomb = new DigSquare(4);
        assertEquals("Bomb", bomb.getLabel());
    }
}
package org.group70;

import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DigGameTest {

    private DigGame digGame;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        digGame = new DigGame();
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        digGame = null;
    }

    @Test
    void addRewards() {
        Food food = new Food("Snack", 5, 10);
        Gift gift = new Gift("Rubber Duck", 15);

        digGame.addRewards(food, false);
        digGame.addRewards(gift, false);

        Item[] rewards = digGame.returnRewards();

        assertEquals(food, rewards[0]);
        assertEquals(gift, rewards[1]);
    }

    @Test
    void returnRewards() {
        Gift gift = new Gift("Teddy", 20);
        digGame.addRewards(gift, false);

        Item[] rewards = digGame.returnRewards();

        assertEquals(16, rewards.length);
        assertEquals(gift, rewards[0]);
        assertNull(rewards[1]);
    }
}
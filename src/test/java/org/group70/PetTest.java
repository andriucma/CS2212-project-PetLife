package org.group70;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PetTest {

    private Pet pet;

    @BeforeEach
    void setUp() {
        System.out.println("setUpClass()");
        pet = new Pet("Luna", PetType.DOG);
    }

    @AfterEach
    void tearDown() {
        System.out.println("tearDownClass()");
        pet = null;
    }

    @Test
    void testConstructor() {
        Pet pet = new Pet("Kitty", PetType.CAT);
        assertEquals("Kitty", pet.getName());
        assertEquals(PetType.CAT, pet.getType());
        assertEquals(95, pet.getHealth());
        assertEquals(100, pet.getSleep());
        assertEquals(90, pet.getHunger());
        assertEquals(90, pet.getHappiness());
        assertEquals(Pet.PetState.NORMAL, pet.getState());
        assertTrue(pet.vetAvailable);
        assertNotNull(pet.getInventory());
    }

    @Test
    void goToBed() {
        pet.goToBed();
        assertEquals(Pet.PetState.SLEEPING, pet.getState());
    }

    @Test
    void useItem() {
        Item food = new Food("Dog Food", 10, 10);
        pet.useItem(food);
        assertEquals(PetType.DOG.getMaxHealth(), pet.getHealth());
        assertEquals(PetType.DOG.getMaxHunger(), pet.getHunger());
        assertEquals(PetType.DOG.getMaxHappiness(), pet.getHappiness());
    }

    @Test
    void exercise() {
        pet.exercise();
        assertEquals(85, pet.getHealth()); // +10 but capped at 85 so expected = 95
        assertEquals(85, pet.getSleep());  // 95 - 10
        assertEquals(95, pet.getHunger()); // 100 - 5
    }

    @Test
    void takeToVet() {
        pet.exercise(); // first reduce sleep and hunger stats
        pet.takeToVet();
        assertEquals(PetType.DOG.getMaxHealth(), pet.getHealth());
    }

    @Test
    void revivePet() {
        // Lower Stats
        pet.exercise();
        pet.setHappiness(0);
        pet.goToBed();    // Change state

        pet.revivePet();    // reset to max

        assertEquals(PetType.DOG.getMaxHealth(), pet.getHealth());
        assertEquals(PetType.DOG.getMaxSleep(), pet.getSleep());
        assertEquals(PetType.DOG.getMaxHunger(), pet.getHunger());
        assertEquals(PetType.DOG.getMaxHappiness(), pet.getHappiness());
        assertEquals(Pet.PetState.NORMAL, pet.getState());
    }

    @Test
    void getName() {
        assertEquals("Luna", pet.getName());
    }

    @Test
    void setName() {
        pet.setName("Lune");
        assertEquals("Lune", pet.getName());
    }

    @Test
    void getType() {
        assertEquals(PetType.DOG, pet.getType());
    }

    @Test
    void getInventory() {
        assertNotNull(pet.getInventory());
    }

    @Test
    void getHealth() {
        assertEquals(85, pet.getHealth());
    }

    @Test
    void getMaxHealth() {
        assertEquals(85, pet.getMaxHealth());
    }

    @Test
    void getSleep() {
        assertEquals(95, pet.getSleep());
    }

    @Test
    void getMaxSleep() {
        assertEquals(95, pet.getMaxSleep());
    }

    @Test
    void getHunger() {
        assertEquals(100, pet.getHunger());
    }

    @Test
    void getMaxHunger() {
        assertEquals(100, pet.getMaxHunger());
    }

    @Test
    void getHappiness() {
        assertEquals(100, pet.getHappiness());
    }

    @Test
    void getMaxHappiness() {
        assertEquals(100, pet.getMaxHappiness());
    }

    @Test
    void getState() {
        assertEquals(Pet.PetState.NORMAL, pet.getState());
    }

    @Test
    void getScore() {
        assertEquals(0, pet.getScore());
    }

    @Test
    void setScore() {
        pet.setScore(200);
        assertEquals(200, pet.getScore());
    }

    @Test
    void setHappiness() {
        pet.setHappiness(30);
        assertEquals(30, pet.getHappiness());
    }
}
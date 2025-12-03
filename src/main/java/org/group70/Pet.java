package org.group70;

/**
 * @author Marcu Andriuca, Campbell Carlisle, Anthony Stefaunto Stores the
 * attributes of the virtual pet.
 * <p>
 * This class operates on the attributes using various methods. Pet actions can
 * be invoked by calling on these methods.
 * </p>
 */
public class Pet {

    private String name;
    private PetType type;
    private transient Inventory inventory;

    private int health;
    private int maxHealth;

    private int sleep;
    private int maxSleep;
    private double sleepDecayRate;
    private boolean sleepAvailable;

    private int hunger;
    private int maxHunger;
    private double hungerDecayRate;

    private int happiness;
    private int maxHappiness;
    private double happinessDecayRate;

    private PetState state;
    public boolean vetAvailable;
    public boolean playAvailable;

    private int score;

    /**
     * Represents the possible states of the pet.
     */
    public enum PetState {
        NORMAL, SLEEPING, HUNGRY, ANGRY, DEAD
    }

    /**
     * Default Constructor. Create a new pet from start menu.
     *
     * @param name The name the user wants to call the pet.
     * @param type The type of pet from the PetType class.
     */
    public Pet(String name, PetType type) {
        this.name = name;
        this.type = type;

        this.state = PetState.NORMAL;

        this.maxHealth = type.getMaxHealth();
        this.maxSleep = type.getMaxSleep();
        this.maxHunger = type.getMaxHunger();
        this.maxHappiness = type.getMaxHappiness();
        this.sleepDecayRate = type.getSleepDecayRate();
        this.hungerDecayRate = type.getHungerDecayRate();
        this.happinessDecayRate = type.getHappinessDecayRate();

        this.health = maxHealth;
        this.sleep = maxSleep;
        this.hunger = maxHunger;
        this.happiness = maxHappiness;

        this.inventory = new Inventory();
        vetAvailable = true;
        playAvailable = true;
        sleepAvailable = true;
    }

    /**
     * Updates the pet's state based on current statistics.
     */
    private void updateState() {
        final int basePenalty = 10;
        int countZero = 0;
        if (sleep <= 0) {
            countZero++;
        }
        if (hunger <= 0) {
            countZero++;
        }
        if (happiness <= 0) {
            countZero++;
        }

        int penalty = basePenalty;
        if (countZero > 1) {
            penalty = basePenalty * 2;
        }

        if (health <= 0) {
            setState(PetState.DEAD);
            return;
        }

        if (sleep <= 0 && state != PetState.SLEEPING) {
            health -= penalty;
            if (health <= 0) {
                setState(PetState.DEAD);
                return;
            }
            setState(PetState.SLEEPING);
            score = Math.max(0, score - 1);
            return;
        }

        if (state != PetState.SLEEPING && hunger <= 0) {
            health -= penalty;
            if (health <= 0) {
                setState(PetState.DEAD);
                return;
            }
            setState(PetState.HUNGRY);
            score = Math.max(0, score - 1);
            return;
        }

        if (happiness <= 0 && state != PetState.SLEEPING) {
            health -= penalty;
            if (health <= 0) {
                setState(PetState.DEAD);
                return;
            }
            setState(PetState.ANGRY);
            score = Math.max(0, score - 1);
            return;
        }

        if (state == PetState.HUNGRY && hunger > 0) {
            setState(PetState.NORMAL);
        }
        if (state == PetState.ANGRY && happiness > (maxHappiness / 2)) {
            setState(PetState.NORMAL);
        }
    }

    /**
     * Changes the state of the pet.
     *
     * @param newState The pet state to be changed to.
     */
    public void setState(PetState newState) {
        this.state = newState;
    }

    /**
     * Changes the pet state to sleeping.
     */
    public void goToBed() {
        if (sleepAvailable) {
            setState(PetState.SLEEPING);
            sleep = Math.min(maxSleep, sleep + 20);
            sleepAvailable = false;
            score += 50;
        }
    }

    /**
     * Wakes up the pet from sleeping.
     */
    public void wakeUp() {
        if (state == PetState.SLEEPING) {
            setState(PetState.NORMAL);
            // Start cooldown timer
            new javax.swing.Timer(300000, e -> {
                sleepAvailable = true;
                ((javax.swing.Timer) e.getSource()).stop();
            }).start();
        }
    }

    /**
     * Checks if Pet can sleep.
     *
     * @return Whether the pet can sleep right now.
     */
    public boolean isSleepAvailable() {
        return sleepAvailable;
    }

    /**
     * Gives an item to the pet, increasing one or various stats.
     *
     * @param item The type of item(food or gift).
     */
    public void useItem(Item item) {
        // Update stats based on item type
        health += item.healthRestore();
        hunger += item.hungerRestore();
        happiness += item.happinessRestore();

        if (health > maxHealth) {
            health = maxHealth;
        }
        if (hunger > maxHunger) {
            hunger = maxHunger;
        }
        if (happiness > maxHappiness) {
            happiness = maxHappiness;
        }

        // Increase score when using items
        score += 100;

        updateState();
    }

    /**
     * Takes the pet for a walk.
     */
    public void exercise() {
        // Benefits/Drawbacks of exercising. Subject to balancing
        final int sleepCost = 10;
        final int hungerCost = 5;
        final int healthGain = 10;

        sleep -= sleepCost;
        if (sleep < 0) {
            sleep = 0;
        }

        hunger -= hungerCost;
        if (hunger < 0) {
            hunger = 0;
        }

        health += healthGain;
        if (health > maxHealth) {
            health = maxHealth;
        }

        /**
         * Increase score when exercising
         */
        score += 50;
    }

    /**
     * Takes the pet to the vet to increase health.
     */
    public void takeToVet() {
        final int healValue = 50;
        health += healValue;
        if (health > maxHealth) {
            health = maxHealth;
        }

        /**
         * Decrease score when visiting vet
         */
        score -= 500;
    }

    /**
     * Revives the pet to full health. Only accessible to parents.
     */
    public void revivePet() {
        this.health = maxHealth;
        this.sleep = maxSleep;
        this.hunger = maxHunger;
        this.happiness = maxHappiness;
        this.state = PetState.NORMAL;
    }

    /**
     * Sets the pet's health to a new value.
     *
     * @param health The new health value.
     */
    public void setHealth(int health) {
        this.health = Math.max(0, Math.min(maxHealth, health));
        updateState();
    }

    /**
     * Getters and Setters
     *
     * @return The desired info.
     */
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public PetType getType() {
        return type;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getSleep() {
        return sleep;
    }

    public int getMaxSleep() {
        return maxSleep;
    }

    public int getHunger() {
        return hunger;
    }

    public int getMaxHunger() {
        return maxHunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getMaxHappiness() {
        return maxHappiness;
    }

    public PetState getState() {
        return state;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {this.score = score;}

    public void updateScore(int score) {
        this.score += score;
    }

    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public void setSleep(int sleep) {
        this.sleep = sleep;
    }

    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    /**
     * Gets the sprite path for the current pet state and type.
     *
     * @return The path to the sprite image.
     */
    public String getSpritePath() {
        String stateName = state.name().toLowerCase();
        String typeName = type.getName().toLowerCase();
        return "/org/group70/Textures/" + typeName + "_" + stateName + ".png";
    }
}

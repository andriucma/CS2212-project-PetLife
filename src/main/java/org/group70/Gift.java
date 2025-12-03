package org.group70;

/**
 * @author Anthony Stefaunto Implementation of the item interface, used to
 * restore a pet's happiness.
 * <p>
 * Gifts don't affect health or hunger. View {@link Food} class for health and
 * hunger restoration items.
 *
 * @param name Name of the specified gift item.
 * @param happinessRestore Amount of happiness restored by given to pet.
 */
public record Gift(String name, int happinessRestore) implements Item {

    /**
     * {@inheritDoc}
     */
    @Override
    public int healthRestore() {
        return 0; // Gifts don't affect health
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hungerRestore() {
        return 0; // Gifts don't affect hunger
    }
}

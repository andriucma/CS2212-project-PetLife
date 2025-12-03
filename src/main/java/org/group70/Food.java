package org.group70;

/**
 * @author Anthony Stefanuto Implementation of the item interface, used to
 * restore a pet's hunger and health
 * <p>
 * Food does not affect happiness. View {@link Gift} class for happiness
 * restoration items.
 *
 * @param name Name of the specified food item
 * @param healthRestore Amount of health restored after consumption.
 * @param hungerRestore Amount of hunger stored after consumption.
 */
public record Food(String name, int healthRestore, int hungerRestore) implements Item {

    /**
     * {@inheritDoc}
     */
    @Override
    public int happinessRestore() {
        /**
         * Foods don't affect happiness
         */
        return 0;
    }
}

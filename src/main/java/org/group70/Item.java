package org.group70;

/**
 * @author Anthony Stefaunto Interface for create of items used to restore pet
 * stats. Items will alter a combination oof health, hunger, and happiness
 * depending on their given values.
 */
public interface Item {

    /**
     * Gets the name of the item.
     *
     * @return Name of the item
     */
    String name();

    /**
     * Gets amount of health restored by item
     *
     * @return health restoration value
     */
    int healthRestore();

    /**
     * Gets amount of hunger restored by item
     *
     * @return hunger restoration value
     */
    int hungerRestore();

    /**
     * Gets amount of happiness restored by item
     *
     * @return happiness restoration value
     */
    int happinessRestore();
}

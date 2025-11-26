package de.tum.cit.aet;

/**
 * SpellType Enum
 * <p>
 * This enum defines the different types of spells available in the spell system:
 * </p>
 * <ul>
 *   <li><code>FIRE</code></li>
 *   <li><code>ICE</code></li>
 *   <li><code>LIGHTNING</code></li>
 *   <li><code>EARTH</code></li>
 * </ul>
 */
public enum SpellType {
    FIRE,
    ICE,
    LIGHTNING,
    EARTH;

    /**
     * Returns the default potency for each spell type.
     * <p>
     * The potency values are:
     * </p>
     * <ul>
     *   <li>For <strong>FIRE</strong> -> <code>80</code>.</li>
     *   <li>For <strong>ICE</strong> -> <code>70</code>.</li>
     *   <li>For <strong>LIGHTNING</strong> -> <code>90</code>.</li>
     *   <li>For <strong>EARTH</strong> -> <code>75</code>.</li>
     * </ul>
     *
     * @return <code>int</code> representing the default potency for the corresponding spell type.
     */
    public int getDefaultPotency() {
        switch (this) {
            case FIRE:
                return 80;
            case ICE:
                return 70;
            case LIGHTNING:
                return 90;
            case EARTH:
                return 75;
            default:
                return 0;
        }
    }
}
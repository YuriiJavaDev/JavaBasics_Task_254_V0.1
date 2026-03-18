package com.yurii.pavlenko;

/**
 * Represents a virtual smart lamp with encapsulated state.
 */
public class SmartLamp {
    private boolean isCurrentlyOn;

    /**
     * Default constructor: initializes the lamp to the OFF state.
     */
    public SmartLamp() {
        this.isCurrentlyOn = false;
    }

    /**
     * Standard boolean getter (using 'is' prefix).
     */
    public boolean isCurrentlyOn() {
        return isCurrentlyOn;
    }

    /**
     * Standard setter to change the lamp state.
     */
    public void setCurrentlyOn(boolean newState) {
        this.isCurrentlyOn = newState;
    }
}
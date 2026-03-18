package com.yurii.pavlenko;

/**
 * Entry point to test the smart device interaction.
 */
public class Solution {

    public static void main(String[] args) {
        // Create the lamp instance (initial state is false/off)
        SmartLamp lamp = new SmartLamp();

        // Turn the lamp ON
        lamp.setCurrentlyOn(true);

        // Verify the state change using the boolean getter
        System.out.println(lamp.isCurrentlyOn());
    }
}
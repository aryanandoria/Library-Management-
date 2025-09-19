package com.libranet.util;

import com.libranet.exceptions.InvalidDurationException;

public class DurationParser {

    // Parses a string like "5d" into integer days
    public static int parseDuration(String input) {
        if (input == null || input.length() < 2) {
            throw new InvalidDurationException("Invalid duration format.");
        }
        try {
            int value = Integer.parseInt(input.substring(0, input.length() - 1));
            char unit = input.charAt(input.length() - 1);

            if (unit == 'd') {
                return value;
            } else {
                throw new InvalidDurationException("Unsupported time unit: " + unit);
            }
        } catch (NumberFormatException e) {
            throw new InvalidDurationException("Duration must start with a number.");
        }
    }
}

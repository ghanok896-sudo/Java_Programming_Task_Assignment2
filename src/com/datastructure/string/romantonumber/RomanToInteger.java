package com.datastructure.string.romantonumber;

import java.util.HashMap;
import java.util.Map;

public class RomanToInteger {

    public int convertRomanToInteger(String romanNumber) {

        Map<Character, Integer> romanValueMap = new HashMap<>();

        romanValueMap.put('I', 1);
        romanValueMap.put('V', 5);
        romanValueMap.put('X', 10);
        romanValueMap.put('L', 50);
        romanValueMap.put('C', 100);
        romanValueMap.put('D', 500);
        romanValueMap.put('M', 1000);   //MCMXCIV

        int result = 0;

        for (int index = 0; index < romanNumber.length(); index++) {

            int currentValue =
                    romanValueMap.get(romanNumber.charAt(index));

            // Check if next symbol exists
            if (index < romanNumber.length() - 1) {

                int nextValue =
                        romanValueMap.get(romanNumber.charAt(index + 1));

                // Subtraction case
                if (currentValue < nextValue) {
                    result = result - currentValue;
                } else {
                    result = result + currentValue;
                }

            } else {

                result = result + currentValue;
            }
        }

        return result;
    }
}
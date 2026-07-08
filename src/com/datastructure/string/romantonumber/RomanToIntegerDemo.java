package com.datastructure.string.romantonumber;

public class RomanToIntegerDemo {

    public static void main(String[] args) {

        RomanToInteger romanConverter = new RomanToInteger();

        String romanNumber = "MCMXCIV";

        int integerValue =
                romanConverter.convertRomanToInteger(romanNumber);

        System.out.println("Roman Number : " + romanNumber);
        System.out.println("Integer Value : " + integerValue);
    }
}
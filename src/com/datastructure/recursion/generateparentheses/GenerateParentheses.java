package com.datastructure.recursion.generateparentheses;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {

    public List<String> generateParentheses(int numberOfPairs) {

        List<String> validParentheses = new ArrayList<>();

        generateCombinations(
                0,
                0,
                numberOfPairs,
                "",
                validParentheses);

        return validParentheses;
    }

    private void generateCombinations(int openParentheses,
                                      int closeParentheses,
                                      int numberOfPairs,
                                      String currentCombination,
                                      List<String> validParentheses) {

        if (currentCombination.length() == numberOfPairs * 2) {

            validParentheses.add(currentCombination);
            return;
        }

        if (openParentheses < numberOfPairs) {   

            generateCombinations(
                    openParentheses + 1,
                    closeParentheses,
                    numberOfPairs,
                    currentCombination + "(",
                    validParentheses);
        }

        if (closeParentheses < openParentheses) {

            generateCombinations(
                    openParentheses,
                    closeParentheses + 1,
                    numberOfPairs,
                    currentCombination + ")",
                    validParentheses);
        }
    }
}
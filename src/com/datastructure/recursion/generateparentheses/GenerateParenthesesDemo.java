package com.datastructure.recursion.generateparentheses;

import java.util.List;

public class GenerateParenthesesDemo {

    public static void main(String[] args) {

        int numberOfPairs = 3;

        GenerateParentheses generateParentheses =
                new GenerateParentheses();

        List<String> result =
                generateParentheses.generateParentheses(numberOfPairs);

        System.out.println("Number of Pairs : " + numberOfPairs);

        System.out.println("Valid Parentheses");

        for (String parentheses : result) {

            System.out.println(parentheses);
        }
    }
}
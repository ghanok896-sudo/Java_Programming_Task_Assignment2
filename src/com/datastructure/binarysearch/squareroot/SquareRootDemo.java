package com.datastructure.binarysearch.squareroot;

public class SquareRootDemo {

    public static void main(String[] args) {

        int number = 4;

        SquareRoot squareRoot = new SquareRoot();

        int result = squareRoot.findSquareRoot(number);

        System.out.println("Input Number : " + number);
        System.out.println("Square Root  : " + result);
    }
}
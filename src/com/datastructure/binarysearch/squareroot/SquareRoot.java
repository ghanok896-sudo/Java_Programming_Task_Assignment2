package com.datastructure.binarysearch.squareroot;

public class SquareRoot {

    public int findSquareRoot(int number) {

        if (number == 0 || number == 1) { 
            return number;
        }

        int left = 1;
        int right = number;
        int answer = 0;

        while (left <= right) {
                                                       //left......right
            int middle = left + (right - left) / 2;   // 1...........25

            long square = (long) middle * middle;   //46341   //2147483647

            if (square == number) {    //25 5 25 
                return middle;
            }
                                              // left    right
            if (square < number) {             //20 4 16  //1 2 3 4
                answer = middle;
                left = middle + 1;
            } else {
                right = middle - 1;  
            }
        }

        return answer;
    }
}
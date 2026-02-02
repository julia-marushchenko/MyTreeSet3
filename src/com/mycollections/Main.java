/**
 *  Java program to find smaller or equal number from TreeSet.
 */
package com.mycollections;

import java.util.TreeSet;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty TreeSet.
        TreeSet<Integer> mySet = new TreeSet<>();

        // Adding elements to mySet.
        mySet.add(4);
        mySet.add(5);
        mySet.add(2);
        mySet.add(7);
        mySet.add(9);
        mySet.add(11);
        mySet.add(13);
        mySet.add(17);

        // Printing elements of mySet to console.
        System.out.println(mySet);

        //Finding smaller or equal number in mySet and printing to console.
        int number = mySet.floor(6);
        System.out.println(number); // Output: 5.

        //Finding smaller or equal number in mySet and printing to console.
        int number1 = mySet.floor(3);
        System.out.println(number1); // Output: 2.

        //Finding smaller or equal number in mySet and printing to console.
        int number2 = mySet.floor(4);
        System.out.println(number2); // Output: 4.

        try {

            //Finding smaller or equal number in mySet and printing to console.
            int number3 = mySet.floor(1);
            System.out.println(number3); // Output: NullPointerException.

        } catch (NullPointerException ex) {

            // Printing trace of exception.
            ex.printStackTrace();

        }
    }
}
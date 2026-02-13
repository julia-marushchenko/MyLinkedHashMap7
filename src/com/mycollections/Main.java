/**
 *  Java program to demonstrate LinkedHashMap.
 */

package com.mycollections;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty LinkedHashMap.
        Map<Integer, String> myMap = new LinkedHashMap<>();

        // Checking that myMap is empty.
        System.out.println(myMap.isEmpty()); // Output: true

        // Adding elements to myMap.
        myMap.put(1, "One");
        myMap.put(2, "Two");
        myMap.put(3, "Three");
        myMap.put(4, "Four");
        myMap.put(5, "Five");
        myMap.put(6, "Six");
        myMap.put(7, "Seven");
        myMap.put(8, "Eight");
        myMap.put(9, "Nine");

        // Printing size of myMap to console.
        System.out.println(myMap.size()); // Output: 9

        // Printing elements of myMap to console.
        System.out.println(myMap); // Output: {1=One, 2=Two, 3=Three, 4=Four, 5=Five, 6=Six, 7=Seven, 8=Eight, 9=Nine}

        // Printing element with key 9 to console.
        System.out.println(myMap.get(9)); // Output: Nine

        // Deleting all elements from myMap.
        myMap.clear();

        // Checking that myMap is empty.
        System.out.println("MyMap size is " + myMap.size()); // Output: 0

    }
}
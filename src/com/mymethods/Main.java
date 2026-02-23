/**
 *  Java program to demonstrate this keyword.
 */
package com.mymethods;

/**
 *  Main class.
 */
public class Main {

    // Entry point for JVM.
    public static void main(String[] args) {

        // Creating instance of a class with default constructor.
        Client cl = new Client();
        cl.print(); // Output: Client without name

        // Creating instance of a class with default constructor.
        Client cl1 = new Client("Tschibo");
        cl1.print(); // Output: Tschibo

    }
}

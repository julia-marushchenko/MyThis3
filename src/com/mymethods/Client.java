package com.mymethods;

public class Client {

    // Name of client.
    String name;

    // Default constructor.
    public Client() {
        this.name = "Client without name";
    }

    // Constructor of a class Client.
    public Client(String name) {

        this.name = name;

    }

    // Method to print name.
    private void printName(String name) {

        System.out.println(name);

    }

    // Method to print info.
    public void print() {

       this.printName(name);

    }
}

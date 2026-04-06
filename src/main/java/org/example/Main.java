package org.example;

public class Main {

    public static void main(String[] args) {

        // Case 1: No arguments → default message
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Case 2: Join all names with ", "
        String names = String.join(", ", args);

        // Print final greeting
        System.out.println("Hello, " + names + "!");
    }
}
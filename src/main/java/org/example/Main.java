package org.example;

public class Main {


        public static void main(String[] args) {

            // Case 1: No arguments provided → default message
            if (args.length == 0) {
                System.out.println("Hello, World!");
                return;
            }

            // Case 2: Arguments provided → build comma-separated names
            StringBuilder nameBuilder = new StringBuilder();
            boolean first = true;

            for (String name : args) {
                if (!first) {
                    nameBuilder.append(", ");
                }
                nameBuilder.append(name);
                first = false;
            }

            // Print final greeting
            System.out.println("Hello, " + nameBuilder.toString() + "!");

    }
}




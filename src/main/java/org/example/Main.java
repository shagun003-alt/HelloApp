package org.example;




    public class Main {

        public static void main(String[] args) {

            // Case 1: No arguments → default message
            if (args.length == 0) {
                System.out.println("Hello, World!");
                return;
            }

            // Case 2: Build names with trailing delimiter
            StringBuilder nameBuilder = new StringBuilder();

            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove last ", "
            String names = nameBuilder.substring(0, nameBuilder.length() - 2);

            // Print final greeting
            System.out.println("Hello, " + names + "!");
        }
    }
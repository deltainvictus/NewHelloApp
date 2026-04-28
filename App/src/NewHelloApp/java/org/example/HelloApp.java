package org.example;

public class HelloApp {
    public static void main(String[] args) {

        // Validate input
        if (args.length == 0) {
            System.out.println("Error: Please provide your name as a command-line argument.");
            return;
        }

        String name = args[0];

        System.out.println("Hello, " + name);
    }
}


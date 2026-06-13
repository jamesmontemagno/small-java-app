package com.example;

public class App {
    public static void main(String[] args) {
        String name = args.length > 0 ? args[0] : "Java friend";
        System.out.println("Hello, " + name + "!");
        System.out.println("The app is ready to run in IntelliJ.");
    }

    public static String greeting(String name) {
        return "Hello, " + name + "!";
    }
}

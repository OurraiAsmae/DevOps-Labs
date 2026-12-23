package com.example;

public class App {
    public static String getGreeting() {
        return "Bonjour";
    }

    public static void main(String[] args) {
        int x = 10;
        if (x == 10) {
            System.out.println(getGreeting());
        }
        // Code smell volontaire du Lab 7 : variable locale non utilisée (détectée par SonarQube)
        int y = 20;
        System.out.println("Au revoir");
    }
}

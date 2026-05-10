package org.example.app;

import java.util.Scanner;

public class ConsoleUI {

    private final Scanner scanner;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
    }

    public void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(title);
        System.out.println("==================================================");
    }

    public void printOption(int number, String text) {
        System.out.println(number + ". " + text);
    }

    public int readChoice(String message) {
        while (true) {
            try {
                System.out.print(message);

                return Integer.parseInt(scanner.nextLine());

            } catch (NumberFormatException e) {
                printError("Invalid number.");
            }
        }
    }

    public String readLine(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public String readPassword(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    public void printSuccess(String message) {
        System.out.println("[SUCCESS] " + message);
    }

    public void printError(String message) {
        System.out.println("[ERROR] " + message);
    }

    public void printInfo(String message) {
        System.out.println("[INFO] " + message);
    }

    public void waitForEnter() {
        System.out.println();
        System.out.println("Press ENTER to continue...");
        scanner.nextLine();
    }
}
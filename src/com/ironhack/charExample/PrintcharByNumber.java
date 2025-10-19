package com.ironhack.charExample;

import java.util.Scanner;

public class PrintCharByNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number between 33 and 126: ");

        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();

            if (number >= 33 && number <= 126) {
                System.out.println("The character is " + (char) number);
            } else {
                System.out.println("Number is out of range.");
            }
        } else {
            System.out.println("Invalid input. Please enter a number.");
        }

        scanner.close();
    }
}
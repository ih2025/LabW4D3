package com.ironhack.charExample;

public class PrintChararters {
    public static void main(String[] args) {
        // Print lowercase letters
        System.out.println("Lowercase letters:");
        for(char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + " ");
        }
        System.out.println("\n");

        // Extra: print uppercase and lowercase together
        System.out.println("Uppercase and lowercase letters:");
        for(char c = 'A'; c <= 'Z'; c++) {
            System.out.print(c + " ");
        }
        for(char c = 'a'; c <= 'z'; c++) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}


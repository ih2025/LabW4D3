package com.ironhack.bars;

import java.util.Scanner;

public class ElectionDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueElection = true;

        // Instanciar 5 partidos
        Partido[] parties = {
                new Partido("Party A"),
                new Partido("Party B"),
                new Partido("Party C"),
                new Partido("Party D"),
                new Partido("Party E")
        };

        while (continueElection) {
            int total = 0;

            // Pedir porcentaje de votos para cada partido
            for (Partido p : parties) {
                int percentage = -1;
                while (percentage < 0 || percentage > 100) {
                    System.out.print("Enter percentage for " + p.getName() + ": ");
                    if (scanner.hasNextInt()) {
                        percentage = scanner.nextInt();
                        if (percentage < 0 || percentage > 100) {
                            System.out.println("Percentage must be between 0 and 100.");
                        }
                    } else {
                        System.out.println("Invalid input. Enter an integer.");
                        scanner.next(); // Limpiar input inválido
                    }
                }
                p.setPercentage(percentage);
                total += percentage;
            }

            // Control: total porcentaje > 100%
            if (total > 100) {
                System.out.println("Warning: Total percentage exceeds 100%!");
            }

            // Mostrar resultados con barras
            Metodos.mostrarResultado(parties);

            // Preguntar si quiere actualizar resultados
            char update;
            do {
                System.out.print("Update results? (S/N): ");
                String input = scanner.next().trim().toUpperCase(); // may/min control
                update = input.charAt(0);
            } while (update != 'S' && update != 'N');

            if (update == 'S') {
                Metodos.limpiarPantalla();
            } else {
                Metodos.limpiarPantalla();
                System.out.println("See you next time!");
                continueElection = false;
            }
        }

        scanner.close();
    }
}

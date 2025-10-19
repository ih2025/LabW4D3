package com.ironhack.bars;

public class Metodos {

    // Mostrar barras de resultados electorales
    public static void mostrarResultado(Partido[] partidos) {
        System.out.println("\nElection Results: \n");
        for (Partido p : partidos) {
            System.out.print(p.getName() + " [" + p.getPercentage() + "%]: ");
            for (int i = 0; i < p.getPercentage(); i++) {
                System.out.print("#");  // Puedes cambiar # por otro carácter
            }
            System.out.println();
        }
    }

    // Limpiar pantalla (aproximación para consola de IntelliJ)
    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    // Esperar a que el usuario apriete Enter
    public static void aprietaEnter() {
        System.out.println("\nPress Enter to continue...");
        try {
            System.in.read();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

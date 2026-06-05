package util;

import java.util.Scanner;

public class Consola {
    private static final Scanner scanner = new Scanner(System.in);

    public static double leerDouble(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextDouble()) {
            System.out.print("Entrada inválida. " + mensaje);
            scanner.next();
        }
        return scanner.nextDouble();
    }

    public static int leerInt(String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Opción inválida. " + mensaje);
            scanner.next();
        }
        return scanner.nextInt();
    }
}
package controlador;

import modelo.*;
import util.Consola;

public class Calculadora {

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            System.out.println("\n=== CALCULADORA POO ===");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            
            int opcion = Consola.leerInt("Selecciona una opción: ");
            
            if (opcion >= 1 && opcion <= 4) {
                double num1 = Consola.leerDouble("Ingresa el primer número: ");
                double num2 = Consola.leerDouble("Ingresa el segundo número: ");
                
                Operacion operacion = seleccionarOperacion(opcion, num1, num2);
                
                if (operacion != null) {
                    System.out.println("\n---------------------------------");
                    System.out.println("Ejecutando operación: " + operacion.nombre());
                    System.out.println("Resultado: " + operacion.calcular());
                    System.out.println("---------------------------------");
                }
            } else if (opcion == 5) {
                salir = true;
                System.out.println("Saliendo de la calculadora. ¡Hasta luego!");
            } else {
                System.out.println("Opción no válida, intenta de nuevo.");
            }
        }
    }

    private Operacion seleccionarOperacion(int opcion, double a, double b) {
        return switch (opcion) {
            case 1 -> new Suma(a, b);
            case 2 -> new Resta(a, b);
            case 3 -> new Multiplicacion(a, b);
            case 4 -> new Division(a, b);
            default -> null;
        };
    }
}
package modelo;

public class Division extends Operacion {
    public Division(double a, double b) {
        super(a, b);
    }

    @Override
    public double calcular() {
        if (b == 0) {
            System.out.println("¡Error: División por cero!");
            return Double.NaN;
        }
        return a / b;
    }

    @Override
    public String nombre() {
        return "División";
    }
}
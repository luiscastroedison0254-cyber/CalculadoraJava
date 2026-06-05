package modelo;

public class Multiplicacion extends Operacion {
    public Multiplicacion(double a, double b) {
        super(a, b);
    }

    @Override
    public double calcular() {
        return a * b;
    }

    @Override
    public String nombre() {
        return "Multiplicación";
    }
}

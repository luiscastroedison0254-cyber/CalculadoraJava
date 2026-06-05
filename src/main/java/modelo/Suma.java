package modelo;

public class Suma extends Operacion {
    public Suma(double a, double b) {
        super(a, b);
    }

    @Override
    public double calcular() {
        return a + b;
    }

    @Override
    public String nombre() {
        return "Suma";
    }
}
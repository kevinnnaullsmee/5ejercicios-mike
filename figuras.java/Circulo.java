public class Circulo extends Figura {
    private double radioPrincipal;

    public Circulo(double radioPrincipal) {
        super("Círculo");
        this.radioPrincipal = radioPrincipal;
    }

    public double getRadioPrincipal() {
        return radioPrincipal;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radioPrincipal * radioPrincipal;
    }
}

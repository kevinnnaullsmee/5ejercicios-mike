public class Alimento extends producto {
    private double gramos;

    public Alimento(String titulo, double costoBase, double gramos) {
        super(titulo, costoBase);
        this.gramos = gramos;
    }

    public double getGramos() {
        return gramos;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Alimento: " + getTitulo() + ", Precio: " + getCostoBase() + ", Peso: " + gramos + "g");
    }
}

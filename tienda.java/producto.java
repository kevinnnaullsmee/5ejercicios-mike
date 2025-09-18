public class producto {
    private String titulo;
    private double costoBase;

    public producto(String titulo, double costoBase) {
        this.titulo = titulo;
        this.costoBase = costoBase;
    }

    public String getTitulo() {
        return titulo;
    }

    public double getCostoBase() {
        return costoBase;
    }

    public void mostrarInfo() {
        System.out.println("Producto: " + titulo + ", Precio: " + costoBase);
    }
}

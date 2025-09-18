public abstract class Figura {
    protected String categoria;

    public Figura(String categoria) {
        this.categoria = categoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public abstract double calcularArea();
}

public class Carro extends vehiculo {
    private int rapidez;

    public Carro(String fabricante, String referencia, String tono, int rapidez) {
        super(fabricante, referencia, tono);
        this.rapidez = rapidez;
    }

    public int getRapidez() {
        return rapidez;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Carro: " + getFabricante() + " " + getReferencia() + ", Color: " + getTono() + ", Velocidad: " + rapidez + " km/h");
    }
}

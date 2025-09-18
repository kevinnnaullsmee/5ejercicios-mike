public class vehiculo {
    private String fabricante;
    private String referencia;
    private String tono;

    public vehiculo(String fabricante, String referencia, String tono) {
        this.fabricante = fabricante;
        this.referencia = referencia;
        this.tono = tono;
    }

    public String getFabricante() {
        return fabricante;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getTono() {
        return tono;
    }

    public void mostrarDetalles() {
        System.out.println("Vehículo: " + fabricante + " " + referencia + ", Color: " + tono);
    }
}

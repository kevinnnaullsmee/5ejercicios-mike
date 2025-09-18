public class empleado {
    private String titulo;
    private int anios;
    private double sueldoBase;

    public empleado(String titulo, int anios, double sueldoBase) {
        this.titulo = titulo;
        this.anios = anios;
        this.sueldoBase = sueldoBase;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnios() {
        return anios;
    }

    public double getSueldoBase() {
        return sueldoBase;
    }

    public void mostrarDetalles() {
        System.out.println("Empleado: " + titulo + ", Años: " + anios + ", Sueldo: " + sueldoBase);
    }
}

public class gerente extends empleado {
    private String departamento;

    public gerente(String titulo, int anios, double sueldoBase, String departamento) {
        super(titulo, anios, sueldoBase);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Gerente: " + getTitulo() + ", Años: " + getAnios() + ", Sueldo: " + getSueldoBase() + ", Departamento: " + departamento);
    }
}

public class MainEmpleado {
    public static void main(String[] args) {
        empleado persona1 = new empleado("Carlos", 30, 2500.0);
        gerente jefe = new gerente("Ana", 40, 4000.0, "Recursos Humanos");

        persona1.mostrarDetalles();
        jefe.mostrarDetalles();
    }
}

public class SistemaVehiculos {
    public static void main(String[] args) {
        vehiculo moto = new vehiculo("Yamaha", "XJ6", "Negro");
        Carro deportivo = new Carro("Ferrari", "488", "Rojo", 330);

        moto.mostrarDetalles();
        deportivo.mostrarDetalles();
    }
}

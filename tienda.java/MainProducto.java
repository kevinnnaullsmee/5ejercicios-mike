public class MainProducto {
    public static void main(String[] args) {
        producto item1 = new producto("Silla Gamer", 350.0);
        Alimento comida1 = new Alimento("Galletas", 2.5, 500);

        item1.mostrarInfo();
        comida1.mostrarInfo();
    }
}

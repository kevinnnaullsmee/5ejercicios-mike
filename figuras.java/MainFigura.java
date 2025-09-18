public class MainFigura {
    public static void main(String[] args) {
        Figura redondo = new Circulo(7.5);

        System.out.println("Figura: " + redondo.getCategoria());
        System.out.println("Área: " + redondo.calcularArea());
    }
}

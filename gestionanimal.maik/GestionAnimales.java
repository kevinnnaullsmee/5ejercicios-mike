public class GestionAnimales {
    public static void main(String[] args) {
        animal generico = new animal("Felino", 5);
        perro mascota = new perro("Canino", 3, "Labrador");

        generico.emitirSonido();
        mascota.emitirSonido();

        System.out.println("Animal: " + generico.getEspecie() + ", Edad: " + generico.getAnios());
        System.out.println("Perro: " + mascota.getEspecie() + ", Edad: " + mascota.getAnios() + ", Raza: " + mascota.getRazaPrincipal());
    }
}

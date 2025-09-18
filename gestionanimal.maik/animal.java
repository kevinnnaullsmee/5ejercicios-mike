public class animal {
    private String especie;
    private int anios;

    public animal(String especie, int anios) {
        this.especie = especie;
        this.anios = anios;
    }

    public String getEspecie() {
        return especie;
    }

    public int getAnios() {
        return anios;
    }

    public void emitirSonido() {
        System.out.println("El animal hace un sonido genérico.");
    }
}

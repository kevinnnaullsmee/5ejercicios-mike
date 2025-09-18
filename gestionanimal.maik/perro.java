public class perro extends animal {
    private String razaPrincipal;

    public perro(String especie, int anios, String razaPrincipal) {
        super(especie, anios);
        this.razaPrincipal = razaPrincipal;
    }

    public String getRazaPrincipal() {
        return razaPrincipal;
    }

    @Override
    public void emitirSonido() {
        System.out.println("El perro ladra: Guau guau!");
    }
}

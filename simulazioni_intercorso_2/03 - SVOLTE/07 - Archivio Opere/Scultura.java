public class Scultura extends Opera {

    private final String materiale;

    public Scultura(String codiceInventario, String titolo, int annoAcquisizione, String materiale) {
        super(codiceInventario, titolo, annoAcquisizione);
        this.materiale = materiale;
    }

    public String getMateriale() {
        return materiale;
    }

    @Override
    public String toString() {
        return super.toString() + "\nMateriale: " + materiale;
    }
}

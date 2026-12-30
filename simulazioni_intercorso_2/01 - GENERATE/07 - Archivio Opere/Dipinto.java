public class Dipinto extends Opera {

    private final String tecnica;

    public Dipinto(String codiceInventario, String titolo, int annoAcquisizione, String tecnica) {
        super(codiceInventario, titolo, annoAcquisizione);
        this.tecnica = tecnica;
    }

    public String getTecnica() {
        return tecnica;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTecnica: " + tecnica;
    }
}

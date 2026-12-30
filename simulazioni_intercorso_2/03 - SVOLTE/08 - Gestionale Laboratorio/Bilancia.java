public class Bilancia extends Attrezzatura {

    private final int portataMassima;

    public Bilancia(String codiceInventario, String nome, int annoAcquisizione,
                    int portataMassima) {
        super(codiceInventario, nome, annoAcquisizione);
        this.portataMassima = portataMassima;
    }

    public int getPortataMassima() {
        return portataMassima;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nPortata massima (g): " + portataMassima;
    }
}

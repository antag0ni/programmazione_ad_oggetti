public class BiciclettaElettrica extends VeicoloNoleggio {

    private int numeroRapporti;

    public BiciclettaElettrica(int codiceVeicolo, String modello, int caricaMassima,
                               int annoImmissione, int numeroRapporti) {
        super(codiceVeicolo, modello, caricaMassima, annoImmissione);
        this.numeroRapporti = numeroRapporti;
    }

    public int getNumeroRapporti() {
        return numeroRapporti;
    }

    @Override
    public void effettuaControllo() {
        System.out.println("Bicicletta " + getCodiceVeicolo() + ": controllo trasmissione");
    }
}

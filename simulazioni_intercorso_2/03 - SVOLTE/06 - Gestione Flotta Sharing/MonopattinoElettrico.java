public class MonopattinoElettrico extends VeicoloNoleggio {

    private double pressionePneumatici;

    public MonopattinoElettrico(int codiceVeicolo, String modello, int caricaMassima,
                                 int annoImmissione, double pressionePneumatici) {
        super(codiceVeicolo, modello, caricaMassima, annoImmissione);
        this.pressionePneumatici = pressionePneumatici;
    }

    public double getPressionePneumatici() {
        return pressionePneumatici;
    }

    @Override
    public void effettuaControllo() {
        System.out.println("Monopattino " + getCodiceVeicolo() + ": controllo pneumatici");
    }
}

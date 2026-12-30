public class Microscopio extends Attrezzatura {

    private final int ingrandimentoMassimo;

    public Microscopio(String codiceInventario, String nome, int annoAcquisizione,
                       int ingrandimentoMassimo) {
        super(codiceInventario, nome, annoAcquisizione);
        this.ingrandimentoMassimo = ingrandimentoMassimo;
    }

    public int getIngrandimentoMassimo() {
        return ingrandimentoMassimo;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\nIngrandimento massimo: " + ingrandimentoMassimo;
    }
}

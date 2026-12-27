// Importare ulteriori package, ove necessario

import java.util.Objects;

public class Trattore {
    
    // Attributi
    private final int idTelaio;
    private final String modello;
    private final int peso;
    private final int annoImmatricolazione;

    // Costruttore
    
    public Trattore(int idTelaio, String modello, int peso, int annoImmatricolazione) {
        
        // Completare
        this.idTelaio = idTelaio;
        this.modello = modello;
        this.peso = peso;
        this.annoImmatricolazione = annoImmatricolazione;
        
    }

    // Getter
    public int getIdTelaio() {
        return idTelaio;
    }

    public String getModello() {
        return modello;
    }

    public int getPeso() {
        return peso;
    }

    public int getAnno() {
        return annoImmatricolazione; 
    }
   
    // Comportamenti
    
    public void eseguiAzione() {
        
        // Completare
        System.out.println("Trattore ID: " + this.idTelaio);
        System.out.println("  + in azione...");
        
    }
    
    // Override dei metodi
    @Override
    public int hashCode() {
        return Objects.hashCode(idTelaio);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (this == obj) return true;
        if (!(obj instanceof Trattore)) return false;

        Trattore that = (Trattore) obj;
        return ((Integer)this.idTelaio).equals(((Integer)that.idTelaio));
    }

    @Override
    public String toString() {
        return String.format("ID Telaio = %d%nModello = %s%nPeso (kg) = %d%nAnno Immatricolazione = %d%n", idTelaio, modello, peso, annoImmatricolazione);
    }
    
}

import java.io.IOException;

public class TestMain {

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ArchivioOpere archivio = new ArchivioOpere();

        Opera o1 = new Opera("OP-100", "Studio di luce", 2020);
        Dipinto o2 = new Dipinto("OP-101", "Figure in blu", 2019, "Tempera");
        Dipinto o3 = new Dipinto("OP-102", "La forma del vento", 2018, "Olio su tela");
        Scultura o4 = new Scultura("OP-103", "Equilibrio", 2021, "Bronzo");

        System.out.println("--- Inserimento opere ---");
        System.out.println(archivio.aggiungiOpera(o1));
        System.out.println(archivio.aggiungiOpera(o2));
        System.out.println(archivio.aggiungiOpera(o3));
        System.out.println(archivio.aggiungiOpera(o4));
        System.out.println("Duplicato rifiutato: "
                + !archivio.aggiungiOpera(new Scultura("OP-102", "Copia", 2022, "Marmo")));

        System.out.println("\nRicerca per codice inventario:");
        System.out.println(archivio.cercaOpera("OP-102"));

        System.out.println("\nRimozione OP-103: " + archivio.rimuoviOpera("OP-103"));
        System.out.println("\n--- Archivio corrente ---");
        System.out.println(archivio);

        archivio.salvaArchivio("archivio_opere.dat");
        ArchivioOpere backup = ArchivioOpere.caricaArchivio("archivio_opere.dat");

        System.out.println("--- Archivio caricato ---");
        System.out.println(backup);
        System.out.println("Archivi uguali: " + archivio.toString().equals(backup.toString()));
    }
}

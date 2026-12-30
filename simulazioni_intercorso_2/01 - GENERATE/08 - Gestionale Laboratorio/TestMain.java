public class TestMain {

    public static void main(String[] args) {
        GestoreAttrezzature gestore = new GestoreAttrezzature();

        Attrezzatura a1 = new Attrezzatura(
                "LAB-200", "Tavolo ottico", 2019);
        Attrezzatura a2 = new Bilancia(
                "LAB-201", "Bilancia Analitica", 2021, 500);
        Attrezzatura a3 = new Microscopio(
                "LAB-203", "Microscopio Zenit", 2022, 1000);
        Attrezzatura a4 = new Bilancia(
                "LAB-204", "Bilancia Portatile", 2023, 300);

        System.out.println("--- Inserimento attrezzature ---");
        gestore.aggiungiAttrezzatura(a1);
        gestore.aggiungiAttrezzatura(a2);
        gestore.aggiungiAttrezzatura(a3);
        gestore.aggiungiAttrezzatura(a4);
        gestore.aggiungiAttrezzatura(
                new Microscopio("LAB-203", "Copia", 2024, 800));

        System.out.println("\nRicerca per codice inventario:");
        System.out.println(gestore.cercaAttrezzatura("LAB-203"));

        gestore.rimuoviAttrezzatura("LAB-204");
        System.out.println("\n=== Inventario laboratorio ===");
        System.out.println(gestore);

        gestore.esportaInventario("inventario_laboratorio.csv");
        System.out.println("\nStampa file CSV");
        Utility.leggiCSV("inventario_laboratorio.csv");

        GestoreAttrezzature importato = new GestoreAttrezzature();
        importato.importaInventario("inventario_laboratorio.csv");
        System.out.println("\n=== Inventario importato ===");
        System.out.println(importato);
    }
}

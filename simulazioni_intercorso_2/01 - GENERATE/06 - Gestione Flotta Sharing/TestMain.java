public class TestMain {

    public static void main(String[] args) {

        VeicoloNoleggio v1 = new VeicoloNoleggio(1001, "UrbanoBase", 75, 2022);
        VeicoloNoleggio v2 = new VeicoloNoleggio(1002, "UrbanoBase", 80, 2023);
        BiciclettaElettrica b1 = new BiciclettaElettrica(3001, "BikeOne", 90, 2021, 9);
        MonopattinoElettrico m1 = new MonopattinoElettrico(4001, "ScootPro", 45, 2024, 3.5);
        BiciclettaElettrica b2 = new BiciclettaElettrica(3002, "CityBike", 85, 2023, 7);

        System.out.println("--- Inizio controlli ---");
        v1.effettuaControllo();
        v2.effettuaControllo();
        b1.effettuaControllo();
        m1.effettuaControllo();
        b2.effettuaControllo();
        System.out.println("--- Fine controlli ---");

        GestoreFlottaNoleggio flotta = new GestoreFlottaNoleggio();
        flotta.aggiungiVeicolo(v1);
        flotta.aggiungiVeicolo(v2);
        flotta.aggiungiVeicolo(b1);
        flotta.aggiungiVeicolo(m1);
        flotta.aggiungiVeicolo(b2);
        flotta.rimuoviVeicolo(3002);

        System.out.println("\n=== Flotta Sharing ===");
        System.out.println(flotta.toString());

        flotta.esportaFlotta("export.csv");
        System.out.println("\n--- Stampa file CSV ---");
        Utility.leggiCSV("export.csv");

        System.out.println("\n--- Import back-up ---");
        GestoreFlottaNoleggio backup = flotta.importaFlotta("export.csv");
        System.out.println("\n=== Flotta Sharing (back-up) ===");
        System.out.println(backup.toString());
    }
}

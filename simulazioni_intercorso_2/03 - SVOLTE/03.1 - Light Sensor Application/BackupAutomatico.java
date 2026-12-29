// Inserire import

import java.io.File;

public class BackupAutomatico implements Runnable {

    // Completare la classe
    private final LightSensorReport report;
    private final String nomefile;
    private final int intervallo; //interavallo di salvataggio in ms

    public BackupAutomatico(LightSensorReport report, String nomefile, int intervallo) {
        this.report = report;
        this.nomefile = nomefile;
        this.intervallo = intervallo;
    }

    @Override
    public void run() {
        System.out.println("[BackupAutomatico] Avviato su file: " + nomefile);
        if (new File(nomefile).exists()) {
            LightSensorReport precedente = report.importReport(nomefile);
            System.out.println("[BackupAutomatico] Backup precedente rilevato:\n" + precedente);
        }

        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(intervallo);
                report.exportReport(nomefile);
                LightSensorReport verifica = report.importReport(nomefile);
                System.out.println("[BackupAutomatico] Salvataggio e verifica completati:\n" + verifica);

            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
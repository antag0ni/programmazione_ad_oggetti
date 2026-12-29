// Inserire import

import java.io.File;

public class BackupAutomatico implements Runnable {

    // Completare la classe
    private final LightSensorReport report;
    private final String nomefile;
    private final int intervallo;

    public BackupAutomatico (LightSensorReport report, String nomefile, int intervallo) {
        this.report = report;
        this.nomefile = nomefile;
        this.intervallo = intervallo;
    }
    
    @Override
    public void run() {
        System.out.println("[BackupAutomatico] Avviato su file: " + nomefile);

        LightSensorReport precedente;
        if (new File(nomefile).exists()) {
            synchronized (report) {
                precedente = report.importReport(nomefile);
            }
            System.out.println("[BackupAutomatico] Backup precedente rilevato:\n" + precedente);
        }
        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(intervallo);
                LightSensorReport verifica;
                synchronized (report) {
                    report.exportReport(nomefile);
                    verifica = report.importReport(nomefile);
                }
                System.out.println("[BackupAutomatico] Salvataggio e verifica completati:\n" + verifica);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("[BackupAutomatico] Thread terminato correttamente.");
    }
}
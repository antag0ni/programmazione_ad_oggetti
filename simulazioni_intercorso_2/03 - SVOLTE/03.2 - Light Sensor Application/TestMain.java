/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author leonardorundo
 */
import java.time.LocalDateTime;

/**
 *
 * @author leonardorundo
 */
public class TestMain {

    public static void main(String[] args) {

        // Completare il corpo del main
        LightSensorReport report = new LightSensorReport();
        String fileBackup = "export.bin";

        Thread threadBackup = new Thread(new BackupAutomatico(report, fileBackup, 2000));
        threadBackup.setName("Thread-Backup-Sensori");
        threadBackup.start();
        
        synchronized (report) {
            report.populateReport(6);
        }
        
        
        System.out.println("\n--- Visita Report Iniziale ---");
        synchronized (report) {
            System.out.println(report.toString());
        }

        try {
            Thread.sleep(1500);

            synchronized (report) {
                report.addMeasure(new LightSensorMeasure(LocalDateTime.now(), 75.5, 10));
            }

            Thread.sleep(1500);

            synchronized (report) {
                report.addMeasure(new LightSensorMeasure(LocalDateTime.now(), 88.2, 11));
            }

            // Attesa finale per consentire l'ultimo salvataggio periodico
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        threadBackup.interrupt();
        System.out.println("--- Fine esecuzione main ---");
        
    }
}

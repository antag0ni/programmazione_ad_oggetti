/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.lightsensorapplicationnonthreadsafe;

import java.time.LocalDateTime;

/**
 *
 * @author leonardorundo
 */
public class TestMain {

    public static void main(String[] args) {

        LightSensorReport report = new LightSensorReport();
        String fileBackup = "export.bin";

        // Avvio del thread dedicato al backup automatico (ogni 2 secondi)
        Thread threadBackup = new Thread(
                new BackupAutomatico(report, fileBackup, 2000),
                "Thread-Backup-Sensori"
        );
        threadBackup.start();

        // Popolamento iniziale del report protetto da blocco synchronized
        synchronized (report) {
            report.populateReport(4);
        }

        System.out.println("\n--- Visita Report iniziale ---");
        synchronized (report) {
            System.out.println(report);
        }

        // Simulazione di nuove rilevazioni mentre il backup viene eseguito in background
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

        // Segnala al thread di backup di terminare al termine dell'iterazione corrente
        threadBackup.interrupt();

        System.out.println("--- Fine esecuzione main ---");
    }
}


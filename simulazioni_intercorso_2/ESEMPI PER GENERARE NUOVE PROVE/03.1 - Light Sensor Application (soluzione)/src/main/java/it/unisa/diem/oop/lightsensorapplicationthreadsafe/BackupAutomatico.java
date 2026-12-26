/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.lightsensorapplicationthreadsafe;

import java.io.File;

/**
 *
 * @author leonardorundo
 */

public class BackupAutomatico implements Runnable {

    private final LightSensorReport report;
    private final String nomeFile;
    private final long intervalloMs;

    public BackupAutomatico(LightSensorReport report, String nomeFile, long intervalloMs) {
        this.report = report;
        this.nomeFile = nomeFile;
        this.intervalloMs = intervalloMs;
    }

    @Override
    public void run() {
        System.out.println("[BackupAutomatico] Avviato su file: " + nomeFile);

        if (new File(nomeFile).exists()) {
            LightSensorReport precedente = report.importReport(nomeFile);
            System.out.println("[BackupAutomatico] Backup precedente rilevato:\n" + precedente);
        }

        while (!Thread.currentThread().isInterrupted()) {
            try {
                Thread.sleep(intervalloMs);

                report.exportReport(nomeFile);
                LightSensorReport verifica = report.importReport(nomeFile);

                System.out.println("[BackupAutomatico] Salvataggio e verifica completati:\n" + verifica);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("[BackupAutomatico] Thread terminato correttamente.");
    }
}


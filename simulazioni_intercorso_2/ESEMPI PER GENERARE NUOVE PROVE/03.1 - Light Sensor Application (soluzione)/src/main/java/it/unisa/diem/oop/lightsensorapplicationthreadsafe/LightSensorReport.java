/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.lightsensorapplicationthreadsafe;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author leonardorundo
 */
public class LightSensorReport {

    private final Set<LightSensorMeasure> measCollection;

    public LightSensorReport() {
        measCollection = new TreeSet<>();
    }

    public synchronized void addMeasure(LightSensorMeasure m) {
        measCollection.add(m);
    }

    public synchronized void populateReport(int n) {
        Random r = new Random();
        for (int i = 0; i < n; i++) {
            this.addMeasure(new LightSensorMeasure(
                    LocalDateTime.of(2023, r.nextInt(11) + 1, r.nextInt(27) + 1, r.nextInt(23), r.nextInt(59)),
                    r.nextDouble() * 100,
                    r.nextInt(5)));
        }
    }

    @Override
    public synchronized String toString() {
        StringBuilder sb = new StringBuilder();
        for (LightSensorMeasure m : measCollection) {
            sb.append(m.toString());
        }
        return sb.toString();
    }

    public synchronized void exportReport(String nomeFile) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(nomeFile)))) {
            dataOutputStream.writeInt(measCollection.size());
            for (LightSensorMeasure m : measCollection) {
                dataOutputStream.writeUTF(m.getTime().toString());
                dataOutputStream.writeDouble(m.getValue());
                dataOutputStream.writeInt(m.getSensorID());
            }
        } catch (IOException e) {
            System.err.println("Errore durante l'esportazione: " + e.getMessage());
        }
    }

    public LightSensorReport importReport(String nomeFile) {
        LightSensorReport newLSR = new LightSensorReport();
        try (DataInputStream dataInputStream = new DataInputStream(
                new BufferedInputStream(new FileInputStream(nomeFile)))) {
            int size = dataInputStream.readInt();
            for (int i = 0; i < size; i++) {
                LocalDateTime acqTime = LocalDateTime.parse(dataInputStream.readUTF());
                double measVal = dataInputStream.readDouble();
                int sensorID = dataInputStream.readInt();

                LightSensorMeasure newLightMeas = new LightSensorMeasure(acqTime, measVal, sensorID);
                newLSR.addMeasure(newLightMeas);
            }
        } catch (IOException e) {
            System.err.println("Errore durante l'importazione: " + e.getMessage());
        }
        return newLSR;
    }
}


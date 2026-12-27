/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.oop.lightsensorapplication;

// aggiornare import 
import java.time.LocalDateTime;

/**
 *
 * @author leonardorundo
 */
public class LightSensorMeasure implements Comparable<LightSensorMeasure> {

    private final LocalDateTime time;
    private final double value;
    private final int sensorId;

    public LightSensorMeasure(LocalDateTime time, double value, int sensorId) {

        // completare
        this.time = time;
        this.value = value;
        this.sensorId = sensorId;
    }

    public LocalDateTime getTime() {

        //completare
        return time;

    }

    public double getValue() {

        //completare
        return value;
    }

    public int getSensorID() {

        // completare
        return sensorId;
    }

    @Override
    public String toString() {

        // completare
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Time: ");
        stringBuffer.append(this.time.toString());
        stringBuffer.append(", Value (lux): ");
        stringBuffer.append(this.value);
        stringBuffer.append(", Sensor ID: ");
        stringBuffer.append(this.sensorId);
        stringBuffer.append("\n");
        return stringBuffer.toString();
    }

    // aggiungere metodi se necessario
    @Override
    public int compareTo(LightSensorMeasure other) {

        // int compareSensorId = String.valueOf(sensorId).compareTo(String.valueOf(m.sensorId));
        int compareSensorId = Integer.compare(sensorId, other.sensorId);

        // se i sensorId sono uguali confronto sull'istante di rilevazione e restituisco quello
        if (compareSensorId == 0) {
            return time.compareTo(other.time);
        }

        return compareSensorId;

    }

}

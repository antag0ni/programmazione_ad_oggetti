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
public class LightSensorMeasure implements Comparable<LightSensorMeasure> {

    private final LocalDateTime time;
    private final double value;
    private final int sensorId;

    public LightSensorMeasure(LocalDateTime time, double value, int sensorId) {
        this.time = time;
        this.value = value;
        this.sensorId = sensorId;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public double getValue() {
        return value;
    }

    public int getSensorID() {
        return sensorId;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Time: ");
        sb.append(this.time.toString());
        sb.append(", Value (lux): ");
        sb.append(String.format("%.2f", this.value));
        sb.append(", Sensor ID: ");
        sb.append(this.sensorId);
        sb.append("\n");
        return sb.toString();
    }

    @Override
    public int compareTo(LightSensorMeasure other) {
        int compareSensorId = Integer.compare(sensorId, other.sensorId);
        if (compareSensorId == 0) {
            return time.compareTo(other.time);
        }
        return compareSensorId;
    }
}

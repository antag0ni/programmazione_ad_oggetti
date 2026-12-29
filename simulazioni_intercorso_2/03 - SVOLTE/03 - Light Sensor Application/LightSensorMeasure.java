// Importare ulteriori package, ove necessario

import java.time.LocalDateTime;

public class LightSensorMeasure implements Comparable<LightSensorMeasure> {

    // Attributi
    private final LocalDateTime time;
    private final double value;
    private final int sensorID;

    // Costruttore
    public LightSensorMeasure(LocalDateTime time, double value, int sensorID) {
        this.time = time;
        this.value = value;
        this.sensorID = sensorID;
    }

    // Getter
    public LocalDateTime getTime() {
        return time;
    }

    public double getValue() {
        return value;
    }

    public int getSensorID() {
        return sensorID;
    }
    
    // Override dei metodi
    @Override 
    public int compareTo(LightSensorMeasure lsm) {
        int result = ((Integer)sensorID).compareTo((Integer)lsm.getSensorID());
        if (result == 0) {
            return time.compareTo(lsm.getTime());
        }
        return result;
    }

    @Override
    public String toString() {
        return String.format("Time:%s, Value(Lux): %f, Sensor ID: %d%n", time, value, sensorID);
    }

}
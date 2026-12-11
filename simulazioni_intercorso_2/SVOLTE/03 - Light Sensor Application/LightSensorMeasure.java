// Importare ulteriori package, ove necessario

import java.time.LocalDateTime;

public class LightSensorMeasure implements Comparable<LightSensorMeasure> {

    // Attributi
    private final LocalDateTime time;
    private final double valore;
    private final int sensorID;

    

    // Costruttore
    public LightSensorMeasure(LocalDateTime time, double valore, int sensorID) {
        this.time = time;
        this.valore = valore;
        this.sensorID = sensorID;
    }

    // Getter
    public LocalDateTime getTime() {
        return time;
    }

    public double getValore() {
        return valore;
    }

    public int getID() {
        return sensorID;
    }
    
    
    // Override dei metodi
    @Override
    public String toString() {
        return String.format("Time: %s, Value (lux): %.3f, Sensor ID: %d%n", time.toString(), valore, sensorID);
    }

    @Override
    public int compareTo(LightSensorMeasure measure) {
        int result = ((Integer) this.getID()).compareTo((Integer) measure.getID());
        if (((Integer)this.getID()).equals((Integer)measure.getID())) {
            return this.getTime().compareTo(measure.getTime());
        }
        return result;
    }

}

// Importare ulteriori package, ove necessario

import java.io.*;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class LightSensorReport {

    //Attributi
    private final Set<LightSensorMeasure> report;
    
    //Costruttore
    public LightSensorReport() {
        report = new TreeSet<>();
    }

    // Metodi
    public synchronized void addMeasure(LightSensorMeasure lsm) {
        // completare
        report.add(lsm);
        
    }
    
    public synchronized void exportReport(String nomefile) {
        
        // completare
        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(nomefile)))) {
            dos.writeInt(report.size());
            for (LightSensorMeasure lsm : report) {
                dos.writeUTF(lsm.getTime().toString());
                dos.writeDouble(lsm.getValue());
                dos.writeInt(lsm.getSensorID());
            }
            
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }

    }

    public synchronized LightSensorReport importReport(String nomefile) {
        LightSensorReport newReport = new LightSensorReport();
        // completare
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(nomefile)))) {
            int size = dis.readInt();
            for (int i = 0; i < size; i++) {
                LocalDateTime time = LocalDateTime.parse(dis.readUTF());
                double value = dis.readDouble();
                int id = dis.readInt();
                newReport.addMeasure(new LightSensorMeasure(time, value, id));
            }
        } catch (IOException ex) {
            System.err.println(ex.getMessage());
        }
        return newReport;
    }
    
    @Override
    public synchronized String toString() {

        // completare
        StringBuilder sb = new StringBuilder();
        for (LightSensorMeasure lsm : report) {
            sb.append(lsm);
        }
        return sb.toString();
    }

    // Non modificare questo metodo per il test
    public void populateReport(int n) {

        Random r = new Random();

        for (int i = 0; i < n; i++) {

            this.addMeasure(new LightSensorMeasure(LocalDateTime.of(2023, r.nextInt(11) + 1, r.nextInt(27) + 1, r.nextInt(23), r.nextInt(59)), r.nextDouble() * 100, r.nextInt(5)));

        }

    }

}

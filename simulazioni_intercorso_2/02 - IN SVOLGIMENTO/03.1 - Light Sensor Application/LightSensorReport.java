// Inserire import

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Random;
import java.util.TreeSet;

/**
 *
 * @author leonardorundo
 */
public class LightSensorReport {

    // Completare la classe
    // Attributi
    private final TreeSet<LightSensorMeasure> report;

    // Costruttore
    public LightSensorReport() {
        report = new TreeSet<>();
    }


    public synchronized void addMeasure(LightSensorMeasure lsm) {

        report.add(lsm);

    }

    // Metodi
    @Override
    public synchronized String toString() {

        StringBuilder sb = new StringBuilder();
        for (LightSensorMeasure lsm : report) {
            sb.append(lsm.toString());
        }
        return sb.toString();

    }

    public synchronized void exportReport(String nomefile) {

        try (DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(nomefile)))) {
            for (LightSensorMeasure lsm : report) {
                dos.writeUTF(lsm.getTime().toString());
                dos.writeDouble(lsm.getValue());
                dos.writeInt(lsm.getSensorID());
            }
        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }

    }

    public LightSensorReport importReport(String nomefile) {
        LightSensorReport rp = new LightSensorReport();
        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(nomefile)))) {
            while (true) {
                LocalDateTime time = LocalDateTime.parse(dis.readUTF());
                double valore = dis.readDouble();
                int id = dis.readInt();

                LightSensorMeasure lsm = new LightSensorMeasure(time, valore, id);
                rp.addMeasure(lsm);
            }
        } catch (EOFException ex) {

        } catch (IOException ex) {
            System.out.println(ex.getMessage());
        }
        return rp;
    }

    // Non modificare questo metodo per il test
    public void populateReport(int n) {

        Random r = new Random();

        for (int i = 0; i < n; i++) {

            this.addMeasure(new LightSensorMeasure(
                    LocalDateTime.of(2023, r.nextInt(11) + 1, r.nextInt(27) + 1, r.nextInt(23), r.nextInt(59)),
                    r.nextDouble() * 100, r.nextInt(5)));

        }

    }

}
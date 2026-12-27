// Inserire import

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
        
    }
}
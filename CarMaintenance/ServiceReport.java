package carMaintenance;

public class ServiceReport {
    private String repairsPerformed;
    private String partsUsed;

    public ServiceReport(String repairsPerformed, String partsUsed) {
        this.repairsPerformed = repairsPerformed;
        this.partsUsed = partsUsed;
    }

    public String getReportDetails() {
        return "Repairs: " + repairsPerformed + ", Parts: " + partsUsed;
    }
}

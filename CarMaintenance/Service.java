package carMaintenance;

public class Service {
    private final double basePrice = 50.0;
    private ServiceReport serviceReport;
    private Diagnostic diagnostic;

    public void setServiceReport(ServiceReport report) {
        this.serviceReport = report;
    }

    public void setDiagnostic(Diagnostic diagnostic) {
        this.diagnostic = diagnostic;
    }

    public double calculateFinalPrice(Customer customer) {
        return customer.getDiscountedPrice(basePrice);
    }

    public ServiceReport getServiceReport() {
        return serviceReport;
    }

    public Diagnostic getDiagnostic() {
        return diagnostic;
    }

    public String getFullServiceSummary() {
        String rep = (serviceReport != null) ? serviceReport.getReportDetails() : "No report";
        String diag = (diagnostic != null) ? diagnostic.getDiagnosticDetails() : "No diagnostics";
        return rep + " | " + diag;
    }
}

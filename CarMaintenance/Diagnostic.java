package carMaintenance;

public class Diagnostic {
    private String issuesFound;
    private String recommendedActions;

    public Diagnostic(String issuesFound, String recommendedActions) {
        this.issuesFound = issuesFound;
        this.recommendedActions = recommendedActions;
    }

    public String getDiagnosticDetails() {
        return "Issues: " + issuesFound + ", Recommendations: " + recommendedActions;
    }
}

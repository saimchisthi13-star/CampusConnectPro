package models;

public class LostItemReport extends ServiceRequest {
    private static final long serialVersionUID = 1L;

    private final RequestDetails details;
    private final String reportType;
    private final String location;

    public LostItemReport(String requestId, Student student, String itemName,
                          String description, String reportType, String location) {
        super(requestId, student);
        this.details = new RequestDetails(itemName, description);
        this.reportType = requireText(reportType, "Report type");
        if (!this.reportType.equals("Lost") && !this.reportType.equals("Found")) {
            throw new IllegalArgumentException("Report type must be Lost or Found.");
        }
        this.location = requireText(location, "Location");
    }

    public RequestDetails getDetails() {
        return details;
    }

    public String getReportType() {
        return reportType;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String getType() {
        return "Lost and Found";
    }

    @Override
    public boolean processRequest() {
        if (moveStatus("Pending", "Matched")) {
            return true;
        }
        return moveStatus("Matched", "Returned");
    }
}

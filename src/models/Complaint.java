package models;

public class Complaint extends ServiceRequest {
    private static final long serialVersionUID = 1L;

    private final RequestDetails details;
    private final String category;

    public Complaint(String requestId, Student student, String title,
                     String description, String category) {
        super(requestId, student);
        this.details = new RequestDetails(title, description);
        this.category = requireText(category, "Category");
    }

    public RequestDetails getDetails() {
        return details;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public String getType() {
        return "Complaint";
    }

    @Override
    public boolean processRequest() {
        if (moveStatus("Pending", "In Progress")) {
            return true;
        }
        return moveStatus("In Progress", "Resolved");
    }
}

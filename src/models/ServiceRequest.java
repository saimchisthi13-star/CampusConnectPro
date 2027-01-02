package models;

import java.io.Serializable;

public abstract class ServiceRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId;
    private final Student student;
    private String status;

    public ServiceRequest(String requestId, Student student) {
        this.requestId = requireText(requestId, "Request ID");
        if (student == null) {
            throw new IllegalArgumentException("Student is required.");
        }
        this.student = student;
        this.status = "Pending";
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.trim().length() == 0) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public String getRequestId() {
        return requestId;
    }

    public Student getStudent() {
        return student;
    }

    public String getStatus() {
        return status;
    }

    protected boolean moveStatus(String expected, String next) {
        if (status.equals(expected)) {
            status = next;
            return true;
        }
        return false;
    }

    public abstract RequestDetails getDetails();

    public String getTitle() {
        return getDetails().getTitle();
    }

    public String getDescription() {
        return getDetails().getDescription();
    }

    public boolean isFinished() {
        return status.equals("Resolved") || status.equals("Completed")
                || status.equals("Returned");
    }

    public static int processRequests(ServiceRequest[] requests) {
        int count = 0;
        for (ServiceRequest request : requests) {
            if (request.processRequest()) {
                count++;
            }
        }
        return count;
    }

    public abstract String getType();

    public abstract boolean processRequest();
}

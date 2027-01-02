package models;

public class LabBooking extends ServiceRequest {
    private static final long serialVersionUID = 1L;

    private final RequestDetails details;
    private final String labName;
    private final String bookingDate;
    private final String timeSlot;

    public LabBooking(String requestId, Student student, String labName,
                      String bookingDate, String timeSlot, String purpose) {
        super(requestId, student);
        this.labName = requireText(labName, "Lab name");
        this.bookingDate = requireText(bookingDate, "Booking date");
        this.timeSlot = requireText(timeSlot, "Time slot");
        this.details = new RequestDetails("Lab booking", purpose);
    }

    public RequestDetails getDetails() {
        return details;
    }

    public String getLabName() {
        return labName;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    @Override
    public String getType() {
        return "Lab Booking";
    }

    @Override
    public boolean processRequest() {
        if (moveStatus("Pending", "Approved")) {
            return true;
        }
        return moveStatus("Approved", "Completed");
    }
}

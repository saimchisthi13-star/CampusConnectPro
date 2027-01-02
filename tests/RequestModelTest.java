import models.*;

public class RequestModelTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(boolean condition, String label) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + label);
        } else {
            failed++;
            System.out.println("FAIL: " + label);
        }
    }

    public static void main(String[] args) {
        Student student = new Student("S001", "Demo Student", "student_demo",
                "Software Engineering", "demo@example.test");
        Admin admin = new Admin("A001", "Demo Admin", "admin_demo", "Student Affairs");
        Complaint complaint = new Complaint("C001", student, "Network",
                "Internet not working", "IT");
        LabBooking booking = new LabBooking("B001", student, "Lab 1",
                "2027-01-03", "09:00-10:00", "Java practice");
        LostItemReport lost = new LostItemReport("L001", student, "Wallet",
                "Black wallet", "Lost", "Library");

        User[] users = {admin, student};
        check(users[0].getRole().equals("Admin"), "Admin role");
        check(users[1].getRole().equals("Student"), "Student role");
        check(complaint.getStudent() == student, "Student association");
        check(complaint.getDetails() != lost.getDetails(), "Separate request details");
        check(complaint.getCategory().equals("IT"), "Complaint category");
        check(booking.getLabName().equals("Lab 1"), "Lab name");
        check(booking.getTimeSlot().equals("09:00-10:00"), "Booking slot");
        check(lost.getReportType().equals("Lost"), "Lost report type");

        ServiceRequest[] requests = {complaint, booking, lost};
        check(requests[0].getTitle().equals("Network"), "Polymorphic title");
        check(requests[1].getDescription().equals("Java practice"), "Polymorphic description");
        check(ServiceRequest.processRequests(requests) == 3, "First processing round");
        check(complaint.getStatus().equals("In Progress"), "Complaint in progress");
        check(booking.getStatus().equals("Approved"), "Booking approved");
        check(lost.getStatus().equals("Matched"), "Item matched");
        check(ServiceRequest.processRequests(requests) == 3, "Second processing round");
        check(complaint.isFinished() && booking.isFinished() && lost.isFinished(),
                "All requests finished");
        check(ServiceRequest.processRequests(requests) == 0, "No changes after completion");

        boolean rejected = false;
        try {
            new RequestDetails("", "Description");
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(rejected, "Blank title rejected");

        rejected = false;
        try {
            new LostItemReport("L002", student, "Bag", "Blue", "Other", "Lab");
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(rejected, "Invalid report type rejected");

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            throw new IllegalArgumentException("Request model tests failed.");
        }
    }
}

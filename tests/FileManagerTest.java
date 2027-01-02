import models.*;
import services.*;
import java.io.*;

public class FileManagerTest {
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

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        File file = File.createTempFile("campus-test-", ".dat");
        try {
            if (!file.delete()) {
                throw new IOException("Could not prepare test file.");
            }
            FileManager manager = new FileManager(file.getPath());
            CampusData data = manager.load();
            check(data.getStudents().size() == 0, "Missing file starts empty");
            Admin admin = new Admin("A001", "Demo Admin", "admin_demo", "Office");
            Student student = new Student("S001", "Demo Student", "student_demo",
                    "Software Engineering", "demo@example.test");

            check(data.addAdmin(admin), "Add admin");
            check(data.addStudent(student), "Add student");
            check(!data.addStudent(null), "Reject null student");
            data.getStudents().clear();
            check(data.getStudents().size() == 1, "Student list stays protected");

            Complaint complaint = new Complaint("C001", student, "Network", "Offline", "IT");
            complaint.processRequest();
            data.addRequest(complaint);
            data.addRequest(new LabBooking("B001", student, "Lab 1", "2027-01-04",
                    "09:00-10:00", "Practice"));
            data.addRequest(new LostItemReport("L001", student, "Bag", "Blue",
                    "Found", "Library"));

            manager.save(data);
            check(file.exists() && file.length() > 0, "File created");
            CampusData restored = new FileManager(file.getPath()).load();
            check(restored.getAdmins().size() == 1, "Admin restored");
            check(restored.getStudents().size() == 1, "Student restored");
            check(restored.getRequests().size() == 3, "All requests restored");
            check(restored.getRequests().get(0) instanceof Complaint, "Complaint type restored");
            check(restored.getRequests().get(1) instanceof LabBooking, "Lab booking restored");
            check(restored.getRequests().get(2) instanceof LostItemReport, "Lost item restored");
            check(restored.getRequests().get(0).getTitle().equals("Network"), "Details restored");
            check(restored.getRequests().get(0).getStatus().equals("In Progress"), "Status restored");
            check(restored.getRequests().get(0).getStudent() == restored.getStudents().get(0),
                    "Shared student reference restored");

            restored.getStudents().get(0).setName("Updated Name");
            manager.save(restored);
            check(manager.load().getStudents().get(0).getName().equals("Updated Name"),
                    "Updated record saved");

            try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
                output.writeObject("Not campus data");
            }
            boolean rejected = false;
            try {
                manager.load();
            } catch (IOException e) {
                rejected = true;
            }
            check(rejected, "Wrong object type rejected");

            try (FileWriter output = new FileWriter(file)) {
                output.write("Invalid file");
            }
            rejected = false;
            try {
                manager.load();
            } catch (IOException e) {
                rejected = true;
            }
            check(rejected, "Damaged file reported");

            rejected = false;
            try {
                new FileManager(new File(file, "campus.dat").getPath()).save(data);
            } catch (IOException e) {
                rejected = true;
            }
            check(rejected, "Write error reported");
        } finally {
            file.delete();
        }

        System.out.println("Passed: " + passed + ", Failed: " + failed);
        if (failed > 0) {
            throw new IllegalArgumentException("File handling tests failed.");
        }
    }
}

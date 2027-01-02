package models;

public class Student extends User {
    private static final long serialVersionUID = 1L;

    private String department;
    private String email;

    public Student(String id, String name, String username,
                   String department, String email) {
        super(id, name, username);
        this.department = requireText(department, "Department");
        this.email = requireText(email, "Email");
        if (!this.email.contains("@")) {
            throw new IllegalArgumentException("Email must contain @.");
        }
    }

    public String getDepartment() {
        return department;
    }

    public String getEmail() {
        return email;
    }

    public boolean setDepartment(String department) {
        if (department == null || department.trim().length() == 0) {
            System.out.println("Department cannot be empty.");
            return false;
        }
        this.department = department.trim();
        return true;
    }

    public boolean setEmail(String email) {
        if (email == null || email.trim().length() == 0 || !email.contains("@")) {
            System.out.println("Enter an email containing @.");
            return false;
        }
        this.email = email.trim();
        return true;
    }

    @Override
    public String getRole() {
        return "Student";
    }
}

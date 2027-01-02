package services;

import models.Admin;
import models.Student;
import models.ServiceRequest;
import java.io.Serializable;
import java.util.ArrayList;

public class CampusData implements Serializable {
    private static final long serialVersionUID = 1L;

    private final ArrayList<Admin> admins = new ArrayList<>();
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<ServiceRequest> requests = new ArrayList<>();

    public boolean addAdmin(Admin admin) {
        if (admin == null) {
            return false;
        }
        admins.add(admin);
        return true;
    }

    public ArrayList<Admin> getAdmins() {
        return new ArrayList<>(admins);
    }

    public boolean addStudent(Student student) {
        if (student == null) {
            return false;
        }
        students.add(student);
        return true;
    }

    public boolean removeStudent(Student student) {
        return students.remove(student);
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public boolean addRequest(ServiceRequest request) {
        if (request == null) {
            return false;
        }
        requests.add(request);
        return true;
    }

    public ArrayList<ServiceRequest> getRequests() {
        return new ArrayList<>(requests);
    }
}

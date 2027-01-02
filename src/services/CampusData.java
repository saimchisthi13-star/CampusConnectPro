package services;

import models.Admin;
import java.io.Serializable;
import java.util.ArrayList;

public class CampusData implements Serializable {
    private static final long serialVersionUID = 1L;

    private final ArrayList<Admin> admins = new ArrayList<>();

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
}

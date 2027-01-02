package models;

public class Admin extends User {
    private static final long serialVersionUID = 1L;

    private final String office;

    public Admin(String id, String name, String username, String office) {
        super(id, name, username);
        this.office = requireText(office, "Office");
    }

    public String getOffice() {
        return office;
    }

    @Override
    public String getRole() {
        return "Admin";
    }
}

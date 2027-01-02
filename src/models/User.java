package models;

import java.io.Serializable;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String name;
    private final String username;

    public User(String id, String name, String username) {
        this.id = requireText(id, "ID");
        this.name = requireText(name, "Name");
        this.username = requireText(username, "Username");
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.trim().length() == 0) {
            throw new IllegalArgumentException(field + " cannot be empty.");
        }
        return value.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUsername() {
        return username;
    }

    public boolean setName(String name) {
        if (name == null || name.trim().length() == 0) {
            System.out.println("Name cannot be empty.");
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public abstract String getRole();
}

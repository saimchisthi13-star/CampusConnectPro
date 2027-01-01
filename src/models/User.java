package models;

public abstract class User {
    private final String id;
    private String name;
    private final String username;

    public User(String id, String name, String username) {
        this.id = id;
        this.name = name;
        this.username = username;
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
        this.name = name;
        return true;
    }

    public abstract String getRole();
}

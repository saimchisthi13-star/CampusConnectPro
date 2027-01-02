package models;

import java.io.Serializable;

public class RequestDetails implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String title;
    private final String description;

    public RequestDetails(String title, String description) {
        if (title == null || title.trim().length() == 0) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (description == null || description.trim().length() == 0) {
            throw new IllegalArgumentException("Description cannot be empty.");
        }
        this.title = title.trim();
        this.description = description.trim();
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}

package services;

import java.io.*;

public class FileManager {
    private final File file;

    public FileManager() {
        this("data/campus.dat");
    }

    public FileManager(String path) {
        if (path == null || path.trim().length() == 0) {
            throw new IllegalArgumentException("File path cannot be empty.");
        }
        file = new File(path);
    }

    public void save(CampusData data) throws IOException {
        if (data == null) {
            throw new IllegalArgumentException("Campus data is required.");
        }
        File folder = file.getParentFile();
        if (folder != null && !folder.exists() && !folder.mkdirs()) {
            throw new IOException("Could not create data folder.");
        }
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(file))) {
            output.writeObject(data);
        }
    }

    public CampusData load() throws IOException, ClassNotFoundException {
        if (!file.exists()) {
            return new CampusData();
        }
        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            Object stored = input.readObject();
            if (!(stored instanceof CampusData)) {
                throw new IOException("Invalid campus data file.");
            }
            return (CampusData) stored;
        }
    }
}

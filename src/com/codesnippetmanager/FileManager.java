package com.codesnippetmanager;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    private static final String FILE_NAME = "snippets.dat";

    // Save snippets to file
    public static void saveSnippets(List<Snippet> snippets) {

        try (
                FileOutputStream fos = new FileOutputStream(FILE_NAME);
                ObjectOutputStream oos = new ObjectOutputStream(fos)
        ) {

            oos.writeObject(snippets);
            System.out.println("Snippets saved successfully.");

        } catch (Exception e) {

            System.out.println("Error while saving data.");
            e.printStackTrace();

        }
    }

    // Load snippets from file
    @SuppressWarnings("unchecked")
    public static List<Snippet> loadSnippets() {

        try (
                FileInputStream fis = new FileInputStream(FILE_NAME);
                ObjectInputStream ois = new ObjectInputStream(fis)
        ) {

            return (List<Snippet>) ois.readObject();

        } catch (Exception e) {

            // File not found or empty
            return new ArrayList<>();

        }
    }

}
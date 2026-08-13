package com.codesnippetmanager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SnippetManager {

    private List<Snippet> snippets;

    public SnippetManager() {
        snippets = new ArrayList<>();
    }

    // Add Snippet
    public void addSnippet(Snippet snippet) {
        snippets.add(snippet);
        System.out.println("Snippet added successfully.");
    }

    // View All Snippets
    public void viewAllSnippets() {

        if (snippets.isEmpty()) {
            System.out.println("No snippets available.");
            return;
        }

        for (Snippet snippet : snippets) {
            System.out.println(snippet);
        }
    }

    // Search By ID
    public Snippet searchById(int id) {

        for (Snippet snippet : snippets) {
            if (snippet.getId() == id) {
                return snippet;
            }
        }

        return null;
    }

    // Search By Title
    public void searchByTitle(String title) {

        boolean found = false;

        for (Snippet snippet : snippets) {

            if (snippet.getTitle().equalsIgnoreCase(title)) {

                System.out.println(snippet);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No snippet found.");
        }
    }

    // Search By Language
    public void searchByLanguage(String language) {

        boolean found = false;

        for (Snippet snippet : snippets) {

            if (snippet.getLanguage().equalsIgnoreCase(language)) {

                System.out.println(snippet);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No snippet found.");
        }
    }

    // Search By Tag
    public void searchByTag(String tag) {

        boolean found = false;

        for (Snippet snippet : snippets) {

            if (snippet.getTags().toLowerCase().contains(tag.toLowerCase())) {

                System.out.println(snippet);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No snippet found.");
        }
    }

    // Update Snippet
    public boolean updateSnippet(int id,
                                 String title,
                                 String language,
                                 String code,
                                 String tags) {

        Snippet snippet = searchById(id);

        if (snippet == null) {
            return false;
        }

        snippet.setTitle(title);
        snippet.setLanguage(language);
        snippet.setCode(code);
        snippet.setTags(tags);

        return true;
    }

    // Delete Snippet
    public boolean deleteSnippet(int id) {

        Snippet snippet = searchById(id);

        if (snippet != null) {

            snippets.remove(snippet);

            return true;
        }

        return false;
    }

    // Sort By Title
    public void sortByTitle() {

        Collections.sort(snippets,
                Comparator.comparing(Snippet::getTitle));

        System.out.println("Sorted by title.");
    }

    // Sort By Date
    public void sortByDate() {

        Collections.sort(snippets,
                Comparator.comparing(Snippet::getCreatedDate));

        System.out.println("Sorted by date.");
    }

    // Getter
    public List<Snippet> getSnippets() {
        return snippets;
    }

    // Setter
    public void setSnippets(List<Snippet> snippets) {
        this.snippets = snippets;
    }

}
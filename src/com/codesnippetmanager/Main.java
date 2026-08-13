package com.codesnippetmanager;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        SnippetManager manager = new SnippetManager();

        // Load saved snippets
        List<Snippet> savedSnippets = FileManager.loadSnippets();
        manager.setSnippets(savedSnippets);

        int choice;

        do {

            System.out.println("\n==================================");
            System.out.println("      CODE SNIPPET MANAGER");
            System.out.println("==================================");
            System.out.println("1. Add Snippet");
            System.out.println("2. View All Snippets");
            System.out.println("3. Search By ID");
            System.out.println("4. Search By Title");
            System.out.println("5. Search By Language");
            System.out.println("6. Search By Tag");
            System.out.println("7. Update Snippet");
            System.out.println("8. Delete Snippet");
            System.out.println("9. Sort By Title");
            System.out.println("10. Sort By Date");
            System.out.println("11. Exit");
            System.out.print("Enter your choice : ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter ID : ");
                        int id = Integer.parseInt(sc.nextLine());

                        System.out.print("Enter Title : ");
                        String title = sc.nextLine();

                        if (title.trim().isEmpty()) {
                            throw new InvalidSnippetException("Title cannot be empty.");
                        }

                        System.out.print("Enter Language : ");
                        String language = sc.nextLine();

                        if (language.trim().isEmpty()) {
                            throw new InvalidSnippetException("Language cannot be empty.");
                        }

                        System.out.println("Enter Code : ");
                        String code = sc.nextLine();

                        System.out.print("Enter Tags : ");
                        String tags = sc.nextLine();

                        Snippet snippet = new Snippet(id, title, language, code, tags);

                        manager.addSnippet(snippet);

                    } catch (InvalidSnippetException e) {

                        System.out.println(e.getMessage());

                    } catch (Exception e) {

                        System.out.println("Invalid Input.");

                    }

                    break;

                case 2:

                    manager.viewAllSnippets();

                    break;

                case 3:

                    System.out.print("Enter ID : ");
                    int searchId = Integer.parseInt(sc.nextLine());

                    Snippet snippet = manager.searchById(searchId);

                    if (snippet != null)
                        System.out.println(snippet);
                    else
                        System.out.println("Snippet not found.");

                    break;

                case 4:

                    System.out.print("Enter Title : ");
                    manager.searchByTitle(sc.nextLine());

                    break;

                case 5:

                    System.out.print("Enter Language : ");
                    manager.searchByLanguage(sc.nextLine());

                    break;

                case 6:

                    System.out.print("Enter Tag : ");
                    manager.searchByTag(sc.nextLine());

                    break;

                case 7:

                    System.out.print("Enter ID : ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("New Title : ");
                    String newTitle = sc.nextLine();

                    System.out.print("New Language : ");
                    String newLanguage = sc.nextLine();

                    System.out.println("New Code : ");
                    String newCode = sc.nextLine();

                    System.out.print("New Tags : ");
                    String newTags = sc.nextLine();

                    if (manager.updateSnippet(updateId,
                            newTitle,
                            newLanguage,
                            newCode,
                            newTags))
                        System.out.println("Snippet Updated.");
                    else
                        System.out.println("Snippet Not Found.");

                    break;

                case 8:

                    System.out.print("Enter ID : ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    if (manager.deleteSnippet(deleteId))
                        System.out.println("Snippet Deleted.");
                    else
                        System.out.println("Snippet Not Found.");

                    break;

                case 9:

                    manager.sortByTitle();
                    System.out.println("Sorted Successfully.");

                    break;

                case 10:

                    manager.sortByDate();
                    System.out.println("Sorted Successfully.");

                    break;

                case 11:

                    FileManager.saveSnippets(manager.getSnippets());
                    System.out.println("Thank you for using Code Snippet Manager.");

                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } while (choice != 11);

        sc.close();

    }

}
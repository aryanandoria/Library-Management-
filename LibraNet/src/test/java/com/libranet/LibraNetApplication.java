package com.libranet;

import com.libranet.manager.LibraryManager;
import com.libranet.items.Book;
import com.libranet.model.ReturnResult;

import java.util.Scanner;

public class LibraNetApplication {
    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("📚 Welcome to LibraNet!");

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Show Available Items");
            System.out.println("3. Borrow Item");
            System.out.println("4. Return Item");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1: {
                    // System.out.print("Enter ID: ");
                    // int id = scanner.nextInt();
                    // scanner.nextLine();
                    System.out.print("Enter Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine();
                    System.out.print("Enter Page Count: ");
                    int pages = scanner.nextInt();
                    scanner.nextLine();

                    Book book = new Book(0, title, author, pages);
                    manager.addItem(book);
                    System.out.println("✅ Book added and saved to file!");
                    break;
                }
                case 2: {
                    System.out.println("📖 Available Items:");
                    manager.listAvailableItems();
                    break;
                }
                 case 3: {
                        System.out.print("Enter Item ID to borrow: ");
                        int id = scanner.nextInt();
                        manager.borrowItem(id);
                        break;
                    }
                case 4: {
                        System.out.print("Enter Item ID to return: ");
                        int id = scanner.nextInt();
                        ReturnResult result = manager.returnItem(id);
                        if (result.isSuccess()) {
                            System.out.println("✅ Item returned.");
                            if (result.getFine() > 0) {
                                System.out.println("💰 Fine: ₹" + result.getFine());
                            }
                        } else {
                            System.out.println("❌ Could not return item.");
                        }
                        break;
                }
                case 5: {
                    System.out.println("👋 Exiting... Goodbye!");
                    return;
                }
                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}

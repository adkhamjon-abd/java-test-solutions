import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library();
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add a book");
            System.out.println("2. Show all books");
            System.out.println("3. Find a book by ID");
            System.out.println("4. Delete a book by ID");
            System.out.println("5. Exit");
            System.out.print("Choose an action: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter the book's title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter the book's author: ");
                    String author = scanner.nextLine();
                    library.addBook(title, author);
                    break;
                case "2":
                    System.out.println("\n--- List of all books ---");
                    if (library.getAllBooks().isEmpty()) {
                        System.out.println("The library is empty.");
                    } else {
                        List<Book> books = library.getAllBooks();
                        for (Book book : books){
                            System.out.println(book);
                        }
                    }
                    break;
                case "3":
                    System.out.print("Enter the book's ID: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        Book book = library.getBookById(id);
                        if (book != null) {
                            System.out.println("Book information: " + book);
                        } else {
                            System.out.println("Book with ID " + id + " not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;
                case "4":
                    System.out.print("Enter the book's ID to delete: ");
                    try {
                        int idToRemove = Integer.parseInt(scanner.nextLine());
                        if (library.removeBook(idToRemove)) {
                            System.out.println("Book with ID " + idToRemove + " successfully deleted.");
                        } else {
                            System.out.println("Book with ID " + idToRemove + " not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID. Please enter a number.");
                    }
                    break;
                case "5":
                    isRunning = false;
                    System.out.println("Exiting the program.");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
}
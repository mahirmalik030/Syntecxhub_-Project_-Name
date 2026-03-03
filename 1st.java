import java.io.*;
import java.util.*;

class Book implements Serializable {
    private String id;
    private String title;
    private String author;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String toString() {
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

public class LibraryManagementSystem {
    private static final String FILE_NAME = "library.dat";
    private static List<Book> books = new ArrayList<>();

    public static void main(String[] args) {
        loadBooks();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 5) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number between 1-5.");
                continue;
            }

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    removeBook(sc);
                    break;
                case 3:
                    searchBook(sc);
                    break;
                case 4:
                    displayBooks();
                    break;
                case 5:
                    saveBooks();
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    private static void addBook(Scanner sc) {
        System.out.print("Enter Book ID: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Book ID cannot be empty.");
            return;
        }

        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) {
                System.out.println("Book ID already exists.");
                return;
            }
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("Enter Author: ");
        String author = sc.nextLine().trim();
        if (author.isEmpty()) {
            System.out.println("Author cannot be empty.");
            return;
        }

        books.add(new Book(id, title, author));
        saveBooks();
        System.out.println("Book added successfully.");
    }

    private static void removeBook(Scanner sc) {
        System.out.print("Enter Book ID to remove: ");
        String id = sc.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("Book ID cannot be empty.");
            return;
        }

        Iterator<Book> iterator = books.iterator();
        boolean found = false;

        while (iterator.hasNext()) {
            Book b = iterator.next();
            if (b.getId().equalsIgnoreCase(id)) {
                iterator.remove();
                found = true;
                break;
            }
        }

        if (found) {
            saveBooks();
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void searchBook(Scanner sc) {
        System.out.print("Enter Book ID or Title to search: ");
        String query = sc.nextLine().trim();
        if (query.isEmpty()) {
            System.out.println("Search input cannot be empty.");
            return;
        }

        boolean found = false;
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(query) || 
                b.getTitle().toLowerCase().contains(query.toLowerCase())) {
                System.out.println(b);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching books found.");
        }
    }

    private static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            System.out.println(b);
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadBooks() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            books = (List<Book>) ois.readObject();
        } catch (FileNotFoundException e) {
            books = new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading books.");
            books = new ArrayList<>();
        }
    }

    private static void saveBooks() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(books);
        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }
}
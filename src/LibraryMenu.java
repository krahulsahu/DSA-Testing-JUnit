
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class LibraryMenu {
    private Library library;
    private UserInteractionLogger logger = new UserInteractionLogger();
    private LibrarySerializer serializer = new LibrarySerializer();  // Added serializer

    public LibraryMenu(Library library) {
        this.library = library;

        // Load the library data when the program starts
        List<Book> books = serializer.loadLibrary("src/resources/data/library.ser");
        if (books != null) {
            library.setBooks(books);
            System.out.println("Library loaded successfully.");
        } else {
            System.out.println("No saved library found. Loading default books.");
            library.loadBooks("src/resources/data/books.txt");
        }
    }

    public void displayMenu() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Library Menu:");
            System.out.println("1. View all books");
            System.out.println("2. Search Book by Keyword");
            System.out.println("3. Sort Books by Title");
            System.out.println("4. Sort Books by Author");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    library.viewAllBooks();
                    logger.logViewAllBooks();
                    break;

                case 2:
                    System.out.print("Enter keyword to search: ");
                    String keyword = scanner.nextLine();
                    Book found = library.searchBookByKeyword(keyword);
                    logger.logSearch(keyword);
                    if (found != null) {
                        System.out.println("Found: " + found);
                    } else {
                        System.out.println("No matching book found.");
                    }
                    break;

                case 3:
                    SortUtil.bubbleSort(library.getBooks(),
                            Comparator.comparing(Book::getTitle));
                    logger.logSort("Title");
                    System.out.println("Books sorted by title.");
                    break;

                case 4:
                    SortUtil.bubbleSort(library.getBooks(),
                            Comparator.comparing(Book::getAuthor));
                    logger.logSort("Author");
                    System.out.println("Books sorted by author.");
                    break;

                case 5:
                    serializer.saveLibrary(library.getBooks(),
                            "src/resources/data/library.ser");
                    System.out.println("Library saved. Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

}

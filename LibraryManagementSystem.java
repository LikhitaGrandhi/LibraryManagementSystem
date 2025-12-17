import java.util.*;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(new LibraryBook(101, "Java Programming", "James Gosling"));
        books.add(new LibraryBook(102, "Data Structures", "Robert Lafore"));
        books.add(new LibraryBook(103, "Algorithms Unlocked", "Thomas Cormen"));

        int choice;
        do {
            System.out.println();
            System.out.println("========= LIBRARY MENU =========");
            System.out.println("1. Issue a Book");
            System.out.println("2. Return a Book");
            System.out.println("3. Display Book Details");
            System.out.println("4. View Total Issued Books");
            System.out.println("5. Search Book by ID");
            System.out.println("6. List All Books");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID to issue: ");
                    int issueID = sc.nextInt();
                    LibraryBook issueBook = findBookByID(books, issueID);
                    if (issueBook != null) issueBook.issueBook();
                    else System.out.println("Book not found.");
                    break;

                case 2:
                    System.out.print("Enter Book ID to return: ");
                    int returnID = sc.nextInt();
                    LibraryBook returnBook = findBookByID(books, returnID);
                    if (returnBook != null) returnBook.returnBook();
                    else System.out.println("Book not found.");
                    break;

                case 3:
                    System.out.print("Enter Book ID to view details: ");
                    int detailsID = sc.nextInt();
                    LibraryBook detailsBook = findBookByID(books, detailsID);
                    if (detailsBook != null) detailsBook.displayBookInfo();
                    else System.out.println("Book not found.");
                    break;

                case 4:
                    LibraryBook.displayTotalIssued();
                    break;

                case 5:
                    System.out.print("Enter Book ID to search: ");
                    int searchID = sc.nextInt();
                    LibraryBook foundBook = findBookByID(books, searchID);
                    if (foundBook != null) {
                        System.out.println("Book found: " + foundBook.getTitle());
                        foundBook.displayBookInfo();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 6:
                    System.out.println();
                    System.out.println("List of All Books:");
                    for (LibraryBook b : books) {
                        System.out.println("ID: " + b.getBookID() + " | Title: " + b.getTitle() +
                                " | Status: " + (b.getIsIssued() ? "Issued" : "Available"));
                    }
                    break;

                case 7:
                    System.out.println("Exiting the system... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 7);
        sc.close();
    }

    private static LibraryBook findBookByID(ArrayList<LibraryBook> books, int id) {
        for (LibraryBook book : books) {
            if (book.getBookID() == id)
                return book;
        }
        return null;
    }
}

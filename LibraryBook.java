import java.util.*;

class LibraryBook {
    private int bookID;
    private String title;
    private String author;
    private boolean isIssued;
    private static int totalIssued = 0;

    public LibraryBook(int bookID, String title, String author) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.isIssued = false;
    }

    public void issueBook() {
        if (!isIssued) {
            isIssued = true;
            totalIssued++;
            System.out.println("Book '" + title + "' issued successfully!");
        } else {
            System.out.println("Book '" + title + "' is already issued.");
        }
    }

    public void returnBook() {
        if (isIssued) {
            isIssued = false;
            totalIssued--;
            System.out.println("Book '" + title + "' returned successfully!");
        } else {
            System.out.println("Book '" + title + "' was not issued.");
        }
    }

    public void displayBookInfo() {
        System.out.println("--------------------------------------");
        System.out.println("Book ID   : " + bookID);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Status    : " + (isIssued ? "Issued" : "Available"));
        System.out.println("--------------------------------------");
    }

    public static void displayTotalIssued() {
        System.out.println("Total number of books issued: " + totalIssued);
    }

    public int getBookID() {
        return bookID;
    }

    public String getTitle() {
        return title;
    }

    public boolean getIsIssued() {
        return isIssued;
    }
}

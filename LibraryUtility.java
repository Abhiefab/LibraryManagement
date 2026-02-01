package Assessment.LibraryManagment;

import java.util.ArrayList;

public class LibraryUtility {

    public static int countTotalBooks(ArrayList<LibraryBook> books) {
        return books.size();
    }

    public static void displaySystemMessage() {
        System.out.println("Welcome to Library Management System");
    }

    public static void main(String[] args) {

        displaySystemMessage();

        LibraryBook book1 = new LibraryBook("The Gray Man", 101, "Rayan Gosling");
        LibraryBook book2 = new LibraryBook("Red Notice", 102, "Avinash", "Action Drama");

        ReferenceBook refBook = new ReferenceBook("Death Note", 201, "Abhiefab");

        book1.issueBook("Avinash");
        book2.issueBook("Rahul", 10);

        refBook.issueBook("Student");

        book1.returnBook();

        ArrayList<LibraryBook> books = new ArrayList<>();
        books.add(book1);
        books.add(book2);

        System.out.println("Total Books: " + countTotalBooks(books));
    }
}

package bcu.de07.librarysystem.commands;

import java.time.LocalDate;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Book;
import bcu.de07.librarysystem.model.Library;
import bcu.de07.librarysystem.model.Patron;

/* 
 * Implemented by: Sufyaan
 * Reviewed by: Anisa
 * Checklist: 4.5 (Borrow: Issue Books to Patrons)
 * Description: Command class that handles the logic when a patron wants to borrow a book.
 */
public class Borrow implements Command {

    private final int patronID;
    private final int bookID;

    // Constructor takes the IDs typed in by the user in the terminal
    public Borrow(int patronID, int bookID) {
        this.patronID = patronID;
        this.bookID = bookID;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // 1. Find the actual Patron and Book objects using the IDs
        Patron patron = library.getPatronByID(patronID);
        Book book = library.getBookByID(bookID);

        // 2. Calculate the due date by adding the loan period (e.g., 7 days) to today's date
        LocalDate dueDate = currentDate.plusDays(library.getLoanPeriod());

        // 3. Tell the patron to borrow the book. 
        // This triggers the logic we wrote in Patron.java to create the Loan object.
        patron.borrowBook(book, dueDate);

        // 4. Print a success message
        System.out.println("Book '" + book.getTitle() + "' issued to " + patron.getName() + " until " + dueDate);
    }
}
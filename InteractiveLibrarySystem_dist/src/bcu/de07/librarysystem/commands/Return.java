package bcu.de07.librarysystem.commands;

import java.time.LocalDate;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Book;
import bcu.de07.librarysystem.model.Library;
import bcu.de07.librarysystem.model.Patron;

/* 
 * Implemented by: Sufyaan
 * Reviewed by: Maryam
 * Checklist: 4.6 (Return issued books)
 * Description: Command class that handles the logic when a patron returns a book.
 */
public class Return implements Command {

    private final int patronID;
    private final int bookID;

    // Constructor takes the IDs typed in by the user in the terminal
    public Return(int patronID, int bookID) {
        this.patronID = patronID;
        this.bookID = bookID;
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Description: Finds the book and patron, and triggers the return logic 
     * which updates the book's status and removes it from the patron's list.
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // 1. Find the actual Patron and Book objects using the IDs
        Patron patron = library.getPatronByID(patronID);
        Book book = library.getBookByID(bookID);

        // 2. Tell the patron to return the book.
        // This triggers the logic in Patron.java to remove it from their list, 
        // and the logic in Book.java to mark it as available again.
        patron.returnBook(book);

        // 3. Print a success message
        System.out.println("Book '" + book.getTitle() + "' successfully returned by " + patron.getName() + ".");
    }
}
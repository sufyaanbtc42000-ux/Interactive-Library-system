package bcu.de07.librarysystem.data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.Scanner;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Book;
import bcu.de07.librarysystem.model.Library;
import bcu.de07.librarysystem.model.Loan;
import bcu.de07.librarysystem.model.Patron;

public class LoanDataManager implements DataManager {
    
    public final String RESOURCE = "./resources/data/loans.txt";

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.8 (Save the status of the system to the backend storage)
     * Description: Reads the loans text file, recreates the Loan objects, and re-links 
     * the Book to the Patron so the system remembers who has what.
     */
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        File file = new File(RESOURCE);
        if (!file.exists()) {
            return; // If the file doesn't exist yet, don't crash
        }

        try (Scanner sc = new Scanner(file)) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int patronId = Integer.parseInt(properties[0]);
                    int bookId = Integer.parseInt(properties[1]);
                    LocalDate startDate = LocalDate.parse(properties[2]);
                    LocalDate dueDate = LocalDate.parse(properties[3]);

                    // Find the actual patron and book objects from the library
                    Patron patron = library.getPatronByID(patronId);
                    Book book = library.getBookByID(bookId);
                    
                    // Re-create the loan connection
                    Loan loan = new Loan(patron, book, startDate, dueDate);
                    
                    // Attach the loan to the book and add the book to the patron's list
                    book.setLoan(loan);
                    patron.addBook(book);
                    
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException | LibraryException ex) {
                    throw new LibraryException("Unable to parse loan on line " + line_idx + "\nError: " + ex);
                }
                line_idx++;
            }
        }
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.8 (Save the status of the system to the backend storage)
     * Description: Loops through all books and saves the loan details to the text file 
     * ONLY if the book is currently on loan.
     */
    @Override
    public void storeData(Library library) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Book book : library.getBooks()) {
                if (book.isOnLoan()) {
                    Loan loan = book.getLoan();
                    out.print(loan.getPatron().getId() + SEPARATOR);
                    out.print(loan.getBook().getId() + SEPARATOR);
                    out.print(loan.getStartDate() + SEPARATOR);
                    out.print(loan.getDueDate() + SEPARATOR);
                    out.println();
                }
            }
        }
    }
}
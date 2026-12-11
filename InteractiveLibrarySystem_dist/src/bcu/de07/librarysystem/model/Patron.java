package bcu.de07.librarysystem.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import bcu.de07.librarysystem.main.LibraryException;

public class Patron {
    
    private int id;
    private String name;
    private String phone;
    private final List<Book> books = new ArrayList<>();
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.1 (Add new Patrons)
     * Description: Constructor to initialise the basic details of a new library member.
     */
    public Patron(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    // Standard Getters (Added to support displaying details and file saving)
    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public List<Book> getBooks() { return books; }
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.5 (Borrow: Issue Books to Patrons)
     * Description: Handles the logic of borrowing a book, creating a Loan object, 
     * attaching it to the book, and adding the book to the patron's list.
     */
    public void borrowBook(Book book, LocalDate dueDate) throws LibraryException {
        if (book.isOnLoan()) {
            throw new LibraryException("This book is already on loan.");
        }
        
        // Create the loan object holding the reference to Book, Patron, and Due Date
        Loan newLoan = new Loan(this, book, LocalDate.now(), dueDate);
        
        // Add loan to the book and add book to the patron's list
        book.setLoan(newLoan);
        books.add(book);
    }

    /* 
     * Implemented by: Maryam
     * Reviewed by: Sufyaan
     * Checklist: 4.7 (Renew: Renew an existing Loan)
     * Description: Updates the due date of an existing loan.
     */
    public void renewBook(Book book, LocalDate dueDate) throws LibraryException {
        if (!books.contains(book)) {
            throw new LibraryException("You do not have this book.");
        }
        // Update the due date on the associated Loan object
        book.setDueDate(dueDate);
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Checklist: 4.6 (Return issued books)
     * Description: Updates book availability and removes it from the Patron's list.
     */
    public void returnBook(Book book) throws LibraryException {
        if (!books.contains(book)) {
            throw new LibraryException("You do not have this book.");
        }
        // Remove from patron list and clear from book
        books.remove(book);
        book.returnToLibrary();
    }
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.8 (Save/Load status)
     * Description: Helper method used by the DataManager to rebuild the patron's 
     * book list when loading from the text file.
     */
    public void addBook(Book book) {
        books.add(book);
    }
}
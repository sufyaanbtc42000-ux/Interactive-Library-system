package bcu.de07.librarysystem.model;

import java.time.LocalDate;

import bcu.de07.librarysystem.main.LibraryException;

public class Book {
    
    private int id;
    private String title;
    private String author;
    private String publicationYear;

    private Loan loan;

    public Book(int id, String title, String author, String publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
    }

    public int getId() {
        return id;
    } 

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getAuthor() {
        return author;
    }
    
    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(String publicationYear) {
        this.publicationYear = publicationYear;
    }
	
    public String getDetailsShort() {
        return "Book #" + id + " - " + title;
    }

    /* 
     * Implemented by: Maryam
     * Reviewed by: Sufyaan
     * Checklist: 4.2 (Show a book stored in the system)
     * Description: Returns a formatted string with all the book's details.
     */
    public String getDetailsLong() {
        String details = "Book #" + id + "\nTitle: " + title + "\nAuthor: " + author + 
                         "\nPublication Year: " + publicationYear + "\nStatus: " + getStatus();
        // If the book is currently on loan, add the due date to the details.
        if (isOnLoan()) {
            details += "\nDue Date: " + getDueDate();
        }
        return details;
    }
    
    public boolean isOnLoan() {
        return (loan != null);
    }
    
    /* 
     * Implemented by: Maryam
     * Reviewed by: Sufyaan
     * Checklist: 4.2 (Show a book stored in the system)
     * Description: Checks the loan status to determine if the book is available or on loan.
     */
    public String getStatus() {
        if (isOnLoan()) {
            return "On loan";
        }
        return "Available";
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.5 (Borrow: Issue Books to Patrons)
     * Description: Retrieves the due date from the associated Loan object.
     */
    public LocalDate getDueDate() {
        if (isOnLoan()) {
            return loan.getDueDate();
        }
        return null;
    }
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Checklist: 4.7 (Renew: Renew an existing Loan)
     * Description: Updates the due date on the Loan object. Throws an exception if the book isn't on loan.
     */
    public void setDueDate(LocalDate dueDate) throws LibraryException {
        if (loan != null) {
            loan.setDueDate(dueDate);
        } else {
            throw new LibraryException("Cannot set due date. This book is not on loan.");
        }
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Checklist: 4.6 (Return issued books)
     * Description: Sets the loan to null, which updates the book's status to reflect its availability.
     */
    public void returnToLibrary() {
        loan = null;
    }
}
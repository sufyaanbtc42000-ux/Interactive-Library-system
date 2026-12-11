package bcu.de07.librarysystem.model;

import java.time.LocalDate;

public class Loan {
    
    private Patron patron;
    private Book book;
    private LocalDate startDate;
    private LocalDate dueDate;

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.5 (Borrow: Issue Books to Patrons)
     * Description: This constructor connects the Patron, the Book, and the dates together.
     */
    public Loan(Patron patron, Book book, LocalDate startDate, LocalDate dueDate) {
        this.patron = patron;
        this.book = book;
        this.startDate = startDate;
        this.dueDate = dueDate;
    }
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.5 (Borrow: Issue Books to Patrons)
     * Description: Getter methods to retrieve the details of the loan.
     */
    public Patron getPatron() {
        return patron;
    }

    public Book getBook() {
        return book;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Checklist: 4.7 (Renew: Renew an existing Loan)
     * Description: Getter for the due date so the system knows when the book is due back.
     */
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Maryam
     * Checklist: 4.7 (Renew: Renew an existing Loan)
     * Description: Setter to update the due date when a loan is renewed.
     */
    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }
}
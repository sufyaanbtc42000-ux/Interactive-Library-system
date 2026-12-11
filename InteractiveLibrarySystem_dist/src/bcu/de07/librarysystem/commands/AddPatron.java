package bcu.de07.librarysystem.commands;

import java.time.LocalDate;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Library;
import bcu.de07.librarysystem.model.Patron;

public class AddPatron implements Command {

    private final String name;
    private final String phone;

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.1 (Add new Patrons to the system)
     * Description: Constructor takes the name and phone number provided by the user.
     */
    public AddPatron(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.1 (Add new Patrons to the system)
     * Description: Executes the command by generating a new ID, creating the Patron object, 
     * and adding them to the Library's database.
     */
    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // Generate a simple ID based on the current number of patrons
        int nextId = library.getPatrons().size() + 1; 
        
        // Create the new Patron object
        Patron newPatron = new Patron(nextId, name, phone);
        
        // Add them to the Library system
        library.addPatron(newPatron);
        
        // Confirm to the user that it worked
        System.out.println("Patron added successfully with ID: " + nextId);
    }
}
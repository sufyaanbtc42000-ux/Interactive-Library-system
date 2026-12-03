package bcu.de07.librarysystem.commands;

import java.time.LocalDate;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Library;

public class AddPatron implements Command {

    private final String name;
    private final String phone;

    public AddPatron(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        // TODO: implementation here
    }
}
 
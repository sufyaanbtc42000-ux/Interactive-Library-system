package bcu.de07.librarysystem.commands;

import java.time.LocalDate;

import bcu.de07.librarysystem.gui.MainWindow;
import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Library;

public class LoadGUI implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        new MainWindow(library);
    }
    
}
 
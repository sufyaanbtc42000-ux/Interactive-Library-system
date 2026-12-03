package bcu.de07.librarysystem.data;

import java.io.IOException;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Library;

public interface DataManager {
    
    public static final String SEPARATOR = "::";
    
    public void loadData(Library library) throws IOException, LibraryException;
    public void storeData(Library library) throws IOException;
}
 
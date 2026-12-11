package bcu.de07.librarysystem.data;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Library;
import bcu.de07.librarysystem.model.Patron;

public class PatronDataManager implements DataManager {

    private final String RESOURCE = "./resources/data/patrons.txt";
    
    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.8 (Save the status of the system to the backend storage)
     * Description: Reads the text file line by line, splits the string using the SEPARATOR,
     * and recreates the Patron objects so the system loads them back into memory.
     */
    @Override
    public void loadData(Library library) throws IOException, LibraryException {
        File file = new File(RESOURCE);
        if (!file.exists()) {
            return; // If the file doesn't exist yet, don't crash the program
        }

        try (Scanner sc = new Scanner(file)) {
            int line_idx = 1;
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] properties = line.split(SEPARATOR, -1);
                try {
                    int id = Integer.parseInt(properties[0]);
                    String name = properties[1];
                    String phone = properties[2];
                    
                    // Recreate the patron and add them back to the library
                    Patron patron = new Patron(id, name, phone);
                    library.addPatron(patron);
                } catch (NumberFormatException | ArrayIndexOutOfBoundsException ex) {
                    throw new LibraryException("Unable to parse patron on line " + line_idx + "\nError: " + ex);
                }
                line_idx++;
            }
        }
    }

    /* 
     * Implemented by: Sufyaan
     * Reviewed by: Anisa
     * Checklist: 4.8 (Save the status of the system to the backend storage)
     * Description: Loops through every patron in the library and writes their details
     * to the text file, separated by the SEPARATOR string.
     */
    @Override
    public void storeData(Library library) throws IOException {
        try (PrintWriter out = new PrintWriter(new FileWriter(RESOURCE))) {
            for (Patron patron : library.getPatrons()) {
                out.print(patron.getId() + SEPARATOR);
                out.print(patron.getName() + SEPARATOR);
                out.print(patron.getPhone() + SEPARATOR);
                out.println();
            }
        }
    }
}
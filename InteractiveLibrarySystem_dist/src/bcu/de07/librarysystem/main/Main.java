package bcu.de07.librarysystem.main;

import java.io.*;
import java.time.LocalDate;

import bcu.de07.librarysystem.commands.Command;
import bcu.de07.librarysystem.data.LibraryData;
import bcu.de07.librarysystem.model.Library;

public class Main {

    public static void main(String[] args) throws IOException, LibraryException {
        
        Library library = LibraryData.load();

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Library system");
        System.out.println("Enter 'help' to see a list of available commands.");
        while (true) {
            System.out.print("> ");
            String line = br.readLine();
            if (line.equals("exit")) {
                break;
            }

            try {
                Command command = CommandParser.parse(line);
                command.execute(library, LocalDate.now());                
            } catch (LibraryException ex) {
                System.out.println(ex.getMessage());
            }
        }
        
        // Implemented by: Sufyaan
        // Checklist: 4.8 (Save the status of the system to the backend storage)
        // Description: Wrapped in a try-catch to ensure we see if saving fails.
        try {
            LibraryData.store(library);
            System.out.println("Data saved successfully!");
        } catch (Exception e) {
            System.out.println("FAILED TO SAVE DATA!");
            e.printStackTrace();
        }
        
        System.exit(0);
    }
}
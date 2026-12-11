package bcu.de07.librarysystem.main;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;

import bcu.de07.librarysystem.commands.AddBook;
import bcu.de07.librarysystem.commands.AddPatron;
import bcu.de07.librarysystem.commands.Borrow;
import bcu.de07.librarysystem.commands.Command;
import bcu.de07.librarysystem.commands.Help;
import bcu.de07.librarysystem.commands.ListBooks;
import bcu.de07.librarysystem.commands.LoadGUI;
import bcu.de07.librarysystem.commands.Return;

public class CommandParser {
    
    public static Command parse(String line) throws IOException, LibraryException {
        try {
            String[] parts = line.split(" ", 3);
            String cmd = parts[0];

            // TODO: Link your implemented features to commands here 
            if (cmd.equals("addbook")) {
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Title: ");
                String title = br.readLine();
                System.out.print("Author: ");
                String author = br.readLine();
                System.out.print("Publication Year: ");
                String publicationYear = br.readLine();
                
                return new AddBook(title, author, publicationYear);
                
            } else if (cmd.equals("addpatron")) {
                /* 
                 * Implemented by: Sufyaan
                 * Reviewed by: Anisa
                 * Checklist: 4.1 (Add new Patrons)
                 */
                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                System.out.print("Name: ");
                String name = br.readLine();
                System.out.print("Phone: ");
                String phone = br.readLine();
                
                return new AddPatron(name, phone);
                
            } else if (cmd.equals("loadgui")) {
                return new LoadGUI();
                
            } else if (parts.length == 1) {
                if (line.equals("listbooks")) {
                    return new ListBooks();
                } else if (line.equals("listpatrons")) {
                    // TODO: Maryam (4.4)
                } else if (line.equals("help")) {
                    return new Help();
                }
                
            } else if (parts.length == 2) {
                int id = Integer.parseInt(parts[1]);

                if (cmd.equals("showbook")) {
                    // TODO: Maryam (4.2)
                } else if (cmd.equals("showpatron")) {
                    // TODO: Anisa (4.3)
                }
                
            } else if (parts.length == 3) {
                int patronID = Integer.parseInt(parts[1]);
                int bookID = Integer.parseInt(parts[2]);

                if (cmd.equals("borrow")) {
                    /* 
                     * Implemented by: Sufyaan
                     * Reviewed by: Anisa
                     * Checklist: 4.5 (Borrow: Issue Books to Patrons)
                     */
                    return new Borrow(patronID, bookID);
                    
                } else if (cmd.equals("renew")) {
                    // TODO: Maryam (4.7)
                } else if (cmd.equals("return")) {
                    /* 
                     * Implemented by: Sufyaan
                     * Reviewed by: Maryam
                     * Checklist: 4.6 (Return issued books)
                     */
                    return new Return(patronID, bookID);
                }
            }
        } catch (NumberFormatException ex) {

        }

        throw new LibraryException("Invalid command.");
    }
}
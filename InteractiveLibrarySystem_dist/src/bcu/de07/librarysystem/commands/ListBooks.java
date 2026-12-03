package bcu.de07.librarysystem.commands;

import java.time.LocalDate;
import java.util.List;

import bcu.de07.librarysystem.main.LibraryException;
import bcu.de07.librarysystem.model.Book;
import bcu.de07.librarysystem.model.Library;

public class ListBooks implements Command {

    @Override
    public void execute(Library library, LocalDate currentDate) throws LibraryException {
        List<Book> books = library.getBooks();
        for (Book book : books) {
            System.out.println(book.getDetailsShort());
        }
        System.out.println(books.size() + " book(s)");
    }
}
 
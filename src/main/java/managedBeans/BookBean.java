package managedBeans;

import ejbs.BookService;
import entities.Book;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import jakarta.servlet.http.Part;
import jakarta.faces.context.FacesContext;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Named("bookBean")
@RequestScoped
public class BookBean {
    @EJB BookService bookService;
    private Book book = new Book();
    private List<Book> books;

    public Part getFile() {
        return file;
    }

    public void setFile(Part file) {
        this.file = file;
    }
        private Part file; // jakarta.servlet.http.Part

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public List<Book> getBooks() {
        return books;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    @PostConstruct
    public void init() {
        books = bookService.getAllBooks();
    }

    public String save() {
    try {
        // **** 1. Choose a permanent folder OUTSIDE Payara ****
        String uploadRoot = "D:/Uploads";   // CHANGE THIS PATH as needed

        // Create the folder if it does not exist
        Path uploadDir = Paths.get(uploadRoot);
        if (!Files.exists(uploadDir)) {
            Files.createDirectories(uploadDir);
        }

        // **** 2. Handle file upload ****
        if (file != null && file.getSize() > 0) {

            // original user file name
            String submitted = Paths.get(file.getSubmittedFileName())
                                    .getFileName().toString();

            // unique name to avoid collisions
            String unique = UUID.randomUUID().toString() + "_" + submitted;

            // where to save the uploaded file
            Path target = uploadDir.resolve(unique);

            // copy stream -> file
            try (InputStream in = file.getInputStream()) {
                Files.copy(in, target, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            }

            // store only filename in DB
            book.setPhoto(unique);
        }

        // **** 3. Save book to database ****
        if (book.getId() == null) {
            bookService.createBook(book);
        } else {
            bookService.updateBook(book);
        }

        // **** 4. Reset page state ****
        books = bookService.getAllBooks();
        book = new Book();
        file = null;

        return "adminBooks";

    } catch (Exception ex) {
        ex.printStackTrace();
        return null;
    }
}

    public void edit(Book b) { this.book = b; }
    public void newBook() { this.book = new Book(); }
    public String delete(Long id) {
        bookService.deleteBook(id);
        books = bookService.getAllBooks();
        return null;
    }

    // getters/setters
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejbs;

import entities.Book;
import jakarta.ejb.Local;
import java.util.List;

/**
 *
 * @author Jenika
 */
@Local
public interface BookServiceLocal {
    public List<Book> getAllBooks();
    public void createBook(Book b);
    public void updateBook(Book b);
    public void deleteBook(Long id);
}

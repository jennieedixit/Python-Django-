package ejbs;

import entities.Book;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import jakarta.annotation.security.RolesAllowed;
import jakarta.annotation.security.PermitAll;

@Stateless
public class BookService{

    @PersistenceContext(unitName = "my_pu")
    private EntityManager em;

    @PermitAll
    public List<Book> getAllBooks() {
        return em.createQuery("SELECT b FROM Book b", Book.class).getResultList();
    }

    @RolesAllowed("admin")
    public void createBook(Book b) {
        em.persist(b);
    }

    @RolesAllowed("admin")
    public void updateBook(Book b) {
        em.merge(b);
    }

    @RolesAllowed("admin")
    public void deleteBook(Long id) {
        Book b = em.find(Book.class, id);
        if (b != null) em.remove(b);
    }
}
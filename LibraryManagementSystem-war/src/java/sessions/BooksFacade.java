package sessions;

import entities.Books;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

@Stateless
public class BooksFacade extends AbstractFacade<Books> {

    @PersistenceContext(unitName = "LibraryManagementSystem-warPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public BooksFacade() {
        super(Books.class);
    }

    @Override
    public void remove(Books book) {
        em.remove(em.merge(book));
    }

    public List<Books> getAllBooks() {
        return em.createNamedQuery("Books.findAll", Books.class).getResultList();
    }

    public Books find(Integer id) {
        return super.find(id);
    }

    public void createBook(Books book) {
        if (book != null) {
            em.persist(book);  
        }
    }

}

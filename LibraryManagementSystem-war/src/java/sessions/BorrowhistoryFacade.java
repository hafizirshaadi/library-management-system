package sessions;

import entities.Borrowhistory;
import java.util.List;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;

@Stateless
public class BorrowhistoryFacade extends AbstractFacade<Borrowhistory> {

    @PersistenceContext(unitName = "LibraryManagementSystem-warPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public BorrowhistoryFacade() {
        super(Borrowhistory.class);
    }

    public List<Borrowhistory> findByUser(String username) {
        TypedQuery<Borrowhistory> query = em.createQuery("SELECT b FROM Borrowhistory b WHERE b.username = :username", Borrowhistory.class);
        query.setParameter("username", username);
        return query.getResultList();
    }

    public List<Borrowhistory> findByUsername(String username) {
        return em.createQuery("SELECT b FROM Borrowhistory b WHERE b.username = :username", Borrowhistory.class)
                .setParameter("username", username)
                .getResultList();
    }

    public Borrowhistory findById(Integer borrowId) {
        try {
            return em.find(Borrowhistory.class, borrowId);
        } catch (Exception e) {
            return null; // Return null if no record is found
        }
    }

    
    public List<Borrowhistory> findAllBorrowHistory() {
        return em.createQuery("SELECT b FROM Borrowhistory b", Borrowhistory.class)
                .getResultList();
    }

}

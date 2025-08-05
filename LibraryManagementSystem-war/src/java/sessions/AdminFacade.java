/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sessions;

import entities.Admin;
import javax.ejb.Stateless;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

/**
 *
 * @author ASUS
 */
@Stateless
public class AdminFacade extends AbstractFacade<Admin> {

    @PersistenceContext(unitName = "LibraryManagementSystem-warPU")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public AdminFacade() {
        super(Admin.class);
    }

    
    public boolean validateAdmin(String username, String password) {
        try {
            Admin admin = em.createQuery("SELECT a FROM Admin a WHERE a.username = :username AND a.password = :password", Admin.class)
                            .setParameter("username", username)
                            .setParameter("password", password)
                            .getSingleResult();
            return admin != null;
        } catch (Exception e) {
            return false; // No match found
        }
    }
}

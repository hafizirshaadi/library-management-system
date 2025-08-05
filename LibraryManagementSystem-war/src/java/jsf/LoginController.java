/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsf;

import entities.Users;
import sessions.UsersFacade;
import sessions.AdminFacade;
import javax.ejb.EJB;
import javax.inject.Inject;  
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;

@ManagedBean
@RequestScoped
public class LoginController {

    private String username;
    private String password;

    @EJB
    private UsersFacade usersFacade;

    @EJB
    private AdminFacade adminFacade;

    @Inject
    private UserSession userSession;  

    
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String login() {
        try {
            // Check if the user is an admin
            if ("Admin".equals(username)) {
                if (adminFacade.validateAdmin(username, password)) {
                    // Set username in the session
                    userSession.setUsername(username);
                    FacesContext.getCurrentInstance().addMessage(null,
                            new FacesMessage(FacesMessage.SEVERITY_INFO, "Login Successful", null));
                    return "Pages/adminMenu.xhtml?faces-redirect=true";
                }
            }

            // Check if the user is a regular user
            Users user = usersFacade.findByUsernameAndPassword(username, password);
            if (user != null) {
                // Set username in the session
                userSession.setUsername(username);
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_INFO, "Login Successful", null));
                return "Pages/menu.xhtml?faces-redirect=true";
            }

            // If no match is found
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid username or password", null));
            return null;

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "An error occurred: " + e.getMessage(), null));
            return null;
        }
    }
}

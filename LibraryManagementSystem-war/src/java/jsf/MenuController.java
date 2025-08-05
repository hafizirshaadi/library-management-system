/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jsf;

import entities.Borrowhistory;
import java.io.Serializable;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;
import javax.faces.view.ViewScoped;
import sessions.BorrowhistoryFacade;

@Named
@ViewScoped
public class MenuController implements Serializable {

    @Inject
    private BorrowhistoryFacade borrowhistoryFacade;

    @Inject
    private UserSession userSession; 

    private List<Borrowhistory> borrowHistoryList;
    private String username;

    @PostConstruct
    public void init() {
        
        username = userSession.getUsername();

        borrowHistoryList = borrowhistoryFacade.findByUsername(username);
    }

    public List<Borrowhistory> getBorrowHistoryList() {
        return borrowHistoryList;
    }
    public void refreshBorrowHistory() {
        borrowHistoryList = borrowhistoryFacade.findByUsername(username);
    }
    public String getUsername() {
        return username;
    }

    public String logout() {
        userSession.logout();
        return "login.xhtml?faces-redirect=true"; 
    }
}


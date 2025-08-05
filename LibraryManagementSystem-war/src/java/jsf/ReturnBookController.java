package jsf;

import entities.Books;
import entities.Borrowhistory;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;

import javax.inject.Inject;
import javax.inject.Named;
import sessions.BorrowhistoryFacade;
import jsf.util.JsfUtil;
import sessions.BooksFacade;

@Named
@RequestScoped
public class ReturnBookController {

    @Inject
    private BorrowhistoryFacade borrowhistoryFacade;
    @Inject
    private UserSession userSession;
    @Inject
    private BooksFacade booksFacade;
    private List<Borrowhistory> borrowHistoryList;
    private String borrowID; 
    private String username; 

    @PostConstruct
    public void init() {
        username = userSession.getUsername();
        if (username != null) {
            borrowHistoryList = borrowhistoryFacade.findByUsername(username);
        } else {
            borrowHistoryList = new ArrayList<>();
        }
    }

   public String returnBook() {
    try {
        Integer id = Integer.parseInt(borrowID);
        Borrowhistory borrowHistory = borrowhistoryFacade.findById(id);

        if (borrowHistory != null) {
            Books book = borrowHistory.getBookid();

            if (book != null) {
                book.setBookstatus("Available");
                booksFacade.edit(book); 
            }

            borrowhistoryFacade.remove(borrowHistory);
            
            
            borrowHistoryList = borrowhistoryFacade.findByUsername(username);

            
           
            return "menu.xhtml?faces-redirect=true"; 
        } else {
            JsfUtil.addErrorMessage("Borrow history record not found!");
        }
    } catch (NumberFormatException e) {
        JsfUtil.addErrorMessage("Invalid Borrow ID!");
    } catch (Exception e) {
        JsfUtil.addErrorMessage("An error occurred while returning the book!");
    }
    
    return null;  
}


    public List<Borrowhistory> getBorrowHistoryList() {
        return borrowHistoryList;
    }

    public String getBorrowID() {
        return borrowID;
    }

    public void setBorrowID(String borrowID) {
        this.borrowID = borrowID;
    }

    public String getUsername() {
        return username;
    }
}

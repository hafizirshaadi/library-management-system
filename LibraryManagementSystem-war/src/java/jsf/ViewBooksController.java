package jsf;

import entities.Books;
import entities.Borrowhistory;
import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import sessions.BooksFacade;
import sessions.BorrowhistoryFacade;

import java.util.List;
import javax.faces.view.ViewScoped; 
import java.io.Serializable;

@Named
@ViewScoped 
public class ViewBooksController implements Serializable {

    @Inject
    private BooksFacade booksFacade;

    @Inject
    private BorrowhistoryFacade borrowhistoryFacade;

    @Inject
    private UserSession userSession;

    private List<Books> books;
    private Integer selectedBookId; 
    private String bookTitle;
    private String username;
    private String startDate;  
    private String endDate;    

    @PostConstruct
    public void init() {
        books = booksFacade.getAllBooks();
        username = userSession.getUsername();
    }

    public List<Books> getBooks() {
        return books;
    }

    public Integer getSelectedBookId() {
        return selectedBookId;
    }

    public void setSelectedBookId(Integer selectedBookId) {
        this.selectedBookId = selectedBookId;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getStartDate() {
        return startDate;
    }

    public void setStartDate(String startDate) {
        this.startDate = startDate;
    }

    public String getEndDate() {
        return endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void prepareBorrow(Integer bookId) {
        if (bookId == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error, Book ID is null. ", ""));
            return;
        }

        Books selectedBook = booksFacade.find(bookId);
        if (selectedBook != null) {
            if ("Unavailable".equalsIgnoreCase(selectedBook.getBookstatus())) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error, The book that you selected is currently unavailable.",
                                ""));
                return;
            }

            this.selectedBookId = selectedBook.getBookid();
            this.bookTitle = selectedBook.getBooktitle();

            
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,Selected book not found.", ""));
        }
    }

    public String submitBorrow() {
        FacesContext context = FacesContext.getCurrentInstance();

        // Validate start and end dates
        if (startDate == null || startDate.isEmpty() || endDate == null || endDate.isEmpty()) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,Both start and return dates are required.", ""));
            return null;
        }

        if (!startDate.matches("\\d{2}/\\d{2}/\\d{4}") || !endDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,Invalid date format. Use dd/MM/yyyy.", ""));
            return null;
        }

        if (endDate.compareTo(startDate) < 0) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,Return date must be after borrow date.", ""));
            return null;
        }

        if (selectedBookId == null) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,No book selected for borrowing.", ""));
            return null;
        }
        Books selectedBook = booksFacade.find(selectedBookId);
        if (selectedBook == null) {
            context.addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error,Selected book not found.", ""));
            return null;
        }

        Borrowhistory borrowHistory = new Borrowhistory();
        borrowHistory.setUsername(username);
        borrowHistory.setBookid(new Books(selectedBookId)); 
        borrowHistory.setBooktitle(bookTitle);
        borrowHistory.setBorrowdate(startDate);
        borrowHistory.setReturndate(endDate);

        selectedBook.setBookstatus("Unavailable");
        booksFacade.edit(selectedBook);

        // Save to database
        borrowhistoryFacade.create(borrowHistory);

        context.addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Success",
                        "Book titled '" + bookTitle + "' borrowed successfully."));

        resetForm();
        return "menu.xhtml?faces-redirect=true";
    }

    private void resetForm() {
        this.selectedBookId = null;
        this.bookTitle = null;
        this.startDate = null;
        this.endDate = null;
    }
}

package jsf;

import entities.Books;
import entities.Borrowhistory;
import sessions.BooksFacade;
import sessions.BorrowhistoryFacade;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@SessionScoped
public class AdminMenuController implements Serializable {

    @Inject
    private BooksFacade booksFacade;
    @Inject
    private BorrowhistoryFacade borrowhistoryFacade;

    private List<Borrowhistory> borrowHistoryList;
    private List<Books> books;
    private Books selectedBook; 
    private Books newBook = new Books(); 

    @PostConstruct
    public void init() {
        books = booksFacade.getAllBooks();
        borrowHistoryList = borrowhistoryFacade.findAllBorrowHistory(); 

    }

    public List<Borrowhistory> getBorrowHistoryList() {
        return borrowHistoryList;
    }

    public List<Books> getBooks() {
        return books;
    }

    public void setBooks(List<Books> books) {
        this.books = books;
    }

    public Books getSelectedBook() {
        return selectedBook;
    }

    public void setSelectedBook(Books selectedBook) {
        this.selectedBook = selectedBook;
    }

    public Books getNewBook() {
        return newBook;
    }

    public void setNewBook(Books newBook) {
        this.newBook = newBook;
    }

    public String addBookAction() {
        FacesContext context = FacesContext.getCurrentInstance();

        String publishDate = newBook.getPublishdate();
        if (publishDate == null || !publishDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Invalid date format. Use dd/MM/yyyy."));
            return null;
        }

        if (newBook.getBookstatus() == null || newBook.getBookstatus().isEmpty()) {
            newBook.setBookstatus("Available");
        }

        booksFacade.createBook(newBook);

        books = booksFacade.getAllBooks();

        newBook = new Books();
        return "adminMenu.xhtml?faces-redirect=true";
    }

    public String prepareEdit(int bookId) {
        selectedBook = booksFacade.find(bookId);
        return "editBook.xhtml?faces-redirect=true";
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/Pages/login.xhtml?faces-redirect=true"; 
    }

    public String updateBookAction() {
        FacesContext context = FacesContext.getCurrentInstance();

        String publishDate = selectedBook.getPublishdate();
        if (publishDate == null || !publishDate.matches("\\d{2}/\\d{2}/\\d{4}")) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error Invalid date format. Use dd/MM/yyyy.", ""));
            return null;
        }

        booksFacade.edit(selectedBook);
        books = booksFacade.getAllBooks();

        newBook = new Books();
        return "adminMenu.xhtml?faces-redirect=true";
    }

    public String deleteBook(int bookId) {
        FacesContext context = FacesContext.getCurrentInstance();

        try {
            selectedBook = booksFacade.find(bookId);
            
            if (selectedBook != null) {
                booksFacade.remove(selectedBook); // Remove the book
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Success,Book deleted successfully.", ""));
            } else {
                context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error Book not found.", ""));
            }
        } catch (Exception e) {
            context.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "The Book is now currently have been borrowed ", ""));
        }

        books = booksFacade.getAllBooks();
        return null;
    }
}

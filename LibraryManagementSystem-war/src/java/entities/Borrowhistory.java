/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entities;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author ASUS
 */
@Entity
@Table(name = "BORROWHISTORY")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Borrowhistory.findAll", query = "SELECT b FROM Borrowhistory b"),
    @NamedQuery(name = "Borrowhistory.findByBorrowid", query = "SELECT b FROM Borrowhistory b WHERE b.borrowid = :borrowid"),
    @NamedQuery(name = "Borrowhistory.findByUsername", query = "SELECT b FROM Borrowhistory b WHERE b.username = :username"),
    @NamedQuery(name = "Borrowhistory.findByBooktitle", query = "SELECT b FROM Borrowhistory b WHERE b.booktitle = :booktitle"),
    @NamedQuery(name = "Borrowhistory.findByBorrowdate", query = "SELECT b FROM Borrowhistory b WHERE b.borrowdate = :borrowdate"),
    @NamedQuery(name = "Borrowhistory.findByReturndate", query = "SELECT b FROM Borrowhistory b WHERE b.returndate = :returndate")})
public class Borrowhistory implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "BORROWID")
    private Integer borrowid;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "USERNAME")
    private String username;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "BOOKTITLE")
    private String booktitle;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "BORROWDATE")
    private String borrowdate;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "RETURNDATE")
    private String returndate;
    @JoinColumn(name = "BOOKID", referencedColumnName = "BOOKID")
    @ManyToOne
    private Books bookid;

    public Borrowhistory() {
    }

    public Borrowhistory(Integer borrowid) {
        this.borrowid = borrowid;
    }

    public Borrowhistory(Integer borrowid, String username, String booktitle, String borrowdate, String returndate) {
        this.borrowid = borrowid;
        this.username = username;
        this.booktitle = booktitle;
        this.borrowdate = borrowdate;
        this.returndate = returndate;
    }

    public Integer getBorrowid() {
        return borrowid;
    }

    public void setBorrowid(Integer borrowid) {
        this.borrowid = borrowid;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getBooktitle() {
        return booktitle;
    }

    public void setBooktitle(String booktitle) {
        this.booktitle = booktitle;
    }

    public String getBorrowdate() {
        return borrowdate;
    }

    public void setBorrowdate(String borrowdate) {
        this.borrowdate = borrowdate;
    }

    public String getReturndate() {
        return returndate;
    }

    public void setReturndate(String returndate) {
        this.returndate = returndate;
    }

    public Books getBookid() {
        return bookid;
    }

    public void setBookid(Books bookid) {
        this.bookid = bookid;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (borrowid != null ? borrowid.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Borrowhistory)) {
            return false;
        }
        Borrowhistory other = (Borrowhistory) object;
        if ((this.borrowid == null && other.borrowid != null) || (this.borrowid != null && !this.borrowid.equals(other.borrowid))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entities.Borrowhistory[ borrowid=" + borrowid + " ]";
    }
    
}

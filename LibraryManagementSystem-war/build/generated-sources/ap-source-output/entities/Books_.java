package entities;

import entities.Borrowhistory;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-01-22T17:38:32")
@StaticMetamodel(Books.class)
public class Books_ { 

    public static volatile SingularAttribute<Books, String> bookauthor;
    public static volatile ListAttribute<Books, Borrowhistory> borrowhistoryList;
    public static volatile SingularAttribute<Books, String> genre;
    public static volatile SingularAttribute<Books, String> publishdate;
    public static volatile SingularAttribute<Books, String> booktitle;
    public static volatile SingularAttribute<Books, Integer> bookid;
    public static volatile SingularAttribute<Books, String> bookstatus;

}
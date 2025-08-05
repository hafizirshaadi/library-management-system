package entities;

import entities.Books;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.7.12.v20230209-rNA", date="2025-01-22T17:38:32")
@StaticMetamodel(Borrowhistory.class)
public class Borrowhistory_ { 

    public static volatile SingularAttribute<Borrowhistory, String> returndate;
    public static volatile SingularAttribute<Borrowhistory, String> borrowdate;
    public static volatile SingularAttribute<Borrowhistory, Integer> borrowid;
    public static volatile SingularAttribute<Borrowhistory, String> booktitle;
    public static volatile SingularAttribute<Borrowhistory, String> username;
    public static volatile SingularAttribute<Borrowhistory, Books> bookid;

}
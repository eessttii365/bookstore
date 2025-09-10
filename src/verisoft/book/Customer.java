package verisoft.book;
import java.util.List;

// ממשק Customer – מגדיר מה כל לקוח צריך לדעת ולבצע
public interface Customer {
    String getName(); // מחזיר את שם הלקוח
    void buyBook(Book book); // פעולה של רכישת ספר
    List<Book> getPurchasedBooks(); // מחזיר רשימת ספרים שהלקוח רכש

}

package verisoft.book;

import java.util.ArrayList;
import java.util.List;

    public class RegularCustomer implements Customer {
        private String name;
        private List<Book> purchasedBooks;


        public RegularCustomer(String name) {
            this.name = name;
            this.purchasedBooks = new ArrayList<>();
        }

        // מימוש המתודה getName מהממשק
        @Override
        public String getName() {
            return name;
        }

        // מימוש המתודה buyBook מהממשק
        @Override
        public void buyBook(Book book) {
            purchasedBooks.add(book); // הוספת הספר לרשימה
            // הדפסת פרטי הרכישה כולל מחיר לאחר הנחה
            System.out.println(name + " bought: " + book.getTitle() + " for $" + (book.getPrice() - book.calculateDiscount()));
        }

        // מימוש המתודה getPurchasedBooks מהממשק
        @Override
        public List<Book> getPurchasedBooks() {
            return purchasedBooks;
        }
}

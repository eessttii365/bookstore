package verisoft.book;

public class NonFictionBook extends Book {
    private String subject;


    public NonFictionBook(String title, String author, double price, String subject) {
        super(title, author, price);
        this.subject = subject;
    }

    // יישום של חישוב הנחה עבור ספרי עיון
    @Override
    public double calculateDiscount() {
        return price * 0.05;
    }


    public String getSubject() {
        return subject;
    }
}

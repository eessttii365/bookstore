package verisoft.book;


public class FictionBook extends Book {
    private String genre;

    public FictionBook(String title, String author, double price, String genre) {
        super(title, author, price);
        this.genre = genre;
    }

    // יישום של חישוב הנחה עבור ספרי סיפורת
    @Override
    public double calculateDiscount() {
        return price * 0.10;
    }


    public String getGenre() {
        return genre;
    }
}

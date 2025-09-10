package verisoft.book;

public abstract class Book {
    private String title; // שם הספר – נגיש רק בתוך המחלקה
    private String author; // שם המחבר – נגיש רק בתוך המחלקה
    protected double price; // מחיר הספר – נגיש למחלקות שיורשות את Book

    public Book (String title, String author, double price){
        this.title=title;
        this.author=author;
        this.price=price;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }


    // מתודה אבסטרקטית לחישוב הנחה
    public abstract double calculateDiscount();
}

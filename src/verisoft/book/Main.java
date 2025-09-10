package verisoft.book;

public class Main {

            public static void main(String[] args) {
                Book fiction = new FictionBook("המצולע", "יונה ספיר", 50.0, "Classic");
                Book nonFiction = new NonFictionBook("מי מושלם", "מרים אדהאן", 60.0, "History");


                Customer regular = new RegularCustomer("שרה");
                Customer premium = new PremiumCustomer("יוסי", "PM12345");

                regular.buyBook(fiction);
                premium.buyBook(nonFiction);

                System.out.println("ספרים שנקנו ע\"י " + regular.getName() + ": " + regular.getPurchasedBooks().size());
                System.out.println("ספרים שנקנו ע\"י " + premium.getName() + ": " + premium.getPurchasedBooks().size());


            }
    }


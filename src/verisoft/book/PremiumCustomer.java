package verisoft.book;

    public class PremiumCustomer extends RegularCustomer {
        private String membershipId;


        public PremiumCustomer(String name, String membershipId) {
            super(name);
            this.membershipId = membershipId;
        }


        @Override
        public void buyBook(Book book) {
            double discount = book.calculateDiscount() + (book.getPrice() * 0.05);
            System.out.println(getName() + " (Premium) bought: " + book.getTitle() + " for $" + (book.getPrice() - discount));
            getPurchasedBooks().add(book);
        }


        public String getMembershipId() {
            return membershipId;
        }
}

public class Book {
    private String title;
    private double price;

    public Book(String title, double price) {
        this.title = title;
        this.price = price;
    }
    public String get_title() {
        return this.title;
    }
    public String getbook_info() {
        return this.title + "-" + this.price;
    }
}

class Textbook extends Book {
    private int edition;

    public Textbook(String title, double price, int edition) {
        super(title, price);
        this.edition = edition;
    }
    @Override
    public String getbook_info() {
        return super.getbook_info() + "-" + this.edition;
    }
    public boolean canSubstituteFor(Textbook other) {
        return this.get_title().equals(other.get_title()) && this.edition >= other.edition;
    }
}

class main2 {
    public static void main(String[] args) {
        Textbook txt1 = new Textbook("Harry Potter", 20, 7);
        Textbook txt2 = new Textbook("Harry Potter", 19, 6);

        System.out.println("The info of the first book:\n" + txt1.getbook_info());
        System.out.println(txt1.canSubstituteFor(txt2));
        
    }
}
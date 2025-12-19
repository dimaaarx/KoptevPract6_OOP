package Models;

public class Book extends Item {

    public Book(String title) {
        super(title);
    }

    @Override
    public void open() {
        System.out.println("Book.open");
    }

    @Override
    public void read() {
        System.out.println("Book.read");
    }

    @Override
    public String getType() {
        return "Book";
    }
}


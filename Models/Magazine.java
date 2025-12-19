package Models;

public class Magazine extends Item {

    public Magazine(String title) {
        super(title);
    }

    @Override
    public void open() {
        System.out.println("Magazine.open");
    }

    @Override
    public void read() {
        System.out.println("Magazine.read");
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}

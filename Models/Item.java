package Models;

public abstract class Item {
    protected String title;

    public Item(String title) {
        this.title = title;
    }

    public abstract void open();
    public abstract void read();
    public abstract String getType();

    public static void staticInfo() {
        System.out.println("Item.staticInfo");
    }
}


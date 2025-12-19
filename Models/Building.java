package Models;

public abstract class Building {
    protected String address;

    public Building(String address) {
        this.address = address;
    }

    public abstract void openDoor();
    public abstract void closeDoor();
    public abstract String getBuildingType();

    public static void staticInfo() {
        System.out.println("Building.staticInfo");
    }
}

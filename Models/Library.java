package Models;

public class Library extends Building {

    public Library(String address) {
        super(address);
    }

    @Override
    public void openDoor() {
        System.out.println("Library.openDoor");
    }

    @Override
    public void closeDoor() {
        System.out.println("Library.closeDoor");
    }

    @Override
    public String getBuildingType() {
        return "Library";
    }
}


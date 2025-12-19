package Main;

import Models.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Person p1 = new Author("Brandon", 48);
        Person p2 = new Librarian("Anna", 35);

        Item i1 = new Book("Mistborn");
        Item i2 = new Magazine("Tech Today");

        Building b1 = new Library("Main Street 10");

        ArrayList<Person> people = new ArrayList<>();
        people.add(p1);
        people.add(p2);

        for (Person p : people) {
            p.introduce();
            p.work();
            System.out.println("Role: " + p.getRole());
        }

        System.out.println();

        ArrayList<Item> items = new ArrayList<>();
        items.add(i1);
        items.add(i2);

        for (Item i : items) {
            i.open();
            i.read();
            System.out.println("Type: " + i.getType());
        }

        System.out.println();

        b1.openDoor();
        b1.closeDoor();
        System.out.println("Building type: " + b1.getBuildingType());
    }
}

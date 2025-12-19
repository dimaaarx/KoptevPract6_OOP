package Utils;

import Models.*;
import java.util.ArrayList;

public class Storage {

    public static ArrayList<Person> people = new ArrayList<>();
    public static ArrayList<Item> items = new ArrayList<>();
    public static ArrayList<Building> buildings = new ArrayList<>();

    public static void showAll() {
        System.out.println("Storage.showAll");
        System.out.println(people);
        System.out.println(items);
        System.out.println(buildings);
    }
}

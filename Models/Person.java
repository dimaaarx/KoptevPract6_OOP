package Models;

public abstract class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public abstract void introduce();
    public abstract void work();
    public abstract String getRole();

    public static void staticInfo() {
        System.out.println("Person.staticInfo");
    }
}

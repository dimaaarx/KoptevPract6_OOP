package Models;

public class Librarian extends Person {

    public Librarian(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Librarian.introduce — " + name);
    }

    @Override
    public void work() {
        System.out.println("Librarian.work — manages library");
    }

    @Override
    public String getRole() {
        return "Librarian";
    }
}


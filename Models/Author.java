package Models;

public class Author extends Person {

    public Author(String name, int age) {
        super(name, age);
    }

    @Override
    public void introduce() {
        System.out.println("Author.introduce — " + name);
    }

    @Override
    public void work() {
        System.out.println("Author.work — writes books");
    }

    @Override
    public String getRole() {
        return "Author";
    }
}


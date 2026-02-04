package unitFive;

public class Person {
    // Private fields (data)
    private String name;
    private int age;

    // Public constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Public accessor (getter)
    public String getName() {
        return name;
    }

    // Public mutator (setter)
    public void setAge(int age) {
        if (age >= 0) {     // basic validation
            this.age = age;
        }
    }

    // Public behavior method
    public void introduce() {
        System.out.println("Hi, I'm " + name + " and I'm " + age + " years old.");
    }
}

package unitFive;

// 5.2 Using a Class

// When you “use a class,” you are working with three core ideas:

// 1. A class describes what an object is and what it can do.
// It contains:
// - Fields (attributes) – data stored inside the object
// - Methods (behaviors) – actions the object can perform
// - Constructors – special methods that create and initialize objects
// - Access modifiers – keywords like public, private, and protected that control visibility

// 2. A public member method is a behavior that can be called from outside the class.

// - public -> anyone can call it
// - void -> it returns nothing
// - bark() -> method name
// - { ... } -> method body

// 3. Public methods are how other parts of the program use the object.

public class BookDemo {
    public static void main(String[] args) {
        // Create a Book object
        Book b = new Book();

        // Set attributes
        b.title = "Java Basics";
        b.author = "Bret May";
        b.pages = 120;

        // Call a public method
        b.printSummary();
    }
}

// - Book is the class (blueprint).
// - b is the object (actual book).
// - Fields (title, author, pages) store data.
// - printSummary() is a public member method that prints information.
// - Students see how to create an object, set its attributes, and call its methods.

// --------------------------------------------------------------------------------------------------------------------------------------------

package unitFive;

// 5.8 Overriding Member Methods

// Overriding happens when a derived class (subclass) provides its own version of a method that already exists in the base class (superclass).

// The subclass method:
// - Has the same name
// - Has the same return type
// - Has the same parameter list
// - Replaces the parent’s version when called on a subclass object
// - Allows subclasses to specialize behavior
// - Supports polymorphism (a key OOP concept)
// - Lets you write flexible, reusable code
// - Makes class hierarchies more realistic

// A generic Animal can “speak,” but each specific animal speaks differently:
// - Dog -> “Woof”
// - Cat -> “Meow”
// - Cow -> “Moo”
// They all share the same method name (speak()), but each overrides it.

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s1 = new Circle(3);
        Shape s2 = new Rectangle(4, 5);

        s1.draw();   // calls Circle's draw()
        s2.draw();   // calls Rectangle's draw()

        System.out.println("Circle area: " + s1.area());
        System.out.println("Rectangle area: " + s2.area());
    }
}

// Polymorphism and method overriding.
// 1. It enables polymorphism
// A Shape reference can point to any subclass, and the correct method runs automatically.
// 2. It allows specialization
// Each subclass can behave differently while sharing a common interface.
// 3. It reduces code duplication
// Shared logic stays in the parent; specialized logic goes in the child.
// 4. It makes code more flexible
// You can add new subclasses without changing existing code.

// --------------------------------------------------------------------------------------------------------------------------------------------

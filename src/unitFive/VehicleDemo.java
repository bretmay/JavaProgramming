package unitFive;

// 5.6 Derived Classes (Inheritance)

// Inheritance is one of the core pillars of object‑oriented programming. It allows one class to reuse, extend, or specialize another class.
// - The base class (also called the superclass or parent class) contains common fields and behaviors.
// - The derived class (also called the subclass or child class) inherits those members and can add new ones.
// - Reduces code duplication
// - Models real‑world “is‑a” relationships
// - Allows specialization
// - Enables polymorphism (covered in 5.8)

// A derived class inherits:
// - public fields and methods
// - protected fields and methods
// - default/package members (only if in same package)
// A derived class does not inherit:
// - private fields
// - private methods
// - Constructors (but it can call them)

public class VehicleDemo {
    public static void main(String[] args) {
        Car c = new Car("Toyota", 2020, 4);

        c.start();       // inherited from Vehicle
        c.honk();        // defined in Car
        c.printInfo();   // defined in Car
        c.stop();        // inherited from Vehicle
    }
}

// 1. Inheritance promotes code reuse
// Vehicle’s logic is written once and reused by all subclasses.
// 2. Subclasses specialize the parent
// Car adds new features but still behaves like a Vehicle.
// 3. Constructors are not inherited
// But subclasses can (and should) call them using super().
// 4. Access modifiers matter
// - private → not inherited
// - protected → inherited and accessible
// - public → inherited and accessible everywhere
// 5. Inheritance models real‑world relationships
// This helps students design cleaner, more intuitive class hierarchies.

// --------------------------------------------------------------------------------------------------------------------------------------------

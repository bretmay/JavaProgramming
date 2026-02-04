package unitFive;

// 5.7 Access by Members of Derived Classes

// This section teaches them how access modifiers control visibility and how subclasses interact with inherited members.

// - private -> only the class itself
// - protected -> the class + subclasses
// - public -> everyone
// - default -> package‑level only

// A private field or method is not inherited in a way that the subclass can access it directly.

// A protected field or method is accessible in subclasses, even if they are in different packages.

public class AccessDemo {
    public static void main(String[] args) {
        Manager m = new Manager("Bret", "Engineering", 120000, 8);
        m.printDetails();
    }
}

// protected allows subclass access but not public access.
// 1. Subclasses cannot access private fields
// They must use getters/setters or protected methods.
// 2. Protected is designed for inheritance
// It gives subclasses controlled access without exposing fields publicly.
// 3. Public members are inherited and accessible everywhere
// This is the simplest access level.
// 4. Access modifiers shape class design
// Students should think intentionally about what should be exposed and what should be hidden.
// 5. Good design hides data and exposes behavior
// This reinforces encapsulation from earlier sections.

// --------------------------------------------------------------------------------------------------------------------------------------------
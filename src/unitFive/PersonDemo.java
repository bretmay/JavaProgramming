package unitFive;

// 5.3 Defining a Class

// When you define a class, you are creating a blueprint for objects. The class describes:
// - What data the object will store → fields
// - What actions the object can perform → methods
// - How the object is created → constructors
// - Who is allowed to access what → access modifiers
// A class itself is not an object. It’s the template used to create objects.

// Private Fields
// Fields store the data inside an object.
// Good object‑oriented design keeps fields private, meaning:
// - Only the class itself can access them directly
// - Other classes cannot change them accidentally
// - You protect the object from invalid or unsafe data
// Example of a private field

// private int age;

// To interact with private fields, a class exposes public member methods. These include:
// - Accessors (getters) → return field values
// - Mutators (setters) → safely change field values
// - Other behaviors → actions the object can perform
// Public methods act as the interface to the object.
// Example:

public class PersonDemo {
    public static void main(String[] args) {
        // Create an object using the class definition
        Person p = new Person("Bret", 45);

        // Use public methods
        p.introduce();
        p.setAge(46);
        p.introduce();
    }
}

// - The class definition includes fields, methods, and a constructor.
// - Fields are private to protect the object’s internal state.// 
// - Public methods allow safe interaction with the object.
// - Students see how to create an object and call its behaviors.
// - This sets the stage for mutators/accessors in Section 5.4.


// A class defines attributes (fields) and behaviors (methods).
// - The class definition includes fields, methods, and a constructor.
// - Fields are private to protect the object’s internal state.
// - Public methods allow safe interaction with the object.
// - Students see how to create an object and call its behaviors.
// - This sets the stage for mutators/accessors in Section 5.4.

// --------------------------------------------------------------------------------------------------------------------------------------------

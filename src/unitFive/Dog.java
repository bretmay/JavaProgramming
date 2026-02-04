package unitFive;

// 5.1 Objects: Introduction

// What is an Object?
// An object is a thing your program can work with. It has:
// - Attributes (data it stores)
// - Behaviors (actions it can perform)
// In everyday life, you interact with objects constantly:
// - A car has attributes like color, speed, and fuel level, and behaviors like start(), stop(), and turn().
// - A phone has attributes like model and battery percentage, and behaviors like call(), text(), and takePicture().
// In Java, objects are created from classes, which act like blueprints.

// Objects allow you to:
// - Group related data and behavior together
// - Model real‑world things in code
// - Reuse code by creating multiple objects from the same class
// - Build larger programs in a structured, manageable way
// This is the foundation of object‑oriented programming (OOP).

// Think of this as a "Dog" object in real life:
// Dog
//   - name: "Rex"
//   - age: 3
//   - behavior: bark()

public class Dog {
    String name;

    public void bark() {
        System.out.println(name + " says: Woof!");
    }
}

class DogDemo {
    public static void main(String[] args) {
        Dog d = new Dog();   // create an object
        d.name = "Rex";      // set attribute
        d.bark();            // call behavior
    }
}

// Dog is the class (blueprint).
// d is the object (actual dog).
// Objects store data (name) and perform actions (bark()).

// --------------------------------------------------------------------------------------------------------------------------------------------

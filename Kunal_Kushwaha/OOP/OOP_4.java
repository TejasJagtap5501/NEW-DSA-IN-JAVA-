// Polymorphism in Java (Short Notes)
// Definition:Polymorphism means "one thing, many forms."

// Poly = Many
// Morphism = Forms

// In Java, the same method name can perform different actions depending on the object or parameters.

// Types of Polymorphism
// Java has 2 types:
// Compile-Time Polymorphism (Method Overloading)
// Run-Time Polymorphism (Method Overriding)

// 1. Compile-Time Polymorphism (Method Overloading)
// Same method name, different parameters.

// class Calculator {
//     int add(int a, int b) {
//         return a + b;
//     }

//     int add(int a, int b, int c) {
//         return a + b + c;
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         Calculator c = new Calculator();

//         System.out.println(c.add(10, 20));
//         System.out.println(c.add(10, 20, 30));
//     }
// }
// Output
// 30
// 60

// Key Points
// ✔ Same method name
// ✔ Different parameter list
// ✔ Decided at compile time
// ✔ Also called Static Polymorphism

// 2. Run-Time Polymorphism (Method Overriding)
// A child class provides its own implementation of a parent method.

// class Animal {

//     void sound() {
//         System.out.println("Animal Sound");
//     }
// }

// class Dog extends Animal {

//     @Override
//     void sound() {
//         System.out.println("Dog Barks");
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         Animal a = new Dog();

//         a.sound();
//     }
// }
// Output
// Dog Barks

// Why?
// Animal a = new Dog();
// Reference type → Animal  ( Reference only tell  the which thing you can assess ) accesing element should be in parent classs or refrenee( here both fun is same )
// Actual object → Dog    

// At runtime, Java checks the actual object, so it calls Dog's sound().

// Rules for Method Overriding
// ✔ Same method name
// ✔ Same parameters
// ✔ Inheritance required
// ✔ Cannot reduce access level
// ✔ Use @Override (recommended)
// Real-Life Example

// Imagine a Payment system:

// Payment
//    |
// -------------------------
// |          |            |
// UPI      Card        NetBanking

// Each class has:

// pay();

// But:

// UPI → QR payment
// Card → Card payment
// NetBanking → Bank login

// Same method name, different behavior.

// Interview Questions

public class OOP_4 {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.fun(); // output: Cat class
        Animal a = new Animal();
        a.fun(); // Animal Class

        Animal a2 = new Cat();
        a2.fun(); // output: Cat class

    }

}

class Animal {
    void fun() {
        System.out.println("Animal class");

    }
}

class Dog extends Animal {
    void fun() {
        System.out.println("Dog class ");
    }
}

class Cat extends Animal {
    void fun() {
        System.out.println("Cat class");
    }
}

/************************************************************ */

// 1. Encapsulation (Data Hiding)

// Definition:
// Encapsulation means wrapping data (variables) and methods together into a
// single class and hiding the data from direct access.

// We make variables private and access them using getter and setter methods.

// Example
class Student {
    private String name; // Hidden data
    // Setter

    public void setName(String name) {
        this.name = name;
    }

    // Getter
    public String getName() {
        return name;
    }
}

// public class Main {
// public static void main(String[] args) {
// Student s = new Student();

// s.setName("Tejas");
// System.out.println(s.getName());
// }
// }

// Why use Encapsulation?
// Protects data from unauthorized access.
// Allows validation before changing data.
// Makes code secure and easier to maintain.

// Real-life example: An ATM. You cannot directly access the bank's database.
// You interact through buttons and screens.

// /*****************************************************************/
// 2. Abstraction (Hiding Implementation)

// Definition:
// Abstraction means hiding the implementation details and showing only the
// essential functionality.
// The user knows what an object does, not how it does it.

// In Java, abstraction is achieved using:
// abstract classes
// interface
// Example (Abstract Class)
// abstract class Animal {

// abstract void sound(); // No implementation

// void sleep() {
// System.out.println("Sleeping...");
// }
// }

// class Dog extends Animal {

// @Override
// void sound() {
// System.out.println("Bark");
// }
// }

// public class Main {
// public static void main(String[] args) {
// Dog d = new Dog();

// d.sound();
// d.sleep();
// }
// }

// Output:
// Bark
// Sleeping...
// Why use Abstraction?
// Hides unnecessary implementation details.
// Reduces code complexity.
// Makes programs easier to use and extend.

// Real-life example: You drive a car using the steering wheel, accelerator, and
// brakes. You don't need to know how the engine works internally.
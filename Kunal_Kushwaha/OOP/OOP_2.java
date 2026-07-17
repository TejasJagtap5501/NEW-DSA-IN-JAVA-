// Notes:
// Package : 
// A package in Java is a collection of related classes, interfaces, and sub-packages used to organize code, avoid naming conflicts, provide access control, and improve code reusability.

// Remember This
// Package = Folder of related Java classes.
// package → Declares which package a class belongs to.
// import → Allows you to use classes from another package.
// Java provides built-in packages (java.util, java.io, etc.) and you can also create user-defined packages.

/************************************************************************ */
// Static word : 
// The static keyword in Java is used to make a variable, method, block, or nested class belong to the class rather than to individual objects. Static members are shared among all objects and can be accessed without creating an instance of the class
// Static Keyword - Cheat Sheet
// 1. static belongs to the class, not the object.
// class Student {
//     static int count;
// }
// ✅ One copy belongs to the class.

// 2. Only one copy of a static variable exists.
// Student s1 = new Student();
// Student s2 = new Student();
// Both s1 and s2 share the same static variable.

// 3. Static members are created when the class is loaded.
// Before any object is created.
// Loaded only once.

// 4. Access static members using the class name.
// ✅ Best practice:

// Student.count = 10;
// Student.display();
// Although this works:
// s1.count = 10;
// It is not recommended because it looks like count belongs to the object, but it actually belongs to the class.

// 5. Static methods can be called without creating an object.
// class Student {
//     static void display() {
//         System.out.println("Hello");
//     }
// }
// Student.display();

// 6. Static methods cannot directly access non-static members.
// ❌ Wrong
// class Student {
//     int age = 20;
//     static void show() {
//         System.out.println(age);
//     }

// }

// Reason:
// A static method has no object, while age belongs to an object.

// 7. Static methods can directly access static members.
// class Student {
//     static int count = 100;
//     static void show() {
//         System.out.println(count);
//     }
// }
// ✅ Allowed.

// 8. Non-static methods can access both static and non-static members.
// class Student {
//     static int count = 10;
//     int age = 20;
//     void display() {
//         System.out.println(count);
//         System.out.println(age);
//     }
// }

// 9. main() is static.
// public static void main(String[] args)
// Reason:
// The JVM starts the program without creating an object, so it needs main() to be static.

// 10. Static block executes only once.
// static {
//     System.out.println("Runs once");
// }
// Output
// Runs once
// Even if you create many objects, the static block runs only once.

// 11. Static variables save memory.
// Without static:
// Student1 → college
// Student2 → college
// Student3 → college
// Three copies.
// With static:
// Student Class
// college
// ↑
// All objects share it.
// Only one copy.

// 12. Static methods cannot use this or super.
// ❌
// static void show() {
//     System.out.println(this.age);
// }
// Reason:
// this refers to the current object, and a static method has no current object.

// 13. Static nested classes are allowed.
// class Outer {
//     static class Inner {
//     }
// }

// 13:Static method can be inherit but not the override 
// concept:
// Eg: if you crete two class and perform overriding make two function which is static its always print the second one 
// 2: Parent p = new Child();
// # ans should be child fun but static always print the parent fun ( not override the method)
// Easy Explain:  

// Memory Trick
// Think of a college:
// College Name  → Same for everyone → static

// Student Name  → Different for everyone → non-static

// Student Age   → Different for everyone → non-static
// Most Asked Interview Questions

// static final double PI = 3.14159;
// Quick Revision (Remember These 10 Points)
// ✅ static belongs to the class, not the object.
// ✅ Only one copy of a static variable exists.
// ✅ Static members are shared by all objects.
// ✅ Access static members using the class name.
// ✅ Static methods don't need an object.
// ❌ Static methods cannot directly access non-static members.
// ✅ Non-static methods can access both static and non-static members.
// ✅ main() is static because the JVM calls it without creating an object.
// ✅ A static block runs only once when the class is loaded.
// ❌ this and super cannot be used inside a static method.

import java.util.*;

public class OOP_2 {
    public static void main(String[] args) {
        // Student stu1 = new Student(1, "Tejas");
        // Student stu2 = new Student(2, "Sarthak");
        // System.out.println(Student.college);

        /***************************************** */
        // Singleton instance
        Singleton obj1 = Singleton.getInstance();
        Singleton obj2 = Singleton.getInstance();

    }

}

class Student {
    int roll;
    String name;
    // static String college = "ZCOER"; // ( college is common to every one ) or (
    // Population common to every hunman)
    // or
    static String college;
    static {
        college = "ZCOER";
    }

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }
}

/*********************************************************** */
// Singleton class : Only one obj can be created for class
// ✔ Only one object is created.
// ✔ Constructor is private.
// ✔ Object is stored in a private static variable.
// ✔ Access is provided through a public static getInstance() method.
// ✔ Used for shared resources like database connections, loggers, caches, and
// configuration managers.
// ✔ obj1 == obj2 is true because both references point to the same object.
// ✔ Basic lazy Singleton is not thread-safe without additional synchronization

class Singleton { // main class cant be static
    private static Singleton instance;

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }

}

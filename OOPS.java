// Class and Objects 

// 🔹 Class (OOPs – Interview Definition)

// A class is a blueprint or template used to create objects.
// It defines the properties (data members) and behaviors (member functions/methods) that an object will have.

// 👉 In short:
// Class = Design / Blueprint
// Example (verbal):
// “A class defines what an object is and what it can do.”

// 🔹 Object (OOPs – Interview Definition)

// An object is a real-world entity and an instance of a class.
// It represents the actual implementation of the class and can use the class’s properties and methods.

// 👉 In short:
// Object = Real thing created from class
// Example (verbal):
// “An object is a specific instance of a class that occupies memory.”

/************************************************************************************ */

public class OOPS {
    public static void main(String args[]) {
        // Student s = new Student(); // Create the s obj for class Student
        // s.setName("Tejas"); // When you try to access functoin and their properties
        // // use ( . ) operator
        // System.out.println(s.n);
        // System.out.print(s.a = 21); // We can direct access the function properties

        /**************** Access Specifier *************************** */

        // Bank b = new Bank();
        // // // System.out.println(b.password="234"); // Not accessible because of
        // private

        // // // USE of get method
        // b.setUserName("Tejas"); // Set the value to the user
        // System.out.println(b.getUserName()); // access the value with the help of get
        // // method
        // b.setPassWord("Tejas@5501");
        // System.out.println(b.getPassWord());

        /******************* Constructor *************************** */

        // Students stu = new Students("Tejas", 65, 85);
        // System.out.print(stu.name + " " + stu.roll + " " + stu.persentage);

        /******************* Inheritance *************************** */
        // Single Inheritance ( Access property from)
        // Fish f = new Fish();
        // f.swim();
        // f.eat();

        // 2:Multi level
        // Son s = new Son();
        // s.grand();

        /************************** Polymorphisms******************* */

        // Dog d = new Dog();
        // d.eat();
        // Animal a = new Animal();
        // a.eat();

        /***************************** Interference ***************** */

        // King k = new King();
        // k.move();

        /************** Static************************ */
        // XYZ x = new XYZ();
        // System.out.print(x.college);

    }
}

class Student {
    String n;
    int a;
    int per;

    void setName(String name) {
        n = name;

    }

    void setAge(int age) {
        a = age;
    }

    void setPer(int percentage) {
        per = percentage;
    }

}

/**************************************************************************** */

// 🔐 Access Specifiers in Java

// Access specifiers (access modifiers) define the visibility or scope of
// classes, variables, methods, and constructors in Java.
// They control where a member can be accessed from.

// ✅ Types of Access Specifiers in Java
// Java has 4 access specifiers:
// | Access Specifier | Within Class | Same Package | Subclass (Other Package) |
// Other Package |
// | ------------------------ | ------------ | ------------ |
// ------------------------ | ------------- |
// | **private** | ✔ | ❌ | ❌ | ❌ |
// | **default** (no keyword) | ✔ | ✔ | ❌ | ❌ |
// | **protected** | ✔ | ✔ | ✔ | ❌ |
// | **public** | ✔ | ✔ | ✔ | ✔ |

/*************************************************************** */
// Seeters And Geeters
// Set : to modify or send the value
// get : to return the value ( use when Access specifier is a private and we
// want the value of privata data )
// this : this keyword refers to the current object

/*********************************************************************************** */

// Eccapsulation : Encapsulation is the process of wrapping data (variables) and
// methods (functions) into a single unit.Its also implement data hiding

// 🔹 Why Encapsulation is Used
// 1:Data hiding
// 2:Security
// 3:Controlled access to data
// 4:Improves maintainability

class Bank {
    private String userName;
    private String passWord;

    void setUserName(String n) {
        userName = n;
    }

    void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    String getUserName() {
        return userName;
    }

    String getPassWord() {
        return this.passWord;
    }

}

/*******************************
 * Constructor ***************************************************
 */

// Constructor : A constructor is a special method in Java that is called
// automatically when an object of a class is created.

// 🔹 Key Features of Constructor
// 1:Name is same as class name
// 2:No return type (not even void)
// 3:Called automatically during object creation
// 4:Used to initialize variables

// There are 3 Types of constructor
// 1: parametrized
// 2: non parametrized
// 3: copy Constructor

class Students {
    String name;
    int roll;
    int persentage;

    Students(String name, int roll, int persentage) { // Parametrized constructor
        this.name = name;
        this.roll = roll;
        this.persentage = persentage;
    }

    Students() { // Non Parametrized
        System.out.println("Constructor is called .....");
    }
}

/*************************************************************
 * Inheritance
 *********************************************/
// 1: Single Inheritance

class Animal {
    String Name;

    void eat() {
        System.out.print("eats");
    }

    void color() {
        System.out.print("Color");
    }
}

class Fish extends Animal {
    int fins;

    void swim() {
        System.out.println("Fish is swim in the water ");
    }

}

/************************************************** */
// 2 : Multi level Inheritance ( son can access properties from GrandFather )

class GrandFather {
    void grand() {
        System.out.print("Grand Father");
    }
}

class Father extends GrandFather {
    void father() {
        System.out.print("Father ");
    }
}

class Son extends Father {
    void son() {
        System.out.print("Son ");
    }
}
/************************************************************** */

// 3: Hierarchial Inheritance ( Son1 and Son2 and access property from Parents
// Class)

// 4: Hybrid Inheritance ( combination of all inheritance )

// 5: multiple Inheritance ( one class can access property from two anouther
// class )
// Note : class C can access property from A & B
// Note : in Java multiple inheritance is not done with class done with
// interfaces

/*************************************************
 * Poly_Morphisms*********************************
 */
// poly=many and Morph = forms

// There are
// Two Types:

// 1:Compile Time Polymorphisms
// #method Overloading ( Multiple Function with same name but diff parameter)

// 2: Run time polymorphisms
// # method Overriding ( Two class is create Class A & Class B and class B
// extents Class A in both class hace save same function name )
// Note: When we create the object for class and call the function we get the
// output of that class which we create a object

// class Animal {
// void eat() {
// System.out.println("Animal Eat");
// }
// }

// class Dog {
// void eat() {
// System.out.println("Dog Eat");
// }

// }

// /*******************************************************************************************************
// */

// // Abstraction ( Hiding the unnesasary detail & Show only important parts of
// the
// // user )

// // Note :
// // 1: first write abstract keyword in front of class
// // 2: if we create a abstract function then in anouther inherit class create
// // again same function print something
// // 3: we cant create a object of abstract class ( like Ani a = new Ani())
// // 4 : Can have Constructor ( if we create a non_parametrized constructor in
// all
// // class if we call last base class then constructor is called from parents
// to
// // last base )
// abstract class Ani {
// void eat() {
// System.out.print("Animal eat ");
// }

// abstract void leg();

// }

// class Cat extends Ani {
// void leg() {
// System.out.println("Cat have 2 leg ");
// }
// }

// /************************************** Interferance***********************
// */

// // Interference :Interference is blue print of class

// // what is a need of Interference
// // 1: Multiple Inheritance
// // 2: Total Abstraction ( 100% abstraction)

// // interface Chess // interface is keywork is just like a class
// // {
// // void move(); // this is public , abstract ,static
// // }

// // class Pawn implements Chess {
// // public void move() {
// // System.out.print("front and diagona");
// // }
// // }

// // class King implements Chess {
// // public void move() {
// // System.out.print("front ,back,left,right and diagona");
// // }
// // }

// // /++++++++++++++++++++++++++++++++++++++

// // multiple inheritance ( two parent class and child class access the
// property
// // from both )

// interface Fatherr {
// void body();

// }

// interface Mother {
// void beauty();
// }

// class abc implements Fatherr, Mother {

// }

// /*********************************************************************** */
// Static keyword : The static keyword in Java is used to share a variable or
// method among all objects of a class.
// 📌 Why static is used?

// Memory is allocated only once
// Belongs to the class, not to objects

class ABC {
    String name;
    static String college = "Zeal";
}

class XYZ extends ABC {
    int Roll;
    String college;

}

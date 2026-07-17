// public class OOP_3 {
//     public static void main(String[] args) {
//         // Box b1 = new Box();
//         // System.out.println(b1.l + " " + b1.w + " " + b1.h);

//         // Weight w1 = new Weight(1, 2, 3, 4);
//         // System.out.println(w1.l + " " + w1.w + " " + w1.h + " " + w1.weight);

//         /*************************************************************** */
//         // Concept :
//         // Box b2 = new Weight(5, 6, 7, 8);
//         // System.out.println(b2.w);
//         // Note:you cant access the Weight

//         // Weight w1 =new Box(5,6,7); // output :error
//         // w1:reference
//         // new Box: Object in heap memory
//         /***************************************************************** */
//         // # super
//         Weight w5 = new Weight(1, 2, 3, 4); // output : 50
//         System.out.println(w5.weight); // output: 4
/******************************************************************************* */

//     }
// }

// class Box {
//     double l;
//     double w;
//     double h;

//     double weight = 50; // Just use for super class

//     Box() {
//         this.l = -1;
//         this.w = -1;
//         this.h = -1;
//     }

//     Box(double l, double w, double h) {
//         this.l = l;
//         this.w = w;
//         this.h = h;
//     }

//     void print() {
//         System.out.println("This is print");
//     }
// }

// class Weight extends Box {
//     double weight;

//     Weight() {
//         this.weight = -1;
//     }

//     Weight(double l, double w, double h, double weight) {
//         super(l, w, h); // call the Box cnotructor ( no need to do like this.l , this.w ,this.h)
//         System.out.println(super.weight);
//         this.weight = weight;
//         // super(l,w,h); // error bez super dont know what Weight class contain (its
//         // should be above the this.weight = weight)
//     }

// }

// /***************************************************************** */
// // super Keyword:Used to refer to the parent class.

// // Call Parent Constructor
// // super();

// // Access Parent Variable
// // super.name;

// // Call Parent Method
// // super.display();

// // Eg: pearent class have vaiable a=name and child class have vraible a=20 but
// // we want parent class a then use super class to access the parent variable
// // Syntax: super.a

// // super refers to the immediate parent class.
// // ✔ super() → Calls the parent constructor (constructor only, first statement).
// // ✔ super.variable → Accesses the parent's variable.
// // ✔ super.method() → Calls the parent's method.
// // ✔ super() cannot be used outside a constructor.
// // ✔ super.variable and super.method() can be used in instance methods.
// // ✔ System.out.println() cannot be written directly inside a class body; it
// // must be inside a method,

/***************************************************************************** */
/******************************************************************************* */
/***************************************************************************** */

import java.util.*;

class OOP_3 {
    public static void main(String[] args) {
        // System.out.println();
        // System.out.println("Single Inheritance ");
        // Child ch = new Child();
        // ch.C_print(); // This is parent class
        // // This is a chield class
        // ch.P_print(); // Output: This is parent class

        /********************************************** */
        // Multiple Inheritance
        System.out.println();
        System.out.println("Multilevel Inheritance ");
        C obj = new C();
    }
}

// Single Inheritance

class Parent {
    void P_print() {
        System.out.println("This is parent class");
    }
}

class Child extends Parent {
    void C_print() {
        super.P_print();

        System.out.println("This is a chield class");
    }
}

/***************************************** */
// # Multilevel Inheritance

// super always refers to the immediate (direct) parent class, not the topmost
// parent.

// Let's understand it with multilevel inheritance.

class A {
    A() {
        System.out.println("Constructor A");
    }
}

class B extends A {
    B() {
        // super(); // Calls A's constructor
        System.out.println("Constructor B");
    }
}

class C extends B {
    C() {
        super(); // Calls B's constructor (NOT A directly)
        System.out.println("Constructor C");
    }
}

// Flow
// new C()
// ↓
// C() starts
// ↓
// super() → B()
// ↓
// super() → A()
// ↓
// Constructor A
// ↓
// Constructor B
// ↓
// Constructor C
// Output
// Constructor A
// Constructor B
// Constructor C
// Important Points
// super() calls only the immediate parent's constructor.
// If that parent also has super(), it calls its immediate parent.
// This continues until the topmost parent class is reached.
// Constructors are executed from top to bottom:
// Parent → Child

/******************************************************************* */
// Multiple Inheritance

// ❌ Core Problem: Diamond Problem
// Example of multiple inheritance
// class A {
// void show() {
// System.out.println("Class A");
// }
// }

// class B {
// void show() {
// System.out.println("Class B");
// }
// }

// // ❌ Java does NOT allow this
// class C extends A, B {
// }
// 🧠 What is the conflict?

// If Java allowed this:

// C obj = new C();
// obj.show();

// Now confusion:
// Should it call A.show()?
// Or B.show()?

// 👉 This is called the Diamond Problem

// A
// / \
// B C
// \ /
// D

// At D, both B and C have show() → conflict.

// ❌ Second Problem: Ambiguity in State (Variables)
// class A {
// int x = 10;
// }

// class B {
// int x = 20;
// }

// // If allowed:
// class C extends A, B {
// }

// Now:

// C obj = new C();
// System.out.println(obj.x);

// 👉 Which x?

// A’s x?
// B’s x?
// This is confusing for compiler + runtime.

// ❌ Third Problem: Constructor Confusion
// class A {
// A() { System.out.println("A"); }
// }

// class B {
// B() { System.out.println("B"); }
// }

// If multiple inheritance was allowed:

// class C extends A, B {
// }

// Now constructor order becomes unclear:

// A first?
// B first?
// Both?

// 👉 This breaks clean object initialization rules.

// ❌ Final Reason (Simple)

// Java avoids multiple inheritance because:

// ❌ Ambiguity in method calls
// ❌ Confusion in variables
// ❌ Constructor complexity
// ❌ Hard to maintain and debug
// ❌ Increases runtime confusion
// ✅ Java Solution: Interfaces

// Java solves this using interfaces, because interfaces do NOT carry
// implementation (or now default methods are controlled).

// interface A {
// void show();
// }

// interface B {
// void show();
// }

// class C implements A, B {

// public void show() {
// System.out.println("Resolved in C");
// }
// }

// 👉 No ambiguity because C must override show()

// ⚠️ Important Interview Line

// Java does not support multiple inheritance with classes to avoid the Diamond
// Problem and ambiguity in method resolution. Instead, it supports multiple
// inheritance through interfaces.

/*********************************************************** */
// # Hierarchical Inheritance in Java
// Definition: Hierarchical inheritance means multiple child classes inherit
// from the same parent class.

// One parent ➝ Many children

// Diagram
// Animal
// / | \
// Dog Cat Lion

// Animal is the parent (superclass).
// Dog, Cat, and Lion are child classes (subclasses).

// Example
// class Animal {
// void eat() {
// System.out.println("Animal is eating");
// }
// }

// class Dog extends Animal {
// void bark() {
// System.out.println("Dog is barking");
// }
// }

// class Cat extends Animal {
// void meow() {
// System.out.println("Cat is meowing");
// }
// }

// public class Main {
// public static void main(String[] args) {
// Dog d = new Dog();
// d.eat(); // Inherited
// d.bark(); // Own method

// System.out.println();

// Cat c = new Cat();
// c.eat(); // Inherited
// c.meow(); // Own method
// }
// }
// Output
// Animal is eating
// Dog is barking

// Animal is eating
// Cat is meowing
// Memory Representation
// Animal
// │
// ----------------
// │ │
// Dog Cat
// Both Dog and Cat inherit the eat() method.
// Each child also has its own specific methods.

/******************************************************** */
// # Hybrid Inheritance
// Def: Combination of the single and multiple inheritance (not in java bez of
// multiple inheritance )
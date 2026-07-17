// 1. Abstract Class

// An abstract class is a class that cannot be instantiated (you cannot create
// its object directly). It is meant to be inherited by subclasses.

// Syntax
// abstract class Animal {

// }
// ❌ Not allowed:
// Animal a = new Animal(); // Error

// ✅ Allowed:
// class Dog extends Animal {

// }
// Dog d = new Dog();

// 2. Abstract Method
// An abstract method is a method that has only a declaration and no
// implementation.
// Syntax
// abstract class Animal {

// abstract void sound();
// }

// Notice:
// No method body { }
// Ends with a semicolon ;

// 3. Implementing Abstract Methods
// A subclass must override all abstract methods unless the subclass is also
// abstract.
// abstract class Animal {
// abstract void sound();
// }

// class Dog extends Animal {
// @Override
// void sound() {
// System.out.println("Bark");
// }
// }

// Complete Example:
// abstract class Animal {
// abstract void sound();

// void eat() {
// System.out.println("Animal is eating");
// }
// }

// class Dog extends Animal {

// @Override
// void sound() {
// System.out.println("Dog barks");
// }
// }

// public class Main {

// public static void main(String[] args) {

// Dog d = new Dog();

// d.sound();
// d.eat();
// }
// }

// Output:
// Dog barks
// Animal is eating

// Can an Abstract Class Have Normal Methods?
// ✅ Yes.
// abstract class Animal {

// void eat() {
// System.out.println("Eating");
// }
// }

// Can an Abstract Class Have Constructors?
// ✅ Yes.
// abstract class Animal {
// Animal() {
// System.out.println("Constructor");
// }
// }
// The constructor is called when a subclass object is created.

// Can an Abstract Class Have Variables?
// ✅ Yes.
// abstract class Animal {
// int age = 5;
// }

// Can an Abstract Class Have Static Methods?
// ✅ Yes.
// abstract class Animal {
// static void display() {
// System.out.println("Static Method");
// }
// }

// Can an Abstract Class Have Final Methods?
// ✅ Yes.
// abstract class Animal {

// final void run() {

// }
// }

// When Should You Use an Abstract Class?

// 1. When multiple classes share common code (Most Common)
// Suppose you are creating a game.
// Every character can:

// Move
// Eat
// Sleep

// But every character attacks differently.

// abstract class Character {
// void move() {
// System.out.println("Moving");
// }

// void eat() {
// System.out.println("Eating");
// }

// abstract void attack();
// }
// class Warrior extends Character {

// @Override
// void attack() {
// System.out.println("Sword Attack");
// }
// }

// class Archer extends Character {
// @Override
// void attack() {
// System.out.println("Arrow Attack");
// }
// }

// Why abstract?

// Common code (move(), eat()) is written once.
// Each subclass provides its own attack().

// 2. When the parent class should never have an object
// Example:
// abstract class Animal {

// }

// Creating this makes no sense:
// Animal a = new Animal(); // ❌

// Because "Animal" is too general.

// Instead:

// Dog d = new Dog();
// Cat c = new Cat();

// 3. When you want to force child classes to implement a method
// abstract class Vehicle {
// abstract void start();
// }

// Every vehicle starts differently.

// class Car extends Vehicle {

// @Override
// void start() {
// System.out.println("Car starts with key");
// }
// }

// class Bike extends Vehicle {

// @Override
// void start() {
// System.out.println("Bike starts with self-start");
// }
// }

// The compiler forces every subclass to implement start().

// public class OOP_6 {
// public static void main(String[] args) {
// Omkar obj = new Omkar();
// }
// }

// abstract class Person {
// void eat() {
// System.out.println("Eat");
// }

// void sleep() {
// System.out.println("Sleep");
// }

// abstract void work();
// }

// class Tejas extends Person {
// void work() {
// System.out.println("Student");
// }
// }

// class Omkar extends Person {
// void work() {
// System.out.println("Job");
// }
// }

/*************************************************************** */
// Interface in Java – Key Points

// An interface is a blueprint that defines what a class must do, but not how it
// does it. It is mainly used to achieve 100% abstraction (for behavior),
// multiple inheritance, and loose coupling.

// Syntax
// interface Animal {
// void sound();
// }

// class Dog implements Animal {

// @Override
// public void sound() {
// System.out.println("Bark");
// }
// }

// Key Points (Interview & Exams)

// 1. Interface is declared using interface
// interface Vehicle {
// }

// 2. A class uses implements, not extends
// class Car implements Vehicle {
// }

// 3. Cannot Create an Object of an Interface
// ❌ Not allowed:
// Vehicle v = new Vehicle(); // Error
// ✅ Allowed:
// Vehicle v = new Car();

// 4. Methods are public abstract by Default
// interface Animal {
// void sound();
// }
// Internally, Java treats it as:
// public abstract void sound();

// 5. Variables are public static final by Default
// interface Demo {
// int x = 10;
// }
// Internally:
// public static final int x = 10;
// So:
// public
// static
// final (constant)
// ❌ You cannot change it.
// Demo.x = 20; // Error

// 6. A Class Must Implement All Methods
// interface Animal {
// void sound();
// }
// class Dog implements Animal {

// @Override
// public void sound() {
// System.out.println("Bark");
// }
// }
// If it doesn't, the class must also be declared abstract.

// 7. Supports Multiple Inheritance
// interface A {
// void show();
// }

// interface B {
// void display();
// }

// class C implements A, B {

// public void show() {
// System.out.println("Show");
// }

// public void display() {
// System.out.println("Display");
// }
// }
// This is one of the biggest advantages of interfaces.

// 8. Interface Can Extend Another Interface
// interface A {
// void show();
// }

// interface B extends A {
// void display();
// }
// Notice:
// Interface → Interface = extends
// Class → Interface = implements

// 9. Java 8 Features
// Interfaces can also have:
// default methods
// static methods
// interface Demo {
// default void show() {
// System.out.println("Default");
// }

// static void display() {
// System.out.println("Static");
// }
// }

// 10. Java 9 Feature
// Interfaces can have private methods (used internally by default and static
// methods).
// interface Demo {
// private void helper() {
// }
// }
// Interface vs Abstract Class
// Interface Abstract Class
// Uses interface Uses abstract class
// Class uses implements Class uses extends
// Supports multiple inheritance Does not support multiple class inheritance
// No constructors Can have constructors
// Variables are public static final Can have normal instance variables
// Methods are abstract by default (plus default/static/private) Can have
// abstract and concrete methods

/* +++++++++++++++++++++++++++++++++++++++++++++++ */
// Yes, you can, but it depends on which type of method you're creating in the
// interface.

// 1. default Method ✅ (Can print)
// interface Animal {

// default void print() {
// System.out.println("Hello");
// }
// }

// class Dog implements Animal {

// }

// public class Main {
// public static void main(String[] args) {
// Dog d = new Dog();
// d.print();
// }
// }

// Output:
// Hello

// 2. static Method ✅ (Can print)
// interface Animal {
// static void print() {
// System.out.println("Hello");
// }
// }

// public class Main {
// public static void main(String[] args) {
// Animal.print();
// }
// }

// Output:

// Hello

// 3. private Method (Java 9+) ✅
// A private method can have a body, but it can only be called inside the
// interface.

// interface Animal {
// private void helper() {
// System.out.println("Helper");
// }

// default void show() {
// helper();
// }
// }

// 4. Abstract Method ❌ (Cannot print directly)
// interface Animal {
// void print(); // No body
// }

// This is equivalent to:
// public abstract void print();
// You cannot write:

// interface Animal {
// void print() {
// System.out.println("Hello");
// }
// }

// ❌ Compile-time error, because a normal interface method without default,
// static, or private is abstract and cannot have a body.

/******************************************************** */

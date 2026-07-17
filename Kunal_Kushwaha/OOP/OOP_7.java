// What are Generic Types in Java?

// Generic types allow you to write classes, interfaces, and methods that work
// with different data types while maintaining type safety.
// Instead of writing separate code for Integer, String, Double, etc., you write
// one generic version.

// Without Generics (Problem)

// ArrayList list = new ArrayList();

// list.add("Tejas");
// list.add(100); // Allowed

// String name = (String) list.get(1); // Runtime Error

// Problem:
// Any type of object can be added.
// You need explicit type casting.
// Errors occur at runtime.
// With Generics (Solution)

// ArrayList<String> list = new ArrayList<>();
// list.add("Tejas");
// // list.add(100); // Compile-time Error

// String name = list.get(0);
// System.out.println(name);

// Output
// Tejas

// Advantages
// Type safety
// No type casting
// Errors are caught at compile time
// Cleaner and more readable code
// Generic Class

// Instead of fixing the data type, use a type parameter.

// class Box<T> {
// T value;
// void setValue(T value) {
// this.value = value;
// }
// T getValue() {
// return value;
// }
// }

// Using the Generic Class

// public class Main {
// public static void main(String[] args) {

// Box<String> b1 = new Box<>();
// b1.setValue("Hello");
// System.out.println(b1.getValue());

// Box<Integer> b2 = new Box<>();
// b2.setValue(100);
// System.out.println(b2.getValue());
// }
// }

// Output
// Hello
// 100

// T is replaced by:

// String
// Integer
// Double
// Any object type
// Generic Method

// Methods can also be generic.

// class Demo {

// public <T> void print(T value) {
// System.out.println(value);
// }
// }

// Example
// public class Main {

// public static void main(String[] args) {

// Demo d = new Demo();

// d.print("Java");
// d.print(100);
// d.print(3.14);
// }
// }

// Output
// Java
// 100
// 3.14
// Multiple Generic Types

// class Pair<K, V> {
// K key;
// V value;
// Pair(K key, V value) {
// this.key = key;
// this.value = value;
// }

// void display() {
// System.out.println(key + " " + value);
// }
// }

// Example
// public class Main {

// public static void main(String[] args) {

// Pair<Integer, String> p =
// new Pair<>(1, "Tejas");

// p.display();
// }
// }

// Output
// 1 Tejas

// Generic Interface
// interface Printer<T> {
// void print(T value);
// }

// Implementation:

// class StringPrinter implements Printer<String> {

// public void print(String value) {
// System.out.println(value);
// }
// }

// Bounded Generic:
// Restrict the type to a specific class or its subclasses.

// class Calculator<T extends Number> {

// T value;

// Calculator(T value) {
// this.value = value;
// }

// void display() {
// System.out.println(value);
// }
// }

// Valid:
// Calculator<Integer> c1 = new Calculator<>(10);
// Calculator<Double> c2 = new Calculator<>(5.6);

// Invalid:

// Calculator<String> c3 = new Calculator<>("Hello"); // Error

// Because String does not extend Number.

// Why Use Generics?
// Without Generics:

// ArrayList list = new ArrayList();

// Can store anything:

// "Java"
// 100
// 5.5
// true

// This can cause runtime errors.
// With Generics:
// ArrayList<String> list = new ArrayList<>();

// Can store only:

// "Java"
// "Python"
// "C++"

// Trying to add an Integer results in a compile-time error.

// public class OOP_7 {
//     public static void main(String[] args) {
//         Student Tejas = new Student(1, 90.81f);
//         Student Sarthak = new Student(1, 80.81f);

//         System.out.println(Tejas.compareTo(Sarthak)); // output :10
//         // Note: If output is positive the first object is greater
//         // 2:IF output is smaller then second object is greater

//     }
// }

// class Student implements Comparable<Student> { // Compareable<Student> : only compare with Student object
//     float marks;
//     int roll;

//     Student(int roll, float marks) {
//         this.marks = marks;
//         this.roll = roll;
//     }

//     public int compareTo(Student o) { // Need to create this function
//         int diff = (int) (this.marks - o.marks); // need explicit type casting ( this fun return a integer value )
//         return diff;
//     }

// }

/************************************************************************ */
// Exception Handling
// Chatgpt link: https://chatgpt.com/c/6a449363-2a70-83e8-820f-45efb5169c9c

// import java.util.*;

// class OOP_7 {
// public static void main(String[] args) {
// int a = 5;
// int b = 0;
// try {
// Divide(a, b);

// } catch (Exception e) {
// System.out.println(e);
// } finally {
// System.out.println("This always print");
// }
// }

// public static int Divide(int a, int b) throws Exception {
// if (b == 0) {
// throw new Exception("Cant divide by zero");
// }
// return a / b;

// }
// }

class OOP_7 {
    public static void main(String[] args) {
        String a = null;

        try {
            System.out.println(a.length());
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("String is empty ");
        } catch (Exception e) {
            System.out.println("Something diff exception ");
        }

    }
}

class NavinException extends Exception {

}

/************************************************************* */
// Enum:https://chatgpt.com/c/6a449363-2a70-83e8-820f-45efb5169c9c?mweb_fallback=1
// class OOP_7 {
// public static void main(String[] args) {

// enum Week {
// Sunday, Monday, Tuesday, Wednesday, Thursday, Friday, Saturday;
// }

// Week week = Week.Sunday; // Data type should be enum name ( access just like
// package in . format (first
// // enum name then Which value want to access))
// System.out.println(week);
// System.out.println();

// for (Week week2 : Week.values()) {
// System.out.println(week2);
// }

// System.out.println(Week.Thursday.ordinal()); // position
// }
// }

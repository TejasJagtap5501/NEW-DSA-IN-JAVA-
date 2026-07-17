public class OOP_5 {
    public static void main(String[] args) {
        A obj1 = new A(1, "Tejas");
        System.out.println(obj1.name + " " + " " + obj1.arr);
        obj1.setNum(5);
        System.out.println(obj1.getNum());

    }

}

class A {
    private int num;
    String name;
    int arr[];

    void setNum(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    A(int num, String name) {
        this.num = num;
        this.name = name;
        this.arr = new int[num];
    }
}

/********************************************************** */
// Key Points of Object Class in Java

// The Object class is the root (parent) class of all classes in Java. Every
// class directly or indirectly inherits from it.

// 1. Root Class of Java
// Every class extends Object automatically if no other class is specified.
// class Student {
// }

// // Internally:
// class Student extends Object {
// }

// 2. Parent of Every Class
// Since every class inherits from Object, every object has access to its
// methods.
// Student s = new Student();
// s.toString();
// s.hashCode();
// s.equals(s);

// 3. Located in java.lang Package
// Object belongs to the java.lang package.
// It is imported automatically.

// 4. Common Methods of Object
// Method Purpose
// toString() Returns a string representation of the object.
// equals(Object obj) Compares two objects for equality.
// hashCode() Returns the hash code of an object.
// getClass() Returns the runtime class of the object.
// clone() Creates a copy of the object (if supported).
// finalize() Called before garbage collection (deprecated).
// wait() Causes the current thread to wait.
// notify() Wakes up one waiting thread.
// notifyAll() Wakes up all waiting threads.

// 5. Methods Can Be Overridden
// You can override methods like toString(), equals(), and hashCode().

// class Student {
// String name = "Tejas";

// @Override
// public String toString() {
// return name;
// }
// }

// 6. Object Reference Can Store Any Object
// Object obj = new String("Hello");

// System.out.println(obj);

// Since every class extends Object, an Object reference can point to any Java
// object.

// 7. Used in Polymorphism
// Object obj1 = new Integer(10);
// Object obj2 = new String("Java");
// Object obj3 = new Student();

// One reference type can hold objects of different classes.

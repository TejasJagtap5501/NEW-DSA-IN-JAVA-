// Notes: 
// Intro to oop :
// Q Teacher ask : Strore 5 Roll number of data 
// You: create integer array 
// Q:Strore Name , roll , Marks data 
// You: Create Three Types of array ( String , Integer , Float)

// NOte: Class and Object 
// a:Class name is start from capital letter
// b:You can create your own data type using class Eg: Student stu = new Student[5] (5 is the size of data )
// c:Class is a group of properties and function 

// Eg:1
// Q:Store all types data together 
// You: Cteate a class and make there array 
// Eg : 
// class Student 
// {
//     int[] Roll = new int[5];
//     String[] name =new String[5];
//     float[] marks=new float[5];
// }

// Eg_2: Car ( Car have fix templet which is follow by other car company like maruti , farari , audi etc )
// Car Properties : Engine , Price , Seat etc  
// Eg:a:Maruti : petrol Engine , 1L , 6 Seat               
// b:Farari: Diseal Engine , 3 Cr , 2 Seat 
// c : Audi : Electric Engine , 1.5 Cr ,4 Seat

// Note: Same template but can have different properties for each class 
// b: All these Maruti , Farari , Audi is an Object
// c:Class is a Blue Print of Object 
// d:Object is an Instense of a class 
// e:Use the template and create a instance is konw as Object
// f:
// Class = Logical Contruct ( just Template )
// Object = Physical Reality ( Use space in memory ) Eg  : Maruti , Farari , Audi

// g: Object have 3 essensial Property 
// 1:State of the object : Value from its data types 
// 2:Identity of the object : Where the value is store in the memory 
// i:Object are stroe in the heap memomory
// ii:Reference Variable store in the stack memory 
// 3:Beheaviour of the object 

// H: All the variable inside the object are instance vaiable 

// for access the data we create an boject 
import java.util.*;

public class OOP_1 {
    public static void main(String[] args) {

        // Notes: Basic Understanding

        Student stu1; // Declare it not create a object
        stu1 = new Student();
        // Note:
        // a:stu1 = Reference Variable
        // b:Reference variable is always in stack memory
        // c: what new does= Dynamically memory Allocated
        // d:You onely assain a value which is available in the class

        Student stu2 = new Student();
        // Remember:
        // Student stu2 = Compile Time (convert bit code machine code )
        // new Student() = Run Time ( The memory is allcated at when program is running
        // )

        // What is Student() ?
        // Question: you can assain a value to every instance variable (ans:no)
        // Ans:That why we use the constructor
        // Constructor:Its define what happen when object is created (allocated the
        // value to instance variable)

        /*********************************************** */
        // We create an array for class

        // Student[] stu = new Student[5];
        // System.out.println(Arrays.toString(stu)); // Output: [NULl
        // ,NUll,Null,Null,Null]
        /*************************************************** */
        // stu1.name = "Tejas";
        // stu1.marks = 95;
        // stu1.roll = 1;
        // System.out.println(stu1.roll);
        // System.out.println(stu1.name);
        // System.out.println(stu1.marks);

        /****************************************************** */
        stu1.changeName("Nikhil");
        stu1.greet();

        /************************************************** */
        // Student stu3 = new Student(3, "Shreyash", 80.8f);
        // System.out.println(stu3.roll);
        // System.out.println(stu3.name);
        // System.out.println(stu3.marks);

        /************************************************** */
        // Student ramdom = new Student();
        // System.out.println(ramdom.name); // output:Default name
        // System.out.println(ramdom.roll); // output:50

        /**************************************************** */
        // Point:if tow object is created ( Eg line )
        // 1: Student one =new Student();
        // 2: Student two = one;
        // Remember: one and two are in Stack but they point to same object in heap

        // Student one = new Student();
        // Student two = one;
        // one.name = "Somthing";
        // System.out.println(two.name); // Output : Something ( one and two have same
        // in heap memory )

        /****************************************************** */
        // Java allow only pass by value
        // mean :In pass by value, a copy of the variable is passed to the method.
        // Changes inside the method do not affect the original variable.

        // Eg:

        // swap(int a , int b)
        // {

        // }
        // int main method()
        // {
        // int a=10;
        // int b=20;
        // swap(a,b);
        // print(a,b ) // output : a=10 and b=20 (no swap )
        // }

        /************************************************ */
        // # final key work : if you write final the variable value cant be change
        // eg: final int num=2;
        // num=3 // error
        // Note:Always initialize while declare

        // Concept:
        // final Student stu = new Student();
        // stu.name = "new name " // name can cahnge
        // Question: final means not change the value but only for primitive data type
        // here data type is Student
        // Q:What is the use of final
        // you can store anouther object in the stu;
        // like: stu=other object

        A obj = new A("Tejas");
        System.out.println(obj.name);

        // When a non primitive is final you cant reassign it
        // obj = new A("New objet "); // error
    }
}

/************************************************************* */
/*************************************************************** */
/*************************************************************** */

class Student {
    int roll;
    String name;
    float marks;

    void greet() {
        System.out.println("My name is :" + name);
    }

    void changeName(String newName) {
        this.name = newName;
    }

    // Student() {
    // this.roll = 1; // This is belongs to object name
    // this.name = "Tejas";
    // this.marks = 98;
    // }

    // Eg:you can save multiple student data in main
    // Student s1 = new Student(65,"Tejas",8.54); here this = s1
    Student(int roll, String name, float marks) {
        // Note:if you remove this then its print null value of primitive
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    /************************************* */
    // You can call a constructor from other constructor
    // Eg : your default constructor have no value its empty constructor and you
    // want to call prametrized constructor
    // you can call with the help of this keyword

    Student() {
        this(50, "Default name", 100f);
    }
}

/***************************************************** */
// Final keyword

final class A {
    final int num = 10;
    String name;

    A(String name) {
        this.name = name;
        // this.num=num; // Error you cant change (pass in argument)
    }
}

import java.util.*;

public class Function {
    public static void Add(int a, int b) { // This is an parameter
        System.out.println(a + b);

    }

    /******************************************************************************************* */

    // Swap The value

    public static void Swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.print("a:" + a + "& b:" + b);
    }

    /********************************************************************************************* */

    // Factorial

    public static int Fact(int num) {
        // System.out.print("Enter Fact Value:");
        // Scanner sc = new Scanner(System.in);
        // n = sc.nextInt();
        int i = 1;
        int fact = 1;

        while (i <= num) {
            fact = fact * i;
            i++;
        }
        return fact;
    }

    /********************************************************************************************** */

    // Use formula n!/r!(n-1)!
    // Tip : If you want to use Function to assign value to the formula the use
    // return type insted of print the statemnet

    public static int Bio(int n, int r) {
        int fact_n = Fact(n);
        int fact_r = Fact(r);
        int fact_nmr = Fact(n - r);
        int result = fact_n / fact_r * fact_nmr;
        return result;
    }

    /******************************************************************************************** */
    // Function Name overloading

    public static void Addd(int a, int b) {
        System.out.println(a + b);
    }

    public static void Addd(float a, float b, float c) {
        System.out.println(a + b + c);
    }

    public static void Addd(float a, float b, double c, double d) {
        System.out.println(a + b + c + d);
    }

    /************************************************************************ */

    // parameter Over Loading

    public static int Mul(int a, int b) {
        return a * b;
    }

    public static float Mul(float a, float b) {
        return a * b;
    }

    public static double Mul(double a, double b) {
        return a * b;
    }

    /******************************************************* */

    // Check Num is prime or naot

    public static void Prime(int num) {
        boolean isPrime = true;
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                isPrime = false;
            }
        }
        if (isPrime == true) {
            System.out.println("Prime");
        } else {
            System.out.println("NOt Prime");
        }

    }

    /****************************************************************** */

    public static void ar(int ar[]) {
        ar[0] = 99;
    }
    // ar and num = Both have same value in arr but when ar is change both arr 1st
    // value is change

    /************************************************************************* */
    public static void num(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a:" + a + "b:" + b);

    }

    /************************************************************************ */
    // Variable Length Argument
    // Note: if you dont know how many value you are passing in the function
    // argument then we use variable argument
    public static void varArgs(int... v) {
        System.out.println(Arrays.toString(v)); // convert the value into the array
    }

    public static void varArgs(int a, int b, String... v) {
        System.out.print(Arrays.toString(v)); // convert the value into the array
    }

    /********************************************************************** */
    // ArmStrong Number

    public static void armStrong(int num) {
        int sum = 0;
        int original = num;
        while (num > 0) {
            int rem = num % 10;
            int cube = rem * rem * rem;
            sum += cube;
            num = num / 10;
        }

        System.out.println("Num:" + original);
        System.out.println("Sum:" + sum);
        if (original == sum)
            System.out.println("ArmStrong number ");
        else {
            System.out.println("Not armStrong ");
        }

    }

    public static void main(String args[]) {
        // Add(5, 4); // This is an argument or Actual Parameter
        // Swap(5, 3);
        // System.out.println(Bio(5, 2));
        // Addd(4, 3, 2);
        // System.out.println(Mul(5.3, 2.4));
        // Prime(6);
        // /+++++++++++++++++++++/

        // int num[] = { 1, 2, 3, 4, 5, 6 };
        // ar(num);
        // System.out.print(Arrays.toString(num)); // If we pass arr in the function and
        // we modify or change the value then
        // // arr also modify

        /********************************************* */
        // int a = 5;
        // int b = 4;
        // num(a, b);
        // System.out.println("a:" + a + "b:" + b);

        /********************************************** */
        // Variable Length argument
        // varArgs(1, 2, 3, 4, 5, 6, 7, 8);
        // varArgs(1, 2, "Tejas", "Nikhil", "Sarthak");
        /************************************************** */
        // Armstrong number
        armStrong(153);

    }
}
/*********************************************************************************************** */

// NOte:
// 1: Any thing is initialize outside the block can not be initialize the inside
// the block ( we can modify inside the block )
// 2: Any thing is initialise inside the block we can again initialize the
// ouside the block

/***************************************************************** */
// Shodowing Concept in Java

// public class Function {
// int a = 10;
// int b = 50;

// public static void main(String args[]) {
// System.out.print(a); // output: 10; ( use Global value )
// int a = 20;
// System.out.print(a); // Output:20 ( Value overlap and change the value)
// fun(); // output:10 ( function is outside the block so it take global value )
// int b; // This is declaring
// System.out.prinln(b); // Output : error(the b is not initialize )
// b = 50; // This is initialize
// }

// public static void fun() {
// System.out.print(a);
// }
// }
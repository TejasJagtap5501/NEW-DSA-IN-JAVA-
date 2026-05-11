package Math;

import java.util.*;

public class Math_for_DSA {

    public static boolean isPrime(int num) {
        for (int i = 2; i < num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void Prime_in_range(int num) {
        for (int i = 1; i <= num; i++) {
            System.out.println(i + ":" + isPrime(i));
        }
    }

    /********************************************************************** */
    // Question : Find the all prime number which is less then 40 ( or any given
    // number )
    // Time complexity is more
    public static void Prime_in_range2(int num) {
        for (int i = 2; i < num; i++) {
            if (isPrime(i) == true) {
                System.out.println(i);
            }
        }
    }

    /* ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // TC= N * ( log(log(N)))
    // Best approach
    // Logic:
    // 1 : take number from 2 to 40
    // 2: 2 is false and multiple of 2 make true ( here false=prime and true=not
    // prime)
    // 3:loop is from 2 to sqrt of number
    // 4: here number is 40 and square root is 6

    public static void Prime_in_range3(int num, boolean arr[]) {
        int square_root = (int) Math.sqrt(num); // Note datatype should be double ( we use type casting )
        for (int i = 2; i <= square_root; i++) {
            if (arr[i] == false) { // first 2 is false and remaning multiple of 2 is true( not prime)
                for (int j = i * 2; j < num; j += i) { // for loop for make anouthe false
                    arr[j] = true;
                }
            }
        }
        for (int i = 2; i < num; i++) { // if value is true we print the index
            if (arr[i] == false) {
                System.out.print(i + " ");
            }
        }
    }

    /******************************************************************* */
    // Question : Find the factor of a number
    // menas : the Num=20 find how many number from 1 to 20 can divide 20

    public static void Factor(int num) {
        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                System.out.print(i + " ");
            }
        }
    }

    /* ++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // We can find the factor in good way

    public static void Factor2(int num) {
        ArrayList<Integer> list = new ArrayList<>(); // if we dont crate array list then its add first value and last
                                                     // value then 2nd and last 2nd
        for (int i = 1; i <= Math.sqrt(num); i++) { // we go until the square root bez element are reated and TC
                                                    // increase like 1*20 = 20*1 or 2*10 =10*2
            if (num % i == 0) { // if we get the element which is divide the number we print the number and add
                                // the anouther element in the arraylist
                if (num / 2 == i) {
                    System.out.print(i + " ");
                } else {
                    System.out.print(i + " ");
                    list.add(num / i); // EX : 1 * 20 in this we print the 1 and add 20 in the array list ( for
                                       // sequence output)
                }
            }
        }
        for (int i = list.size() - 1; i >= 0; i--) { // The large element is add first so we print from last to first
            System.out.print(list.get(i) + " ");
        }

    }

    public static void main(String args[]) {
        // Prime_in_range(20);
        // Prime_in_range2(40);
        /********************************* */
        // int n = 40;
        // boolean arr[] = new boolean[n + 1];
        // Prime_in_range3(n, arr);
        /********************************** */
        Factor2(20);

    }

}

/************************************************************************** */
// Notes:

// 1:HCF=>

// EG :find HCF ( 4,18);
// 4:factor => 1,2,4
// 18:factor =>1,2,3,6,9,18
// So the Highest factor comman in both => 2

// //Create an array 
// int arr[]=new int[];
// int arr[]; ( initialization)
// arr=new int[] ( declaration)
// new = Use for create an object in the heap memory for arr size 

import java.util.*;

public class Array {

    public static void array(int arr[]) {
        for (int num : arr) {
            System.out.println(num + " ");
        }
    }

    public static void update(int arr[]) {

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] + 1;
            System.out.print(arr[i] + " ");
        }
    }

    /************************************************************************** */

    // Linear Search

    public static int Linear_Search(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; // value find print the index value
            }
        }
        return -1;

    }

    /********************************************************************** */

    // Find the largest number from the arr

    // Note:+Infinity:Intiger.MAX_VALUE ,
    // :-Infinity:Intiger.MIN_VALUE

    public static void Largest(int arr[]) {
        int large = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (large < arr[i]) {
                large = arr[i];
            }
        }
        System.out.print(large);
    }

    /********************************************************************** */

    // Find the smallest number from the array

    public static int Smallest(int arr[]) {
        int small = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (small > arr[i]) {
                small = arr[i];
            }
        }
        return small;

    }

    /************************************************************************** */

    // Binary search
    // Note: Value in the array must be in the asc or desc order

    public static int Binary(int arr[], int key) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (arr[mid] == key) {
                return mid;
            }
            if (arr[mid] < key) // value is present at Right Side
            {
                start = mid + 1;
            } else { // value at Left Side
                end = mid - 1;
            }

        }
        return -1;

    }

    /******************************************************************* */

    // Reverse an array

    public static void Reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.print("Reversed array:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    /**************************************************** */

    // Reverse arr by using for loop

    public static void loop(int arr[]) {
        for (int start = 0, end = arr.length - 1; start < end; start++, end--) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

    }

    /****************************************************** */

    // Print the pair of an array

    // Total number of pair= n(n-1)/2
    // Time complexity : O(n Square)

    public static void Pair(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                System.out.print("(" + arr[i] + "," + arr[j] + ")" + " ");
            }
            System.out.println();
        }
    }

    /****************************************************************** */

    // Print Sub arrays : Continious part of the array means no gaps between two
    // element
    // ex arr[]={1,2,3,4,5};
    // Sub arr; 1 , 12 , 123 , 1234 , 12345
    // etc for outher ;

    // NOte : Total number of element = n(n+1)/2

    public static void Sub_array(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                for (int k = start; k <= end; k++) {
                    System.out.print(arr[k] + " ");
                }
                System.out.println();
            }
            System.out.println();
        }

    }

    /***************************************************************** */

    // Print the max value in the Subarray

    public static void Sum_Sub_Array(int arr[]) {
        int curr_sum = 0;
        int Max = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                curr_sum = 0;
                for (int k = start; k <= end; k++) {
                    curr_sum += arr[k]; // add the value in the curr_sum
                }

                System.out.println(curr_sum + " ");
                if (Max < curr_sum) {
                    Max = curr_sum;
                }
            }
        }
        System.out.println("Max value in the subarray :" + Max);
    }

    /*************************************************************************** */
    // Trapped Rain Water (Under stand the how much water is store in between rod )
    // Time complexity ( O(n) )

    public static int Rain(int arr[]) {

        // Left max boundary
        int Left_Max[] = new int[arr.length]; // create new array
        Left_Max[0] = arr[0]; // Store same value to Left max as in arr (There is no rod present left side to
                              // compare )
        for (int i = 1; i < arr.length; i++) {
            Left_Max[i] = Math.max(arr[i], Left_Max[i - 1]); // compare the curr rod (arr )with the left_max value
                                                             // (first left value) and strore in the Left_Max
        }
        // Right max boundary
        int Right_Max[] = new int[arr.length];
        Right_Max[arr.length - 1] = arr[arr.length - 1]; // We are comp from last so Store last value in the Right_Max
                                                         // and
        for (int i = arr.length - 2; i >= 0; i--) {
            Right_Max[i] = Math.max(arr[i], Right_Max[i + 1]); // compare (Near first right one and soore in Right_Max )
        }

        int Trapped_Rain_Water = 0; // No water trap at first
        // Loop
        for (int i = 0; i < arr.length; i++) {

            // Water level=Min(Left_Max, Right_Max); // Water can be trap at min level of
            // rod
            int Water_Level = Math.min(Left_Max[i], Right_Max[i]);

            // Traped rain water = Min boundary - Rod height (we have to calculate the water
            // trap so cut the rod height)
            Trapped_Rain_Water += Water_Level - arr[i];

        }
        return Trapped_Rain_Water;

    }

    /******************************************* */
    public static void pri() {
        System.out.print(Arrays.toString(new int[] { 1, 2, 3, 4, 5 }));// toString which convert the array in to String
                                                                       // and print them
        // Arrays.toString is a method which is pre written by someone

    }

    /************************************************ */

    // Basics
    public static void base() {
        int a = 10;
        Integer b = new Integer(20); // Wrapper class declare
        System.out.println(a);
        System.out.println(b.toString()); // When we declare variale with Integer we can use various function like
                                          // toString

    }
    // Integer.parseInt() // String → int
    // Integer.valueOf() // String → Integer
    // Integer.compare() // comparison

    /*********************************************************** */

    // String Builder :
    // We print a to z value and we add it in empty string but for every add the new
    // object is create which is wasted of memory
    // Note : String builder is use for that so save watage of memory in SB we
    // change the original String

    // | Task | Code |
    // | ------------------ | ---------------------------- |
    // | print character | `System.out.println(c)` |
    // | print ASCII value | `System.out.println((int)c)` |
    // | convert int → char | `(char)num` |

    public static void A_to_Z() {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 26; i++) {
            char ch = (char) ('a' + i);
            b.append(ch + " ");
        }
        System.out.println(b.toString());
        b.deleteCharAt(0);
        System.out.println(b.toString());
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };

        // array(arr); // More efficient for loop for print the array
        /************************************************ */
        // int key = 4; // Pass by refrence
        // update(arr);
        /*************************************************** */

        // Linear Search

        // int index = Linear_Search(arr, key);
        // if (index == -1) {
        // System.out.println("Not found the key");
        // } else {
        // System.out.println("The key at index:" + index);
        // }

        /**************************************************** */

        // Find the largest element

        // Largest(arr);

        /**************************************************** */

        // Find the smallest element

        // System.out.println("The smallest value in the arr is:" + Smallest(arr));

        /************************************************************************************ */

        // Binary Search

        // System.out.println("The key value at index:" + Binary(arr, key));

        /*********************************************************************** */
        // Reverse of array

        // Reverse(arr);

        /************************************************************************ */
        // Pair of an array

        // Pair(arr);
        /************************************************************************** */

        // Sub_array(arr);

        /************************************************************************* */
        // Sum_Sub_Array(arr);

        /********************************************************************* */
        // Trap Rain Water

        // System.out.println(Rain(arr));

        /***************************************************************** */
        // pri();
        // base();
        // A_to_Z();

    }
}

/******************************************************************** */

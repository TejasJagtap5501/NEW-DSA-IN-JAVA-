package Rucursion;

public class Recursion_Array {

    // Q: Check the element is sorted or not
    // Normal code
    public static void sorted(int[] arr) {
        boolean isSorted = true;
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted == true) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not sorted");
        }
    }

    // /*+++++++++++++++++++++++++++++++++++++++++++++ */

    // With the help of recursion
    public static boolean Sorted_Rec(int arr[], int i) {

        if (i == arr.length - 1) {
            return true;
        }
        boolean res = arr[i] < arr[i + 1] && Sorted_Rec(arr, i + 1);
        return res;
    }

    /************************************************************** */
    public static int Linear(int arr[], int target, int index) {
        if (target == arr[index]) {
            return index;
        }
        return Linear(arr, target, index + 1);
    }

    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 12 };
        // sorted(arr);
        // System.out.print(Sorted_Rec(arr, 0));
        System.out.print(Linear(arr, 3, 0));
    }
}
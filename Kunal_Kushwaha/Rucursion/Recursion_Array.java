package Rucursion;

import java.util.ArrayList;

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

    /* ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // Q:Find all target which is present in the arr ( means find index of target
    // which is multiple time present )
    // Note: Use ArrayList for insert multiple items

    static ArrayList<Integer> list = new ArrayList<>();

    public static void AllSearch(int arr[], int target, int idx) {
        if (idx == arr.length) {
            return;
        }
        if (target == arr[idx]) {
            list.add(idx);
        }
        AllSearch(arr, target, idx + 1);
    }
    /* ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // Q:find all element idx inside the array but use array list inside the
    // function

    public static ArrayList<Integer> AllSearch2(int arr[], int target, int idx, ArrayList<Integer> list) {
        if (idx == arr.length) {
            return list;
        }

        if (target == arr[idx]) {
            list.add(idx);
        }
        return AllSearch2(arr, target, idx + 1, list); // return the last list from the last call to main (one ans
                                                       // travel from buttom to up)we go top to bottom
    }

    /************************************************************************** */
    // Q:Create the arraylist in the body not int paramiter and not outside

    // #Flow : for every function create a new list and if value is present add in
    // new list
    // Note:for every instance have different obj
    // 2:The folw go from top(main) to buttom ( root )
    // 3:if its go outside the length of array then pass the lis where it was call
    // 4:if value is present in list then list say hey add my ans in list for the
    // main ans thenits add
    // 5:until main its add every thing

    public static ArrayList<Integer> AllSearch3(int arr[], int target, int idx) {

        ArrayList<Integer> lis = new ArrayList<>();
        if (idx == arr.length) {
            return lis;
        }
        if (target == arr[idx]) {
            lis.add(idx);
        }
        ArrayList<Integer> buttomToUp = AllSearch3(arr, target, idx + 1);
        lis.addAll(buttomToUp);
        return lis;
    }

    /******************************************************************* */
    public static int BinarySearch(int arr[], int target, int start, int end) {
        if (start > end) {
            return -1;
        }
        int mid = start + (end - start) / 2;
        if (target == arr[mid]) {
            return mid;
        }

        if (target > mid) {
            return BinarySearch(arr, target, mid + 1, end);
        } else {
            return BinarySearch(arr, target, start, mid - 1);
        }
    }

    /* +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */
    // Q:Rotated binary Search for arr ( 5,6,7,8,9,1,2,3)

    public static int BRS(int arr[], int target, int start, int end) {

        if (start > end) {
            return -1;
        }

        int mid = start + (end - start) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        // Left half sorted
        if (arr[start] <= arr[mid]) {

            if (target >= arr[start] && target < arr[mid]) {
                return BRS(arr, target, start, mid - 1);
            } else {
                return BRS(arr, target, mid + 1, end);
            }
        }

        // Right half sorted
        if (target > arr[mid] && target <= arr[end]) {
            return BRS(arr, target, mid + 1, end);
        }

        return BRS(arr, target, start, mid - 1);
    }

    /*********************************************************************** */
    public static void main(String args[]) {
        int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8 };
        // sorted(arr);
        System.out.print(Sorted_Rec(arr, 0));

        // System.out.print(Linear(arr, 3, 0));

        // AllSearch(arr, 6, 0);
        // System.out.println(list);

        // System.out.println(AllSearch2(arr, 6, 0, new ArrayList<>()));
        // System.out.println(AllSearch3(arr, 6, 0));

        // System.out.println(BinarySearch(arr, 12, 0, arr.length - 1));
        int BFS[] = { 5, 6, 7, 8, 9, 1, 2, 3 };
        // System.out.println(BRS(BFS, 2, 0, BFS.length - 1));
    }
}
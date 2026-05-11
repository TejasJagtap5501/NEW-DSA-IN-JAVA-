import java.util.*;
import java.util.Arrays;
// public class Binary {

//     public static int Binary(int arr[], int key) {
//         int start = 0;
//         int end = arr.length - 1;

//         while (start <= end) {
//             // int mid = (start + end) / 2; // Interger have fix size in java there might be
//             // chance start+end cross the
//             // range

//             int mid = start + (end - start) / 2; // This is more better way
//             if (key == arr[mid]) {
//                 return mid;
//             }

//             if (key < arr[mid]) {
//                 end = mid - 1;
//             } else {
//                 start = mid + 1;
//             }
//         }
//         return -1;

//     }

//     public static void main(String args[]) {
//         int arr[] = { 1, 3, 5, 7, 9, 13, 16, 19, 20, 25, 30, 45 };
//         System.out.print(Binary(arr, 20));

//     }
// }

/********************************************************************************** */
/************************************************************************************ */
// Binary Search Problem
// Q : When binary Search algorithm is use in example
// 1: When array is sorted

/*********************************************************************************************** */
// Q1: Giver an arr like arr=[2,3,5,9,14,16,18] and target =15 ( Ans is 5 (
// element 16 ) it s greater than 16)
// print the index of target element or greater than target element

public class Binary {
    public static int greater(int arr[], int target) {
        int start = 0;
        int end = arr.length - 1;

        if (target > arr[arr.length - 1]) { // Target is greater than array
            return -1;
        }
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) {
                return mid;
            }

            if (arr[start] <= arr[end]) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return end; // if you return start then its a floor ( target value or less than target value
                    // index)
        // if you return end then its a ceiling ( target value or greater than target
        // value )
    }
    // Mistake:
    // 1:mid==target ( arr[mid]==target)
    // 2:arr[start]<arr[end] = arr[start]<=arr[end]

    /*********************************************************************************************************** */
    // Q3:744. Find Smallest Letter Greater Than Target

    // You are given an array of characters letters that is sorted in non-decreasing
    // order, and a character target. There are at least two different characters in
    // letters.
    // Return the smallest character in letters that is lexicographically greater
    // than target. If such a character does not exist, return the first character
    // in letters.

    // Example 1:
    // Input: letters = ["c","f","j"], target = "a"
    // Output: "c"
    // Explanation: The smallest character that is lexicographically greater than
    // 'a' in letters is 'c'.

    public static char nextGreatestLetter(char[] letters, char target) {
        int start = 0;
        int end = letters.length - 1;
        if (target > letters[end]) {
            return letters[0];
        }
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < letters[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        if (start == letters.length) {
            return 0;
        } else {
            return letters[start];
        }
    }

    /********************************************************************************* */
    // Q4: 33 : Find first and last number repeated number from arr
    // Given an array of integers nums sorted in non-decreasing order, find the
    // starting and ending position of a given target value.
    // If target is not found in the array, return [-1, -1].
    // You must write an algorithm with O(log n) runtime complexity.

    // Example 1:
    // Input: nums = [5,7,7,8,8,10], target = 8
    // Output: [3,4]

    // Example 2:
    // Input: nums = [5,7,7,8,8,10], target = 6
    // Output: [-1,-1]

    // Example 3:
    // Input: nums = [], target = 0
    // Output: [-1,-1]

    public static int[] searchRange(int nums[], int target) {
        int ans[] = { -1, -1 };
        int start = search(nums, target, true);
        int end = search(nums, target, false);
        ans[0] = start;
        ans[1] = end;
        return ans;
    }

    public static int search(int nums[], int target, boolean indexValue) {
        int ans = -1;
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < nums[mid]) {
                end = mid - 1;
            } else if (target > nums[mid]) {
                start = mid + 1;
            } else {
                ans = mid;
                if (indexValue) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }
        }
        return ans;

    }

    /*********************************************************************************** */

    // Q:If we have infinite array then how wo applay binary Search
    // approach:
    // 1:Assign start and end
    // 2:if the key is present then
    public static int infi(int infinite[], int key) {
        int start = 0;
        int end = start + 1;

        while (key > infinite[end]) {
            start = end + 1;
            end = end + (end - start + 1 * 2); // end-start/2 which find the size of the array and we multiply by 2 for
                                               // find the next block size
        }
        return Binary(infinite, key, start, end);
    }

    public static int Binary(int infinite[], int key, int start, int end) {
        while (start <= end) {
            // int mid = (start + end) / 2; // Interger have fix size in java there might be
            // chance start+end cross the
            // range

            int mid = start + (end - start) / 2; // This is more better way
            if (key == infinite[mid]) {
                return mid;
            }

            if (key < infinite[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return -1;

    }

    /****************************************************************************************** */
    // Q: Give a mountain array ( first increase then decrease ) find the largest
    // middle value
    // EX: arr=[1,2,3,5,6,4,3,2] no repeated value
    // ans = 6

    public static int Mountain(int mount[]) {
        int start = 0;
        int end = mount.length;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (mount[mid] > mount[mid + 1] && mount[mid] > mount[mid - 1]) {
                return mount[mid];
            } else if (mount[mid] > mount[mid + 1]) {
                end = end - 1;
            } else {
                start = start + 1;
            }

        }
        return -1;
    }

    /************************************************************************************* */
    // 852. Peak Index in a Mountain Array
    // Companies
    // You are given an integer mountain array arr of length n where the values
    // increase to a peak element and then decrease.
    // Return the index of the peak element. Your task is to solve it in O(log(n))
    // time complexity

    // Approach:
    // 1:Assign start and end
    // 2:find the mid value
    // 3:Check the mid vale is asc or desc
    // a:Assending =peak index is present above the mid ( start=mid+1 bez we know
    // that mid is not a peak so it can not be ans )
    // b:Descending= end = mid ( peak index is presend below the mid ( left side )
    // not assign end=mid-1 may be mid can be ans )
    // 4: in last when start , end and mid all this are at same index so this is the
    // ans ( in last return start or end both are same )

    public static int peakIndexInMountainArray(int[] arr, int key) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        int left = Binary(arr, key, 0, end, true);
        int right = Binary(arr, key, start + 1, arr.length - 1, false);

        if (left != -1) {
            return left;
        } else {
            return right;
        }

    }

    public static int Binary(int arr[], int key, int start, int end, boolean istrue) {
        while (start <= end) {
            int mid = start + (end - start) / 2; // This is more better way
            if (key == arr[mid]) {
                return mid;
            }

            if (istrue) {
                if (key < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (key < arr[mid]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return -1;

    }

    /**************************************************************************** */
    // 410.
    // Given an integer array nums and an integer k, split nums into k non-empty
    // subarrays such that the largest sum of any subarray is minimized.
    // Return the minimized largest sum of the split.
    // A subarray is a contiguous part of the array.

    public static int splitArray(int nums[], int k) {
        int start = 0;
        int end = 0;
        for (int num : nums) { // Find the value for if k=0 =>addition of all array
            start = Math.max(start, num); // if k=5 =>max value in the array
            end += num;
        }

        while (start < end) { // Binaray search
            int mid = start + (end - start) / 2;

            int sum = 0; // Find the sum of array but initially zero
            int pieces = 1; // number of pieses in the array
            for (int num : nums) { // array loop
                if (sum + num > mid) { // we find start and end then find mid and if sum of continous number is greater
                                       // than mid we create new array
                    sum = num; // new array sum is the number
                    pieces++; // pieces increase if sum is greater than mid
                } else {
                    sum += num; // sum is not greater than mid add the value into the array and calculate sum
                }
            }

            if (pieces <= k) { // if find minumul value than mid
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start; // or end both have same value
    }

    /**************************************************************************** */
    // Q: Given a mountain array print the target element

    public static void main(String args[]) {
        // int arr[] = { 2, 3, 5, 9, 14, 16, 18 };
        // System.out.print(greater(arr, 20));

        /*********************************************** */
        // Find Smallest Letter Greater Than Target
        // // char letters[] = { 'c', 'f', 'j' };
        // Scanner sc = new Scanner(System.in);
        // char letters[] = new char[3];
        // System.out.print("Enter letters element:");
        // for (int i = 0; i < letters.length; i++) {
        // letters[i] = sc.next().charAt(0);
        // }
        // char result = nextGreatestLetter(letters, 'g');
        // System.out.println("The Smallest Letter Greater Than Target:" + result);

        // /****************************************************************** */
        // Q4:

        // int nums[] = { 5, 7, 7, 7, 7, 7, 8, 8, 10 };
        // // System.out.println(searchRange(nums, 7)); // if you print like this its
        // print
        // // array referance not array because in output its return ana array
        // System.out.println(Arrays.toString(searchRange(nums, 7)));

        /************************************************************************** */
        // Q:If we have infinite array applay binary search

        // int infinite[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17,
        // 18, 19, 20 };
        // System.out.println(infi(infinite, 17));

        /****************************************************************************** */
        // Q:mountain problem
        // int mount[] = { 1, 2, 3, 5, 6, 4, 3, 2 };
        // System.out.println(Mountain(mount));

        /******************************************************************************** */
        // Mountain max value
        // int arr[] = { 1, 3, 5, 7, 9, 6, 4, 2, 0 };
        // System.out.println(peakIndexInMountainArray(arr));

        /***************************************************************************** */
        // Q:Target in mountain array
        // int arr[] = { 1, 2, 3, 4, 5, 3, 1 };
        // System.out.print(peakIndexInMountainArray(arr, 3));

        /************************************************************************* */
        int nums[] = { 7, 2, 5, 10, 8 };
        System.out.println(splitArray(nums, 2));

    }

}

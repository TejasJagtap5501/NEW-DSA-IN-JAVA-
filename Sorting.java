import java.util.*;

public class Sorting {

    // 1.Bubble Sort
    // #Bubble sort is comparision sort method means its ervery time its compare
    // with adjacent element
    // # Also known as sinking sort and exchange sort

    // Note : Time Complexity =
    // Best Case : O(N) if array is sorted
    // Worst Case: O(n square) Array is not sorted (because two loop are use)
    // 2. This is not a good algorithm in sorting more better algorithm is present

    public static void Bubble(int arr[]) {
        int swap = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swap++;
                }
            }
        }
        System.out.println(swap);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");

        }
    }

    /************************************************************************************ */

    // 2.Selection Sort ( Select the min element from the arr and replace with first
    // element )
    // 1. Time complexity O(n square)

    public static void Selection(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) // if all min value are at first automatic last value Big value no need
                                                 // to checck
        {
            int minpos = i; // compare i value with j
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[minpos] > arr[j]) // compare value
                {
                    minpos = j; // Store index at minpos
                }
            }
            int temp = arr[minpos];
            arr[minpos] = arr[i]; // arr[i] is here because min value is in (j) and we swap i value ;
            arr[i] = temp;
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");

        }
    }

    /************************************************************************************************** */
    // Selection by kunak kushwaha

    // Logic: find the largest element and place them at the last
    // Step1 : first we find the largest element and place them atthe last ( we
    // create a Max function )
    // step 2 : we swap them max and last and we change the last decrement

    public static void Selection2(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            int last = arr.length - 1 - i;
            int max = Max(arr, 0, last);
            swap(arr, max, last);
        }

    }

    public static void swap(int arr[], int first, int last) {
        int temp = arr[first];
        arr[first] = arr[last];
        arr[last] = temp;
    }

    public static int Max(int arr[], int start, int end) {
        int max = start;
        for (int i = start; i <= end; i++) {
            if (arr[start] < arr[i]) {
                max = i;
            }
        }
        return max;
    }

    /************************************************************************************************* */
    // 3. Insertion Sort ( in arr we are place the element in the right position )
    // Explanation : Array divide in two parts sorted arr and unsorted arr in sorted
    // 1 element is there and we compare 1st element of unsorted arr with sored and
    // place them in right position

    public static void Insertion(int arr[]) {
        for (int i = 1; i < arr.length; i++) {
            int curr = arr[i]; // Store the value of unsored arr first element
            int prev = i - 1; // Back value from sorted arr
            while (prev >= 0 && arr[prev] > curr) { // check prev>=0 because when sorted element is over then pre can be
                                                    // negative after finish the 0 index go to prev--
                arr[prev + 1] = arr[prev]; // If prev val greater then curr then previous value store in the curr index
                                           // value and curr store at temporary and (Prev index is empty )
                prev--; // Check the Remaning sorted arr value with curr
            }
            arr[prev + 1] = curr; // Mab be at that time prev = -1 or value is smaller then prev value so curr
                                  // store at ( prev+1 )
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    /*
     * +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++
     */
    // Reason for use of Insersion sort
    // 1:Steps get redure if array is sorted
    // 2:Number of swaps are reduce compare to Bubble Sort
    // 3:Its a stable
    // 4:Used for small value of N ( Size of array ) better work if array is
    // partially sorted

    // Sorting
    // we devide the array in two parts sorted and unsorted
    // first ( i=0 ) is sorted and and remain right part is unsorted

    public static void Insertion2(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) { // i=0 means till index number 1 is sorted
            for (int j = i + 1; j > 0; j--) { // j value is decrease and sort the arr but j never become a zero because
                                              // j-1 is negative (error is come )
                if (arr[j] < arr[j - 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[j - 1] = temp;
                } else {
                    break;
                }
            }
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String args[]) {
        int arr[] = { 5, 1, 4, 2, 3 };
        // Bubble(arr);
        // Selection2(arr);
        // System.out.print(Arrays.toString(arr));
        Insertion2(arr);

    }
}

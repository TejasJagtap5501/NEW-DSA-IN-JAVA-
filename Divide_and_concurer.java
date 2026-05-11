public class Divide_and_concurer {

    // Steps :
    // 1: Take the arr
    // 2: Divide the arr in left and ringt part with the help of mid
    // 3: again divide the arr util single elemnt is remain
    // 4: compare the element and sort and store in temp array
    // 5: when we sort left side arr then compare remaning right side
    // 6: put the temp elemtent in original arr

    // Merge Sort
    // Time Complexity : O(nlogn)
    // Space Complexity: O(n)

    public static void print(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    public static void mergeSort(int arr[], int si, int ei) {
        if (si >= ei) { // Single element is remain after divide then return
            return;
        }

        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid); // left side arr
        mergeSort(arr, mid + 1, ei); // right side arr
        merge(arr, si, mid, ei); // sort and merge the left side and right side arry

    }

    public static void merge(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei - si + 1];
        int i = si;
        int j = mid + 1;
        int k = 0;
        while (i <= mid && j <= ei) { // compare left and right side arr and sort them
            if (arr[i] < arr[j]) { // put the element in the main arr from temp
                temp[k] = arr[i];
                k++;
                i++;
            } else {
                temp[k] = arr[j];
                j++;
                k++;
            }
        }
        while (i <= mid) { // if sode element reamain at left or right side push them in temp arr
            temp[k] = arr[i];
            k++;
            i++;
        }

        while (j <= ei) {
            temp[k] = arr[j];
            k++;
            j++;
        }

        for (k = 0, i = si; k < temp.length; k++, i++) { // put the element in the main arr from temp
            arr[i] = temp[k];
        }
    }

    /********************************************************************************************* */

    // Quick Sort

    // Logic :
    // 1: select one pivot element from arr ( mostly last element is pivot )
    // pivot: when we rotare the bat circularly then the middle suppot ( out hand is
    // pivot )
    // # we find the pivot posion in arr
    // # recursively call remaning left and right part

    // kaam

    // 2: set i to -1
    // 3: for loop in arr with (j )
    // 4: compare first element with pivot if its a bigger then keep it as it is and
    // move forward
    // 5: if element is smaller than pivot then move i to 0 index and swap with
    // smaller element then move i++ for next small element
    // 6: then end the for loop and at last swap the pivot to corret position

    public static void quik(int arr[], int si, int ei) {
        if (si >= ei) { // single element is remain
            return;
        }

        int pivotIndex = partion(arr, si, ei); // we find the pivot right index in the arr
        quik(arr, si, pivotIndex - 1); // for left side arr
        quik(arr, pivotIndex + 1, ei); // for right side arr

    }

    public static int partion(int arr[], int si, int ei) {
        int pivot = arr[ei]; // pivot=last index
        int i = si - 1; // i =-1
        for (int j = si; j < ei; j++) {
            if (arr[j] <= pivot) { // if value is less than pivot we swap it with increament the i value
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i]; // dont use : pivot=arr[i] reason( pivot is a variable )
        arr[i] = temp;
        return i;
    }

    public static void main(String args[]) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        // mergeSort(arr, 0, arr.length - 1);
        quik(arr, 0, arr.length - 1);
        print(arr);
    }

}

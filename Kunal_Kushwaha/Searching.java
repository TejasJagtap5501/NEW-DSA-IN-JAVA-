import java.util.*;

public class Searching {
    public static int Linear(int arr[], int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }

    /********************************************************* */

    // Search the character in a string
    public static int Str(String s, char target) {
        if (s.length() == 0) {
            return -1;
        }
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == target) {
                return i;
            }
        }
        return -1;
    }

    /************************************************************** */
    // Search the element in the specific range ( 2, 4 )
    public static int Range(int arr[], int target, int start, int end) {
        if (arr.length == 0) {
            return -1;
        }
        for (int i = start; i <= end; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    /************************************************************* */
    // Find min number

    public static int Min(int arr[]) {
        if (arr.length == 0) {
            return -1;
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < min) {
                int temp = arr[i];
                arr[i] = min;
                min = temp;

            }
        }
        return min;
    }

    /************************************************************ */
    // Find min in 2D array

    public static int Two_D(int arr[][]) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] < min) {
                    int temp = arr[i][j];
                    arr[i][j] = min;
                    min = temp;
                }

            }
        }
        return min;
    }

    /************************************************************ */

    // Search the element in 2D array

    public static int[] Two_DD(int arr[][], int key) { // Data type is arr bez we send one_D arr in return
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == key) {
                    return new int[] { i, j }; // We cant pass direct index value so we store them in one D arry by
                                               // creating new object and send value {i,j}

                }

            }
        }
        return new int[] { -1, -1 }; // WE pass -1 value in theat array at index 0 and 1
    }

    /************************************************************************ */
    // In array How many of them contain even number of digit

    public static void Even(int arr[]) {
        ArrayList<Integer> list = new ArrayList<>(10);
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                list.add(arr[i]);
            }
        }
        System.out.print(list);
    }

    /************************************************************************** */
    // Question : IN given array count how many digit length is even
    // Stepts: Create Even_count function which written count
    // 2: Cteate even function which tell the digit is even ( true )
    // 3:cteate digits function for count the total number of digits

    public static int Even_count(int arr[]) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            int num = arr[i];
            if (even(num)) {
                count++;
            }
        }
        return count;

    }

    public static boolean even(int num) {
        int totalDigit = digits2(num);
        if (totalDigit % 2 == 0) {
            return true;
        }
        return false;

    }

    public static int digits2(int num) { // This is the anouther way to count the number of digits
        return (int) (Math.log10(num)) + 1;
    }

    public static int digits(int num) {
        int count = 0;
        if (num < 0) {
            num = num * -1;
        }
        if (num == 0) {
            return 1;
        }
        while (num > 0) {
            num = num / 10;
            count++;
        }
        return count;
    }

    /****************************************************** */

    // Q: Create a two D array and for each row consider person bank balance like
    // [1,2,3] in one account 1, account2 =2 like that
    // 2: Calculate the sum of balance of person
    // 3: Just like that there is multiple person and calculate sum of balance for
    // every person and print the maximum balance

    public static int balance(int arr2[][]) {
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr2.length; i++) {
            int sum = 0; // For every row it calculate sum
            for (int j = 0; j < arr2[i].length; j++) {
                sum += arr2[i][j];
            }
            if (sum > max) {
                max = sum;
            }
        }
        return max;

    };

    public static void main(String args[]) {
        int arr[] = { 120, 55, 3, 7777, 4, 80, 9 };
        // System.out.print(Linear(arr, 99));

        /*************************************** */
        // Search the character in a string
        String s = "Tejas";
        // System.out.println(Str(s, 'a'));

        /***************************************** */
        // int arr Search target in range
        // System.out.println(Range(arr, 12, 1, 5));

        /***************************************** */
        // Find min value in array
        // System.out.print(Min(arr));

        /***************************************** */
        // Search the value int 2D array
        int arrr[][] = {
                { 12, 2, 3, 4 },
                { 5, 6, 7 },
                { 8, 9, 10, 11 }
        };
        int a[] = Two_DD(arrr, 6); // Create an One d array and store the value of ruturn
        // System.out.print("Row:" + a[0] + "Col:" + a[1]);
        /******************************************************************** */

        // Print the even number form arr
        // Even(arr);
        /********************************************************** */
        // Even count number
        // System.out.println(Even_count(arr));

        /*********************************************************** */
        int arr2[][] = {
                { 1, 2, 3 },
                { 3, 2, 1, 8 }
        };
        System.out.println(balance(arr2));
    }
}

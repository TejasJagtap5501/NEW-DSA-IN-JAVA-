import java.util.*;

public class TwoD_Array {

    // Presentation of 2D matrix and Take input and output

    // public static void arr(int Matrix[][], int key) {
    // Scanner sc = new Scanner(System.in);
    // int n = Matrix.length;
    // int m = Matrix[0].length; // In loop we use i insted of zero bez for ervery
    // row size can be different
    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < m; j++) {
    // Matrix[i][j] = sc.nextInt();
    // }
    // }

    // for (int i = 0; i < n; i++) {
    // for (int j = 0; j < m; j++) {
    // if (Matrix[i][j] == key) {
    // System.out.print(i + "," + j);
    // }
    // }
    // System.out.println();
    // }
    // }

    // /********************************************************************** */

    // // Note:

    // // Print the
    // // matrix just

    // // like in (Jalebi);
    // // 2.

    // public static void Spiral(int Matrix[][]) {
    // int n = Matrix.length;
    // int m = Matrix[0].length;

    // int s_row = 0;
    // int e_row = n - 1;
    // int s_col = 0;
    // int e_col = m - 1;

    // while (s_row <= e_row && s_col <= e_col) { // Some edge case like 3*4 or 4*3
    // matrix (one element is left in the
    // // middle)

    // // top
    // for (int j = s_col; j <= e_col; j++) {
    // System.out.print(Matrix[s_row][j] + " ");
    // }
    // // right
    // for (int i = s_row + 1; i <= e_row; i++) {
    // if (s_col == e_col) {
    // break;
    // }
    // System.out.print(Matrix[i][e_col] + " ");

    // }
    // // buttom
    // for (int j = e_col - 1; j >= s_col; j--) {
    // if (s_row == e_row) {
    // break;
    // }
    // System.out.print(Matrix[e_row][j] + " ");
    // }
    // // left
    // for (int i = e_row - 1; i >= s_row + 1; i--) {
    // System.out.print(Matrix[i][s_col] + " ");
    // }

    // // update for print inner spiral

    // s_row++;
    // s_col++;
    // e_row--;
    // e_col--;
    // }
    // }

    // /************************************************************************ */

    // // Problem : Print the diagonal sum of 2D array

    // // Note : This is not a good solution bcz we use 2 For loop so Time
    // Complexity=
    // // O(N square)

    // public static void Diagonal(int Matrix[][]) {
    // // int sum = 0;
    // // for (int i = 0; i < Matrix.length; i++) {
    // // for (int j = 0; j < Matrix[0].length; j++) {
    // // if (i == j) {
    // // sum += Matrix[i][j];
    // // } else {
    // // if (i + j == Matrix.length - 1) {
    // // sum += Matrix[i][j];
    // // }
    // // }
    // // }
    // // }
    // // System.out.print("Total Diagonal Sum: " + sum);

    // /* +++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++ */

    // int sum = 0;
    // for (int i = 0; i < Matrix.length; i++) {
    // sum += Matrix[i][i];
    // int j = Matrix.length - 1 - i;
    // if (i != j) {
    // sum += Matrix[i][j];

    // }
    // }
    // System.out.print("The Total sum:" + sum);
    // }

    /****************************************************************************** */

    // Find the element in the 2D array which rows and col are in asending order
    // logic : First assign row at 0 and col at their last position and che the key
    // val (if greater : Move to Buttom) & (if smaller :MOve to Left);

    public static boolean Sorted(int Matrix[][], int key) {
        int row = 0;
        int col = Matrix[0].length - 1;
        while (row < Matrix.length && col >= 0) {
            if (key == Matrix[row][col]) {
                System.out.print("Find at:" + "(" + row + "," + col + ")");
                return true;
            } else if (key > Matrix[row][col]) {
                row++;
            } else {
                col--;
            }

        }
        System.out.println("Key is not found");
        return false;
    }

    /***************************************************************************************************** */

    // Question: Print the how many number of key are present in the 2D array ;

    public static void Find(int Matrix[][], int key) {
        int count = 0;
        for (int i = 0; i < Matrix.length; i++) {
            for (int j = 0; j < Matrix[0].length; j++) {
                if (Matrix[i][j] == key) {
                    count++;
                }
            }
        }
        System.out.print("Number of key is present in 2D arr:" + count);
    }

    /************************************************************************************* */

    // Question : Print the sum of second row in the 2D Matrix

    public static void Sum(int Row_sum[][]) {
        for (int i = 1; i <= 1; i++) {
            for (int j = 0; j < Row_sum.length; j++) {
                System.out.print(Row_sum[i][j] + " ");
            }
        }

    }

    /******************************************************************************** */
    // Print the transpose of a matrix

    public static void Transpose(int Matrix[][]) {
        int Trans[][] = new int[4][4];
        for (int i = 0; i < Matrix.length; i++) {
            for (int j = 0; j < Matrix[0].length; j++) {
                Trans[i][j] = Matrix[j][i];
                System.out.print(Trans[i][j] + " ");
            }
            System.out.println();
        }

    }

    /******************************************************************************* */
    // Binary Search in 2D array

    // Logic:
    // // 1: Write a binary code logic to find the target but its between sCol and
    // eCol
    // a:find the middle value by :
    // b:first find the row middle and then column middle
    // 2:in 2D array the decrease the array 2 or less than 2
    // How to decrease :
    // first : check middle is target then move
    // a: if target is less then romove below row
    // b: if target is greater then remove upper row

    // 3:When only 2 Rows are remaning then check middle value of col is match the
    // target for both row 0 and 1
    // 4: then Four Cases is there
    // a: first row => ( left side of cMid )
    // b: first row => ( right side of Column mid )
    // c: second row => ( left side of cMid )
    // b: second row => ( right side of Column mid )

    public static int[] Binary_2D(int arr[][], int target) {
        int sRow = 0;
        int eRow = arr.length;
        int cMid = arr.length / 2;

        while (sRow < (eRow - 1)) { // This condition true until only 2 col remain
            int rMid = sRow + (eRow - sRow) / 2;

            if (arr[rMid][cMid] == target) {
                return new int[] { rMid, cMid };
            }

            if (arr[rMid][cMid] < target) {
                sRow = rMid;
            } else {
                eRow = rMid;
            }
        }

        if (arr[sRow][cMid] == target) { // Remain
            return new int[] { sRow, cMid };
        }

        if (arr[sRow + 1][cMid] == target) {
            return new int[] { sRow + 1, cMid };
        }

        if (target <= arr[sRow][cMid - 1]) {
            return Binary(arr, sRow, 0, cMid - 1, target);
        }

        if (target <= arr[sRow + 1][cMid - 1]) {
            return Binary(arr, sRow + 1, 0, cMid - 1, target);
        }

        if (target >= arr[sRow][cMid + 1] && target <= arr[sRow][arr.length - 1]) {
            return Binary(arr, sRow, cMid + 1, arr.length, target);
        }

        if (target >= arr[sRow + 1][cMid + 1] && target <= arr[sRow + 1][arr.length - 1]) {
            return Binary(arr, sRow + 1, cMid + 1, arr.length - 1, target);
        }

        return new int[] { -1, -1 };
    }

    public static int[] Binary(int arr[][], int row, int sCol, int eCol, int target) {
        while (sCol <= eCol) {
            int mCol = sCol + (eCol - sCol) / 2;
            if (target == arr[row][mCol]) {
                return new int[] { row, mCol };
            }

            if (target < arr[row][mCol]) {
                eCol = mCol - 1;
            } else {
                sCol = mCol + 1;
            }
        }
        return new int[] { -1, -1 };

    }

    public static void main(String[] args) {
        int Matrix[][] = { { 10, 20, 30, 40 },
                { 15, 25, 35, 45 },
                { 27, 29, 37, 48 },
                { 32, 33, 39, 49 } };
        int Findd[][] = { { 4, 7, 8 },
                { 8, 8, 7 } };

        int Row_sum[][] = { { 1, 4, 9 },
                { 11, 4, 3 },
                { 2, 2, 3 } };
        // arr(Matrix, 5);
        // Spiral(Matrix);
        // Diagonal(Matrix);
        // Sorted(Matrix, 49);
        // Find(Matrix, 7);
        // Sum(Row_sum);
        // Transpose(Matrix);

        /******************************************* */
        int arr[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };
        System.out.println(Arrays.toString(Binary_2D(arr, 2)));
    }
}

/************************************************************************ */
// In 2D array if you print the length of the arr then you get the number of
// rows present in the array

import java.util.*;

public class Practice {

    public static void main(String args[]) {
        int N = 4;
        int arr[][] = new int[N][N];
        boolean cols[] = new boolean[N];
        boolean dig1[] = new boolean[2 * N - 1];
        boolean dig2[] = new boolean[2 * N - 1];

        solve(0, N, arr, cols, dig1, dig2);
    }

    public static void solve(int row, int N, int arr[][], boolean cols[], boolean dig1[], boolean dig2[]) {

        if (row == N) {
            print(arr);
            return;
        }
        for (int col = 0; col < N; col++) {
            int d1 = row - col + N - 1;
            int d2 = row + col;
            if (!cols[col] && !dig1[d1] && !dig2[d2]) {
                arr[row][col] = 1;
                cols[col] = dig1[d1] = dig2[d2] = true;
                solve(row + 1, N, arr, cols, dig1, dig2);
                arr[row][col] = 0;
                cols[col] = dig1[d1] = dig2[d2] = false;
            }
        }
    }

    public static void print(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == 1) {
                    System.out.print("Q" + " ");
                } else {
                    System.out.print("_" + " ");
                }
            }
            System.out.println();
        }
        System.out.println();

    }
}
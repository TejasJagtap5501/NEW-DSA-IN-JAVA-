import java.util.*;

public class Pattern {

    // ******
    // ******
    // ******
    // ******
    // ******

    public static void rectangle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no of rows:");
        int m = sc.nextInt();
        System.out.print("Enter number of column:");
        int n = sc.nextInt();
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /******************************************************************************************* */

    // *
    // **
    // ***
    // ****
    // *****

    public static void pattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /********************************************************************************************************* */

    // *****
    // ****
    // ***
    // **
    // *.

    // Tips : For inner loops use formula ( n-i+1) here n=number of rows

    public static void downpattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i + 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*********************************************************************************************** */

    // 1
    // 12
    // 123
    // 1234
    // 12345

    public static void Num_pattern() {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    /******************************************************************************************* */

    // A
    // BC
    // DEF
    // GHIJ
    // KLMNO

    public static void Alaphabet_pattern() {
        int Pattern = 1;
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(Pattern + " ");
                Pattern++;
            }
            System.out.println();
        }
    }

    /**************************************************************************************************** */

    // Hollow rectangle pattern
    // * * * * *
    // * *
    // * *
    // * * * * *

    public static void Hollow_Rectangle() {
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5; j++) {
                if (i == 1 || i == 4 || j == 1 || j == 5) {
                    System.out.print("*" + " ");
                } else {
                    System.out.print(" " + " ");
                }
            }
            System.out.println();
        }
    }

    /************************************************************ */

    // Inverted and roatated half pyramid

    // * Row=1 Spaces:4 & Star:1
    // * * Row=2 Spaces:3 & Star:2
    // * * * Row=3 Spaces:2 & Star:3
    // * * * * Row=4 Spaces:1 & Star:4
    // * * * * * Row=5 Spaces:0 & Star:5

    // outper loop ( 1 to 5)
    // Inner loop = 1: For spaces ( j=1 to N-i)
    // 2: For star ( j=1 to j<=i)

    // Logic : First Print the spaces then star

    public static void Inverted_rotate_pyramid(int N) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= N - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }

    /************************************************************************* */

    /* Butterfly Pattern */

    /*
     * Logic :
     * 1st : outer loop 1 to N (N=4)
     * 2nd : 3 inner loop
     * 1: print * (j=1 to j<=i)
     * 2: print spaces (j=1 to j<=2*(N-i)); Reason : Spaces are even so multiply by
     * 2 and minus the N-i
     * 3: print star (j=1 to j<=i)
     * 4: Next line
     * (Note: This is for the half pattern )
     * 
     * 3rd : Again outer loop (i=N to i>=1)
     * 4th : Same Logic onwards
     */

    public static void Butterfly(int N) {
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            for (int j = 1; j <= 2 * (N - i); j++) {
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();

        }
        for (int i = N; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            for (int j = 1; j <= 2 * (N - i); j++) {
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }

    /***************************************************************** */
    // Patten: Solid Rhombus
    // _ _ _ _ * * * * *
    // _ _ _ * * * * *
    // _ _ * * * * *
    // _ * * * * *
    // * * * * *

    public static void Solid_Rhombus(int N) {
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= (N - i); j++) {
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= N; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();

        }
    }

    /********************************************************************************************** */

    // Pattern : Diamond

    // _ _ _ * _ _ _
    // _ _ * * * _ _
    // _ * * * * * _
    // * * * * * * *
    // * * * * * * *
    // _ * * * * * _
    // _ _ * * * _ _
    // _ _ _ * _ _ _

    // Logic :
    // 1st: Print the spaces (N-i)
    // 2nd: Print the start (1,3,5,7) for odd number use formula(2*i-1);
    // 3rd : print the spaces (N-i);

    public static void Diamond(int N) {
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= N - i; j++) {
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
        for (int i = N; i >= 1; i--) {
            for (int j = 1; j <= N - i; j++) {
                System.out.print(" " + " ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }

    }

    /*************************************************************************** */

    // _ _ _ _ 1
    // _ _ _ 2 2
    // _ _ 3 3 3
    // _ 4 4 4 4
    // 5 5 5 5 5

    public static void pyra(int N) {
        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= (N - i); j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        // rectangle();
        // pattern();
        // downpattern();
        // Num_pattern();
        // Alaphabet_pattern();
        // Hollow_Rectangle();
        // Inverted_rotate_pyramid(5);
        // Butterfly(4);
        // Solid_Rhombus(5);
        Diamond(4);
        // pyra(5);

    }
}

package Rucursion;

// * * * * * * 
// * * * * * 
// * * * * 
// * * * 
// * * 
// * 
public class Rec_Pattern {
    public static void Pat() {
        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j <= 5 - i; j++) {
                System.out.print("*" + " ");
            }
            System.out.println();
        }
    }

    // Draw This with Recursion
    // Note:Row start from 4 then -- and col start from 0 then ++

    public static void Rec_pattern(int row, int col) {
        if (row == 0) {
            return;
        }
        if (row > col) {
            System.out.print("*" + " ");
            Rec_pattern(row, col + 1);
        } else {
            System.out.println();
            Rec_pattern(row - 1, 0);
        }
    }

    /******************************************************* */

    public static void Rec_pattern2(int row, int col) {

        if (row == 6) {
            return;
        }

        if (row > col) {
            System.out.print("*" + " ");
            Rec_pattern2(row, col + 1);
        } else {
            System.out.println();
            Rec_pattern2(row + 1, 0);
        }
    }

    public static void Rec_pattern3(int row, int col) {
        if (row == 0) {
            return;
        }
        if (row > col) {
            System.out.print("*" + " ");
            Rec_pattern(row, col + 1);
        } else {
            System.out.println();
            Rec_pattern(row - 1, 0);
        }
    }

    /************************************************** */
    // Select sort with recursion

    public static void main(String args[]) {
        // Pat();
        Rec_pattern3(4, 0);
        // Rec_pattern2(1, 0);
    }
}

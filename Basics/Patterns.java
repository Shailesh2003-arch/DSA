// This file will hold the patterns - as it is the beginning to understand loops in the best way...
public class Patterns {
    public static void main(String[] args) {

        // Print the given pattern...

        // Pattern 1

        // * * * *
        // * * * *
        // * * * *
        // * * * *

        // Solution for pattern number one
        // TC - O(n)

        /*
         * 
         * 
         * for (int i = 0; i < 4; i++) {
         * for (int j = 0; j < 4; j++) {
         * System.out.print("* ");
         * }
         * System.out.println();
         * }
         * 
         */

        // Pattern 2

        // *
        // * *
        // * * *
        // * * * *
        // * * * * *

        // for (int start = 0; start < 5; start++) {
        // for (int col = 0; col <= start; col++) {
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // Pattern 3

        // 1
        // 1 2
        // 1 2 3
        // 1 2 3 4
        // 1 2 3 4 5

        // for (int row = 1; row <= 5; row++) {
        // for (int col = 1; col <= row; col++) {
        // System.out.print(col + " ");
        // }
        // System.out.println();
        // }

        // Pattern 4

        // 1
        // 2 2
        // 3 3 3
        // 4 4 4 4
        // 5 5 5 5 5

        // for (int row = 1; row <= 5; row++) {
        // for (int col = 1; col <= row; col++) {
        // System.out.print(row + " ");
        // }
        // System.out.println();
        // }

        // Pattern 5

        // * * * * *
        // * * * *
        // * * *
        // * *
        // *

        // for (int row = 1; row <= 5; row++) {
        // for (int col = 5; col >= row - 1 + 1; col--) {
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // Pattern 6

        // 1 2 3 4 5
        // 1 2 3 4
        // 1 2 3
        // 1 2
        // 1

        // for (int row = 1; row <= 5; row++) {
        // for (int col = 1; col <= 5 - row + 1; col++) {
        // System.out.print(col + " ");
        // }
        // System.out.println();
        // }

        // Pattern 7

        // 5 4 3 2 1
        // 5 4 3 2
        // 5 4 3
        // 5 4
        // 5

        for (int row = 1; row <= 5; row++) {
            for (int col = 5; col >= row; col--) {
                System.out.print(col + " ");
            }
            System.out.println();
        }

    }
}

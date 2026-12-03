import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = {
            {4, 15, 7},
            {22, 9, 15},
            {1, 18, 10}
        };

        System.out.print("Enter a value to search: ");
        int target = sc.nextInt();

        int row = -1;
        int col = -1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target && row == -1) {
                    row = i;
                    col = j;
                }
            }
        }

        if (row == -1) {
            System.out.println("Not found");
        } else {
            System.out.println("Found at row " + row + ", column " + col);
        }
    }
}
